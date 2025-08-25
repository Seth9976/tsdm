package org.apache.tika.exception;

public class TikaMemoryLimitException extends TikaException {
    public TikaMemoryLimitException(long v, long v1) {
        super(TikaMemoryLimitException.msg(v, v1));
    }

    public TikaMemoryLimitException(String s) {
        super(s);
    }

    private static String msg(long v, long v1) {
        return "Tried to allocate " + v + " bytes, but " + v1 + " is the maximum allowed. Please open an issue https://issues.apache.org/jira/projects/TIKA if you believe this file is not corrupt.";
    }
}

