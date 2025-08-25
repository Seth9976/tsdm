package org.apache.tika.exception;

public class TikaException extends Exception {
    public TikaException(String s) {
        super(s);
    }

    public TikaException(String s, Throwable throwable0) {
        super(s, throwable0);
    }
}

