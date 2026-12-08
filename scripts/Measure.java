/* AI use: written with Claude (Anthropic); see the AI use statement in the report.
 * Measurement script: regenerates the test counts, coverage, mutation scores and execution times.
 *
 * Run it from the repository root (needs JDK 11 or newer; the Maven wrapper downloads Maven):
 *     java scripts/Measure.java base                  every program and technique
 *     java scripts/Measure.java base --runs 10        more timing runs (default 5, the rubric's minimum)
 *     java scripts/Measure.java base --only "quadratic-cp,datehelper-combined"
 *     java scripts/Measure.java base --only "quadratic-improved,datehelper-improved"
 *     java scripts/Measure.java faults                the *FaultTest classes (they fail on purpose)
 * Use the same shell setup as for ./mvnw (JAVA_HOME pointing to the JDK). A full "base" run takes about 15-20 minutes.
 *
 * "base" does three steps for each program (quadratic, datehelper) and technique
 * (cp, pairwise, metamorphic, combined = the three together, and improved = combined plus the
 * improvement classes), using the test classes listed in TEST_CLASSES. The improvement classes are
 * never part of combined, so combined stays the "before" result and improved is the "after" result:
 *   1. Tests + coverage: mvnw test -Dtest=<classes>, with the JaCoCo agent
 *      -> results/<program>-<technique>/ jacoco/ (HTML), jacoco.csv, jacoco.xml, surefire/, test-output.txt
 *   2. Mutation: mvnw org.pitest:pitest-maven:mutationCoverage -DtargetClasses=<program> -DtargetTests=<classes>
 *      -> pit-reports/ (HTML + mutations.csv), mutations.csv (copy), pit-summary.txt (PIT's console output)
 *   3. Time: the Surefire test goal, run --runs times, without the JaCoCo agent
 *      -> timing.csv (one row per run)
 * It then writes one row per program and technique to results/summary.csv.
 * Folders and files it does not create (screenshots/, read.me, results.md) are left alone.
 *
 * What the numbers in summary.csv mean:
 *   tests           test executions reported by Surefire (each parameterized row counts once);
 *                   skipped, failures and errors are given separately
 *   branches/lines  covered and total in JaCoCo's rows for the program: Quadratic, or every DateHelper class
 *                   (DateHelper, DateHelper.DateFormats and the two dialog listeners; per-class rows are in jacoco.csv)
 *   mutation score  detected / all mutants, where detected = KILLED, TIMED_OUT, NON_VIABLE, MEMORY_ERROR, RUN_ERROR
 *                   (PIT's own definition); every status is also counted separately
 *   test strength   detected / mutants with coverage (all minus NO_COVERAGE), as in PIT's report
 *   time            the "time" Surefire records for each test class in TEST-*.xml, summed over the classes:
 *                   from the start to the end of the class inside the test JVM, so it includes class set-up
 *                   (for example reading CSV sources) as well as the tests, but not Maven start-up or JVM launch.
 *                   Reported as mean, sample standard deviation, min and max over the runs, in seconds.
 */

import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

public class Measure {

    // Test classes per program and technique. Edit this list when a class is added or renamed.
    // A listed class that does not exist (yet) is reported as "not found" in summary.csv.
    static final String[][] TEST_CLASSES = {
        {"quadratic", "cp", "QuadraticCategoryPartitionTest"},
        {"quadratic", "pairwise", "QuadraticPairwiseTest"},
        {"quadratic", "metamorphic", "QuadraticMetamorphicTest"},
        {"datehelper", "cp", "DateHelperCategoryPartitionTest"},
        {"datehelper", "cp", "DateHelperBetweenDatesCategoryPartitionTest"},
        {"datehelper", "pairwise", "DateHelperConversionPairwiseTest"},
        {"datehelper", "pairwise", "DateHelperGapPairwiseTest"},
        {"datehelper", "metamorphic", "DateHelperMetamorphicTest"},
        // improvement round: measured only in <program>-improved (combined + these), never in combined
        {"quadratic", "improvement", "QuadraticImprovementTest"},
        {"quadratic", "improvement", "QuadraticConsoleTest"},
        {"datehelper", "improvement", "DateHelperImprovementTest"},
    };
    static final String[] TECHNIQUES = {"cp", "pairwise", "metamorphic"};

