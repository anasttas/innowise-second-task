package org.kharlamova.task.exception;

public class CustomTextException extends Exception {
    public CustomTextException (String message) {
        super(message);
    }

    public CustomTextException(String message, Throwable cause) {
        super(message, cause);
    }

    public CustomTextException(Throwable cause) {
        super(cause);
    }

    protected CustomTextException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
        super(message, cause, enableSuppression, writableStackTrace);
    }
}
