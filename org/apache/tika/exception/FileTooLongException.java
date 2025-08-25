package org.apache.tika.exception;

import java.io.IOException;

public class FileTooLongException extends IOException {
    public FileTooLongException(long v, long v1) {
        super(FileTooLongException.msg(v, v1));
    }

    public FileTooLongException(String s) {
        super(s);
    }

    private static String msg(long v, long v1) {
        return "File is " + v + " bytes, but " + v1 + " is the maximum length allowed.  You can modify maxLength via the setter on the fetcher.";
    }
}