    // program -> PIT targetClasses, JaCoCo package, JaCoCo class name
    static final Map<String, String[]> PROGRAMS = new LinkedHashMap<>();
    static {
        PROGRAMS.put("quadratic", new String[] {"Quadratic", "default", "Quadratic"});
        PROGRAMS.put("datehelper", new String[] {"com.fastaccess.tfl.helper.DateHelper*", "com.fastaccess.tfl.helper", "DateHelper"});
    }

    static final String[] PIT_STATUSES = {"KILLED", "TIMED_OUT", "NON_VIABLE", "MEMORY_ERROR", "RUN_ERROR", "SURVIVED", "NO_COVERAGE"};
    static final Set<String> DETECTED = Set.of("KILLED", "TIMED_OUT", "NON_VIABLE", "MEMORY_ERROR", "RUN_ERROR");
    // files and folders this script writes in a results folder (only these are replaced)
    static final String[] OUTPUTS = {"jacoco", "pit-reports", "surefire", "jacoco.csv", "jacoco.xml",
        "mutations.csv", "pit-summary.txt", "test-output.txt", "timing.csv"};
    static final String HEADER = "program,technique,test_classes,tests,skipped,failures,errors,"
        + "branches_covered,branches_total,branch_coverage_pct,lines_covered,lines_total,line_coverage_pct,"
        + "mutants," + String.join(",", PIT_STATUSES).toLowerCase() + ",mutation_score_pct,test_strength_pct,"
        + "time_runs,time_mean_s,time_sd_s,time_min_s,time_max_s,note";

    static final Path ROOT = Paths.get("").toAbsolutePath();
    static final Path RESULTS = ROOT.resolve("results");
    static final Path TARGET = ROOT.resolve("target");
    static final long START = System.currentTimeMillis();

    public static void main(String[] args) throws Exception {
        if (args.length == 0 || !(args[0].equals("base") || args[0].equals("faults"))) {
            usage();
            return;
        }
        int runs = 5;
        Set<String> only = null;
        for (int i = 1; i < args.length; i++) {
            if (args[i].equals("--runs") && i + 1 < args.length) {
                runs = Integer.parseInt(args[++i]);
            } else if (args[i].equals("--only") && i + 1 < args.length) {
                // accepts "a,b" and also a,b split into separate arguments (PowerShell does that without quotes)
                only = new LinkedHashSet<>();
                while (i + 1 < args.length && !args[i + 1].startsWith("--")) {
                    for (String s : args[++i].split("[,\\s]+")) {
                        if (!s.isEmpty()) {
                            only.add(s);
                        }
                    }
                }
            } else {
                usage();
                return;
            }
        }
        if (!Files.exists(ROOT.resolve("pom.xml"))) {
            System.err.println("Run this from the repository root (the folder with pom.xml).");
            System.exit(1);
        }
        if (only != null) {
            Set<String> valid = new LinkedHashSet<>();
            for (String p : PROGRAMS.keySet()) {
                for (String t : TECHNIQUES) {
                    valid.add(p + "-" + t);
                }
                valid.add(p + "-combined");
                valid.add(p + "-improved");
            }
            if (!valid.containsAll(only)) {
                System.err.println("Unknown name in --only " + only + ". Valid names: " + valid);
                System.exit(1);
            }
        }
        Files.createDirectories(RESULTS);
        if (args[0].equals("faults")) {
            faults();
            return;
        }
        if (runs < 5) {
            System.out.println("Note: the rubric asks for at least 5 timing runs.");
        }

        Path compileLog = Files.createTempFile("measure-compile-", ".txt");
        step("Compiling (clean test-compile)");
        if (mvn(compileLog, "clean", "test-compile") != 0) {
            System.err.println("Compilation failed, see " + compileLog);
            System.exit(1);
        }

        Path summaryFile = RESULTS.resolve("summary.csv");
        Map<String, String> rows = new LinkedHashMap<>();
        if (only != null && Files.exists(summaryFile)) { // keep the rows of the folders not measured now
            for (String line : Files.readAllLines(summaryFile).subList(1, Files.readAllLines(summaryFile).size())) {
                String[] f = line.split(",", 3);
                rows.put(f[0] + "-" + f[1], line);
            }
        }
        for (String program : PROGRAMS.keySet()) {
            List<String> all = new ArrayList<>();
            for (String technique : TECHNIQUES) {
                List<String> classes = classesFor(program, technique);
                all.addAll(classes);
                if (only == null || only.contains(program + "-" + technique)) {
                    rows.put(program + "-" + technique, measure(program, technique, classes, runs));
                }
            }
            if (only == null || only.contains(program + "-combined")) {
                rows.put(program + "-combined", measure(program, "combined", all, runs));
            }
            if (only == null || only.contains(program + "-improved")) {
                List<String> improved = new ArrayList<>(all);
                improved.addAll(classesFor(program, "improvement"));
                rows.put(program + "-improved", measure(program, "improved", improved, runs));
            }
        }
        List<String> out = new ArrayList<>();
        out.add(HEADER);
        out.addAll(rows.values());
        Files.write(summaryFile, out);
        step("Done. Summary: " + ROOT.relativize(summaryFile));
    }

