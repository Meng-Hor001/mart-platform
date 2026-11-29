package kh.edu.istad.platform.application.exception;

public class RemoteValidationException extends RuntimeException{
    public RemoteValidationException(String message) {
        super(message);
    }
    public RemoteValidationException(String message, Throwable cause) {
        super(message, cause);
    }
}
