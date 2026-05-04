package exception;

public class FullStructureException extends RuntimeException {
    public FullStructureException() {
        super("The structure is full");
    }
    public FullStructureException(String message) {
        super(message);
    }
}
