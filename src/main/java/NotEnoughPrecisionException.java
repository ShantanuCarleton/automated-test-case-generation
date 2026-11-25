// AI use: written with Claude (Anthropic); see the AI use statement in the report.
// Missing class: the upstream repo's Quadratic.java uses it but does not include it.
// A plain checked exception, as required by `throws NotEnoughPrecisionException` and the catch blocks in Quadratic.main.
public class NotEnoughPrecisionException extends Exception {

	private static final long serialVersionUID = 1L;

	public NotEnoughPrecisionException() {
		super();
	}

}
