package org.apache.tika.pipes.emitter;

import org.apache.tika.exception.TikaException;

public class TikaEmitterException extends TikaException {
    public TikaEmitterException(String s) {
        super(s);
    }

    public TikaEmitterException(String s, Throwable throwable0) {
        super(s, throwable0);
    }
}

