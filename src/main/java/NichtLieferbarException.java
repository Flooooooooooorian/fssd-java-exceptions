public class NichtLieferbarException extends RuntimeException {


    public NichtLieferbarException() {
    }

    public NichtLieferbarException(String message) {
        super(message);
    }

    public NichtLieferbarException(String message, Throwable cause) {
        super(message, cause);
    }
}
