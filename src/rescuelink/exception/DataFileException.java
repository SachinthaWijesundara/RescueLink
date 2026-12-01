package rescuelink.exception;

public class DataFileException extends RescueSystemException {

    public DataFileException(String message) {
        super(message);
    }

    public DataFileException(String message, Throwable cause) {
        super(message, cause);
    }
}