package org.apache.tika.pipes.emitter;

import java.util.List;

public abstract class AbstractEmitter implements Emitter {
    private String name;

    @Override  // org.apache.tika.pipes.emitter.Emitter
    public void emit(List list0) {
        for(Object object0: list0) {
            this.emit(((EmitData)object0).getEmitKey().getEmitKey(), ((EmitData)object0).getMetadataList(), ((EmitData)object0).getParseContext());
        }
    }

    @Override  // org.apache.tika.pipes.emitter.Emitter
    public String getName() {
        return this.name;
    }

    public void setName(String s) {
        this.name = s;
    }
}

