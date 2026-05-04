package exception;

public class EmptyStructureException extends RuntimeException {

    public EmptyStructureException() {
        super("The structure is empty");
    }

    public EmptyStructureException(String message) {
        super(message);
    }
}