    static String measure(String program, String technique, List<String> wanted, int runs) throws Exception {
        String name = program + "-" + technique;
        List<String> found = new ArrayList<>();
        List<String> missing = new ArrayList<>();
        for (String c : wanted) {
            (Files.exists(ROOT.resolve("src/test/java/" + c + ".java")) ? found : missing).add(c);
        }
        List<String> notes = new ArrayList<>();
        if (!missing.isEmpty()) {
            notes.add("not found: " + String.join(" ", missing));
        }
        Row row = new Row(program, technique, found);
        if (found.isEmpty()) {
            step(name + ": skipped, no test classes found");
            return row.toCsv(notes);
        }
        Path out = RESULTS.resolve(name);
        Files.createDirectories(out);
        for (String o : OUTPUTS) {
            deleteRecursively(out.resolve(o));
        }
        String tests = String.join(",", found);

        // 1. tests + coverage
        step(name + ": tests + coverage (" + String.join(" ", found) + ")");
        deleteRecursively(TARGET.resolve("jacoco.exec"));
        deleteRecursively(TARGET.resolve("site").resolve("jacoco"));
        deleteRecursively(TARGET.resolve("surefire-reports"));
        int rc = mvn(out.resolve("test-output.txt"), "test", "-Dtest=" + tests);
        copyXmlReports(TARGET.resolve("surefire-reports"), out.resolve("surefire"));
        row.counts = surefireCounts(out.resolve("surefire"));
        if (rc != 0) {
            notes.add("tests failed or build error (see test-output.txt); mutation and timing not run");
            return row.toCsv(notes);
        }
        copyTree(TARGET.resolve("site").resolve("jacoco"), out.resolve("jacoco"));
        Files.copy(TARGET.resolve("site/jacoco/jacoco.csv"), out.resolve("jacoco.csv"));
        Files.copy(TARGET.resolve("site/jacoco/jacoco.xml"), out.resolve("jacoco.xml"));
        row.coverage = jacoco(out.resolve("jacoco.csv"), program);

        // 2. mutation
        step(name + ": mutation (PIT)");
        rc = mvn(out.resolve("pit-summary.txt"), "org.pitest:pitest-maven:mutationCoverage",
            "-DtargetClasses=" + PROGRAMS.get(program)[0], "-DtargetTests=" + tests,
            "-DreportsDirectory=" + ROOT.relativize(out.resolve("pit-reports")).toString().replace('\\', '/'));
        Path mutations = out.resolve("pit-reports/mutations.csv");
        if (rc != 0 || !Files.exists(mutations)) {
            notes.add("PIT failed (see pit-summary.txt)");
        } else {
            Files.copy(mutations, out.resolve("mutations.csv"));
            row.pit = pitCounts(mutations);
            String check = pitSelfCheck(out.resolve("pit-summary.txt"), row.pit);
            if (check != null) {
                notes.add(check);
                System.out.println("  WARNING: " + check);
            }
        }

        // 3. time
        step(name + ": timing, " + runs + " run(s)");
        Path timingLog = Files.createTempFile("measure-timing-", ".txt");
        List<String> timing = new ArrayList<>();
        timing.add("run,seconds");
        for (int i = 1; i <= runs; i++) {
            deleteRecursively(TARGET.resolve("surefire-reports"));
            rc = mvn(timingLog, "org.apache.maven.plugins:maven-surefire-plugin:test", "-Dtest=" + tests);
            if (rc != 0) {
                notes.add("timing run " + i + " failed (see " + timingLog + ")");
                break;
            }
            double t = surefireTime(TARGET.resolve("surefire-reports"));
            row.times.add(t);
            timing.add(i + "," + String.format(Locale.ROOT, "%.3f", t));
        }
        Files.write(out.resolve("timing.csv"), timing);
        return row.toCsv(notes);
    }

