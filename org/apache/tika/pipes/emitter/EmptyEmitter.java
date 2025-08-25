package org.apache.tika.pipes.emitter;

import java.util.List;
import org.apache.tika.parser.ParseContext;

public class EmptyEmitter implements Emitter {
    @Override  // org.apache.tika.pipes.emitter.Emitter
    public void emit(String s, List list0, ParseContext parseContext0) {
    }

    @Override  // org.apache.tika.pipes.emitter.Emitter
    public void emit(List list0) {
    }

    @Override  // org.apache.tika.pipes.emitter.Emitter
    public String getName() {
        return "empty";
    }
}

