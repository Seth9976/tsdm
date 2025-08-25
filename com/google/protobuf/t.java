package com.google.protobuf;

import java.io.Serializable;

public enum T {
    VOID(Void.class, null),
    INT(Integer.class, 0),
    LONG(Long.class, 0L),
    FLOAT(Float.class, 0.0f),
    DOUBLE(Double.class, 0.0),
    BOOLEAN(Boolean.class, Boolean.FALSE),
    STRING(String.class, ""),
    BYTE_STRING(k.class, k.j),
    ENUM(Integer.class, null),
    MESSAGE(Object.class, null);

    public final Serializable i;

    public T(Class class0, Serializable serializable0) {
        this.i = serializable0;
    }
}

