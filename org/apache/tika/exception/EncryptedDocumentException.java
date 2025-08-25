package org.apache.tika.exception;

public class EncryptedDocumentException extends TikaException {
    public EncryptedDocumentException() {
        super("Unable to process: document is encrypted");
    }

    public EncryptedDocumentException(String s) {
        super(s);
    }

    public EncryptedDocumentException(String s, Throwable throwable0) {
        super(s, throwable0);
    }

    public EncryptedDocumentException(Throwable throwable0) {
        super("Unable to process: document is encrypted", throwable0);
    }
}

