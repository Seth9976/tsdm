package org.apache.tika.mime;

import org.apache.tika.exception.TikaException;

public class MimeTypeException extends TikaException {
    public MimeTypeException(String s) {
        super(s);
    }

    public MimeTypeException(String s, Throwable throwable0) {
        super(s, throwable0);
    }
}

