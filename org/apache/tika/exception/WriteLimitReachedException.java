package org.apache.tika.exception;

import org.xml.sax.SAXException;

public class WriteLimitReachedException extends SAXException {
    private static final int MAX_DEPTH = 100;
    private final int writeLimit;

    public WriteLimitReachedException(int v) {
        this.writeLimit = v;
    }

    @Override  // org.xml.sax.SAXException
    public String getMessage() {
        return "Your document contained more than " + this.writeLimit + " characters, and so your requested limit has been reached. To receive the full text of the document, increase your limit. (Text up to the limit is however available).";
    }

    public static boolean isWriteLimitReached(Throwable throwable0) {
        return WriteLimitReachedException.isWriteLimitReached(throwable0, 0);
    }

    private static boolean isWriteLimitReached(Throwable throwable0, int v) {
        if(throwable0 == null) {
            return false;
        }
        if(v > 100) {
            return false;
        }
        return throwable0 instanceof WriteLimitReachedException ? true : WriteLimitReachedException.isWriteLimitReached(throwable0.getCause(), v + 1);
    }

    public static void throwIfWriteLimitReached(Exception exception0) {
        WriteLimitReachedException.throwIfWriteLimitReached(exception0, 0);
    }

    private static void throwIfWriteLimitReached(Throwable throwable0, int v) {
        if(throwable0 == null || v > 100) {
            return;
        }
        if(throwable0 instanceof WriteLimitReachedException) {
            throw (SAXException)throwable0;
        }
        WriteLimitReachedException.throwIfWriteLimitReached(throwable0.getCause(), v + 1);
    }
}

