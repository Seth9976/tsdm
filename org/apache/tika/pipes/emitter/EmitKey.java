package org.apache.tika.pipes.emitter;

import j..util.Objects;
import java.io.Serializable;

public class EmitKey implements Serializable {
    public static EmitKey NO_EMIT = null;
    private String emitKey;
    private String emitterName;
    private static final long serialVersionUID = 0xCA68986646276CECL;

    static {
        EmitKey.NO_EMIT = new EmitKey(null, null);
    }

    public EmitKey() {
    }

    public EmitKey(String s, String s1) {
        this.emitterName = s;
        this.emitKey = s1;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 != null && this.getClass() == object0.getClass() && Objects.equals(this.emitterName, ((EmitKey)object0).emitterName) ? Objects.equals(this.emitKey, ((EmitKey)object0).emitKey) : false;
    }

    public String getEmitKey() {
        return this.emitKey;
    }

    public String getEmitterName() {
        return this.emitterName;
    }

    @Override
    public int hashCode() {
        int v = 0;
        int v1 = this.emitterName == null ? 0 : this.emitterName.hashCode();
        String s = this.emitKey;
        if(s != null) {
            v = s.hashCode();
        }
        return v1 * 0x1F + v;
    }

    @Override
    public String toString() {
        return "EmitterKey{emitterName=\'" + this.emitterName + "\', emitterKey=\'" + this.emitKey + "\'}";
    }
}

