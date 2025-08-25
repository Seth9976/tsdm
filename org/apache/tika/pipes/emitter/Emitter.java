package org.apache.tika.pipes.emitter;

import java.util.List;
import org.apache.tika.parser.ParseContext;

public interface Emitter {
    void emit(String arg1, List arg2, ParseContext arg3);

    void emit(List arg1);

    String getName();
}

