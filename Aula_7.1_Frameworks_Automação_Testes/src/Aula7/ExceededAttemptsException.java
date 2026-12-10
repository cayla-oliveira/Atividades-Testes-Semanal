package Aula7;

public class ExceededAttemptsException extends RuntimeException {
    /**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public ExceededAttemptsException(String message) {
        super(message);
    }
}