    static void faults() throws Exception {
        Path out = RESULTS.resolve("faults");
        Files.createDirectories(out);
        for (String o : new String[] {"surefire", "test-output.txt", "fault-tests.csv"}) {
            deleteRecursively(out.resolve(o));
        }
        step("Fault tests: mvnw clean test -Pall-tests -Dtest=*FaultTest (failures are expected)");
        mvn(out.resolve("test-output.txt"), "clean", "test", "-Pall-tests", "-Dtest=*FaultTest",
            "-Dsurefire.failIfNoSpecifiedTests=false");
        copyXmlReports(TARGET.resolve("surefire-reports"), out.resolve("surefire"));
        List<String> lines = new ArrayList<>();
        lines.add("class,test,outcome");
        for (Path xml : xmlFiles(out.resolve("surefire"))) {
            NodeList cases = parse(xml).getElementsByTagName("testcase");
            for (int i = 0; i < cases.getLength(); i++) {
                Element tc = (Element) cases.item(i);
                String outcome = tc.getElementsByTagName("failure").getLength() > 0 ? "failed"
                    : tc.getElementsByTagName("error").getLength() > 0 ? "error"
                    : tc.getElementsByTagName("skipped").getLength() > 0 ? "skipped" : "passed";
                lines.add(csv(tc.getAttribute("classname")) + "," + csv(tc.getAttribute("name")) + "," + outcome);
            }
        }
        Files.write(out.resolve("fault-tests.csv"), lines);
        step("Done. Outcomes: " + ROOT.relativize(out.resolve("fault-tests.csv")));
    }

    // ---------- reading the tool outputs ----------

    /** tests, skipped, failures, errors summed over the TEST-*.xml files */
    static int[] surefireCounts(Path dir) throws Exception {
        int[] c = new int[4];
        for (Path xml : xmlFiles(dir)) {
            Element suite = parse(xml);
            c[0] += Integer.parseInt(suite.getAttribute("tests"));
            c[1] += Integer.parseInt(suite.getAttribute("skipped"));
            c[2] += Integer.parseInt(suite.getAttribute("failures"));
            c[3] += Integer.parseInt(suite.getAttribute("errors"));
        }
        return c;
    }

    static double surefireTime(Path dir) throws Exception {
        double t = 0;
        for (Path xml : xmlFiles(dir)) {
            t += Double.parseDouble(parse(xml).getAttribute("time").replace(",", ""));
        }
        return t;
    }

