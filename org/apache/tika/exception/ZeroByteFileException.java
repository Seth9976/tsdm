package org.apache.tika.exception;

public class ZeroByteFileException extends TikaException {
    public static class IgnoreZeroByteFileException {
    }

    public static IgnoreZeroByteFileException IGNORE_ZERO_BYTE_FILE_EXCEPTION;

    static {
        ZeroByteFileException.IGNORE_ZERO_BYTE_FILE_EXCEPTION = new IgnoreZeroByteFileException();
    }

    public ZeroByteFileException(String s) {
        super(s);
    }
}

