package org.apache.tika.exception;

public class CorruptedFileException extends TikaException {
    public CorruptedFileException(String s) {
        super(s);
    }

    public CorruptedFileException(String s, Throwable throwable0) {
        super(s, throwable0);
    }
}