    /** branches covered, branches total, lines covered, lines total for the program's rows */
    static long[] jacoco(Path csv, String program) throws IOException {
        String pkg = PROGRAMS.get(program)[1];
        String cls = PROGRAMS.get(program)[2];
        List<String> lines = Files.readAllLines(csv);
        List<String> header = Arrays.asList(lines.get(0).split(","));
        int bm = header.indexOf("BRANCH_MISSED"), bc = header.indexOf("BRANCH_COVERED");
        int lm = header.indexOf("LINE_MISSED"), lc = header.indexOf("LINE_COVERED");
        long[] r = new long[4];
        for (String line : lines.subList(1, lines.size())) {
            String[] f = line.split(",");
            if (f[1].equals(pkg) && (f[2].equals(cls) || f[2].startsWith(cls + "."))) {
                r[0] += Long.parseLong(f[bc]);
                r[1] += Long.parseLong(f[bc]) + Long.parseLong(f[bm]);
                r[2] += Long.parseLong(f[lc]);
                r[3] += Long.parseLong(f[lc]) + Long.parseLong(f[lm]);
            }
        }
        return r;
    }

    /** number of mutants per status; mutations.csv has no header, the status is the 6th field */
    static Map<String, Integer> pitCounts(Path csv) throws IOException {
        Map<String, Integer> m = new LinkedHashMap<>();
        for (String s : PIT_STATUSES) {
            m.put(s, 0);
        }
        for (String line : Files.readAllLines(csv)) {
            if (!line.isBlank()) {
                m.merge(line.split(",", 7)[5], 1, Integer::sum);
            }
        }
        return m;
    }

    /** compares our counts with PIT's own console summary; returns a message if they differ */
    static String pitSelfCheck(Path console, Map<String, Integer> pit) throws IOException {
        String text = Files.readString(console);
        Matcher g = Pattern.compile(">> Generated (\\d+) mutations Killed (\\d+)").matcher(text);
        if (!g.find()) {
            return "PIT summary line not found, self-check skipped";
        }
        int total = pit.values().stream().mapToInt(Integer::intValue).sum();
        int detected = pit.entrySet().stream().filter(e -> DETECTED.contains(e.getKey())).mapToInt(Map.Entry::getValue).sum();
        if (Integer.parseInt(g.group(1)) != total || Integer.parseInt(g.group(2)) != detected) {
            return "self-check: PIT says " + g.group(1) + " generated / " + g.group(2) + " killed but mutations.csv gives "
                + total + " / " + detected;
        }
        return null;
    }

    // ---------- one summary row ----------

    static class Row {
        final String program, technique;
        final List<String> classes;
        int[] counts;
        long[] coverage;
        Map<String, Integer> pit;
        final List<Double> times = new ArrayList<>();

        Row(String program, String technique, List<String> classes) {
            this.program = program;
            this.technique = technique;
            this.classes = classes;
        }

        String toCsv(List<String> notes) {
            List<String> f = new ArrayList<>(Arrays.asList(program, technique, String.join(" ", classes)));
            for (int i = 0; i < 4; i++) {
                f.add(counts == null ? "" : String.valueOf(counts[i]));
            }
            if (coverage == null) {
                f.addAll(Collections.nCopies(6, ""));
            } else {
                f.addAll(Arrays.asList(String.valueOf(coverage[0]), String.valueOf(coverage[1]), pct(coverage[0], coverage[1]),
                    String.valueOf(coverage[2]), String.valueOf(coverage[3]), pct(coverage[2], coverage[3])));
            }
            if (pit == null) {
                f.addAll(Collections.nCopies(PIT_STATUSES.length + 3, ""));
            } else {
                int total = pit.values().stream().mapToInt(Integer::intValue).sum();
                int detected = pit.entrySet().stream().filter(e -> DETECTED.contains(e.getKey())).mapToInt(Map.Entry::getValue).sum();
                f.add(String.valueOf(total));
                for (String s : PIT_STATUSES) {
                    f.add(String.valueOf(pit.get(s)));
                }
                f.add(pct(detected, total));
                f.add(pct(detected, total - pit.get("NO_COVERAGE")));
                Set<String> other = new TreeSet<>(pit.keySet());
                other.removeAll(Arrays.asList(PIT_STATUSES));
                if (!other.isEmpty()) {
                    notes.add("other PIT statuses: " + other);
                }
            }
            f.add(String.valueOf(times.size()));
            if (times.isEmpty()) {
                f.addAll(Collections.nCopies(4, ""));
            } else {
                double mean = times.stream().mapToDouble(Double::doubleValue).average().orElse(0);
                double sd = times.size() < 2 ? 0 : Math.sqrt(times.stream().mapToDouble(t -> (t - mean) * (t - mean)).sum() / (times.size() - 1));
                f.add(String.format(Locale.ROOT, "%.3f", mean));
                f.add(String.format(Locale.ROOT, "%.4f", sd));
                f.add(String.format(Locale.ROOT, "%.3f", Collections.min(times)));
                f.add(String.format(Locale.ROOT, "%.3f", Collections.max(times)));
            }
            f.add(String.join("; ", notes));
            return f.stream().map(Measure::csv).collect(Collectors.joining(","));
        }
    }

