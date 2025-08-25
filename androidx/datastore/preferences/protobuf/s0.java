package androidx.datastore.preferences.protobuf;

import java.io.Serializable;

public enum s0 {
    INT(0),
    LONG(0L),
    FLOAT(0.0f),
    DOUBLE(0.0),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(g.k),
    ENUM(null),
    MESSAGE(null);

    public final Serializable i;

    public s0(Serializable serializable0) {
        this.i = serializable0;
    }
}

