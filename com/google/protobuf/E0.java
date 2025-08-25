package com.google.protobuf;

public abstract class e0 {
    public static final d0 a;
    public static final d0 b;

    static {
        d0 d00 = null;
        try {
            d00 = (d0)Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor().newInstance();
        }
        catch(Exception unused_ex) {
        }
        e0.a = d00;
        e0.b = new d0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }
}