    // ---------- helpers ----------

    static List<String> classesFor(String program, String technique) {
        List<String> r = new ArrayList<>();
        for (String[] e : TEST_CLASSES) {
            if (e[0].equals(program) && e[1].equals(technique)) {
                r.add(e[2]);
            }
        }
        return r;
    }

    /** runs the Maven wrapper in the repository root; output goes to the given file */
    static int mvn(Path log, String... goals) throws Exception {
        List<String> cmd = new ArrayList<>();
        if (System.getProperty("os.name").toLowerCase(Locale.ROOT).contains("win")) {
            cmd.addAll(Arrays.asList("cmd.exe", "/c", ROOT.resolve("mvnw.cmd").toString())); // full path: cmd may not search the current folder
        } else {
            cmd.addAll(Arrays.asList("sh", "./mvnw")); // "./" matters: mvnw finds .mvn/ from the folder part of its own path
        }
        cmd.add("-B");
        cmd.addAll(Arrays.asList(goals));
        Files.createDirectories(log.toAbsolutePath().getParent());
        return new ProcessBuilder(cmd).directory(ROOT.toFile()).redirectErrorStream(true)
            .redirectOutput(log.toFile()).start().waitFor();
    }

    static Element parse(Path xml) throws Exception {
        return DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(xml.toFile()).getDocumentElement();
    }

    static List<Path> xmlFiles(Path dir) throws IOException {
        if (!Files.isDirectory(dir)) {
            return Collections.emptyList();
        }
        try (Stream<Path> s = Files.list(dir)) {
            return s.filter(p -> p.getFileName().toString().matches("TEST-.*\\.xml")).sorted().collect(Collectors.toList());
        }
    }

    static void copyXmlReports(Path from, Path to) throws IOException {
        Files.createDirectories(to);
        for (Path xml : xmlFiles(from)) {
            Files.copy(xml, to.resolve(xml.getFileName()), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    static void copyTree(Path from, Path to) throws IOException {
        try (Stream<Path> s = Files.walk(from)) {
            for (Path p : s.collect(Collectors.toList())) {
                Path dest = to.resolve(from.relativize(p).toString());
                if (Files.isDirectory(p)) {
                    Files.createDirectories(dest);
                } else {
                    Files.copy(p, dest, StandardCopyOption.REPLACE_EXISTING);
                }
            }
        }
    }

    static void deleteRecursively(Path p) throws IOException {
        if (!Files.exists(p)) {
            return;
        }
        try (Stream<Path> s = Files.walk(p)) {
            for (Path q : s.sorted(Comparator.reverseOrder()).collect(Collectors.toList())) {
                Files.delete(q);
            }
        }
    }

    static String pct(long part, long whole) {
        return whole == 0 ? "" : String.format(Locale.ROOT, "%.1f", 100.0 * part / whole);
    }

    static String csv(String s) {
        return s.contains(",") || s.contains("\"") ? "\"" + s.replace("\"", "\"\"") + "\"" : s;
    }

    static void step(String msg) {
        System.out.printf(Locale.ROOT, "[%4ds] %s%n", (System.currentTimeMillis() - START) / 1000, msg);
    }

    static void usage() {
        System.out.println("Usage (from the repository root):");
        System.out.println("  java scripts/Measure.java base [--runs N] [--only \"quadratic-cp,datehelper-improved,...\"]");
        System.out.println("  java scripts/Measure.java faults");
    }
}
