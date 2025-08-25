package com.google.protobuf;

public abstract class e {
    public static final Class a;

    static {
        Class class0 = null;
        try {
            class0 = Class.forName("libcore.io.Memory");
        }
        catch(Throwable unused_ex) {
        }
        e.a = class0;
    }
}

