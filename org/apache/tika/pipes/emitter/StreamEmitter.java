package org.apache.tika.pipes.emitter;

import java.io.InputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;

public interface StreamEmitter extends Emitter {
    void emit(String arg1, InputStream arg2, Metadata arg3, ParseContext arg4);
}

