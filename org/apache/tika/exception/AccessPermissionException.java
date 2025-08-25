package org.apache.tika.exception;

public class AccessPermissionException extends TikaException {
    public AccessPermissionException() {
        super("Unable to process: content extraction is not allowed");
    }

    public AccessPermissionException(String s) {
        super(s);
    }

    public AccessPermissionException(String s, Throwable throwable0) {
        super(s, throwable0);
    }

    public AccessPermissionException(Throwable throwable0) {
        super("Unable to process: content extraction is not allowed", throwable0);
    }
}

