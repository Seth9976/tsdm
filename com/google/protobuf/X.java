package com.google.protobuf;

public abstract class x {
    public static final w a;
    public static final w b;

    static {
        w w0;
        x.a = new w();  // 初始化器: Ljava/lang/Object;-><init>()V
        try {
            w0 = null;
            w0 = (w)Class.forName("com.google.protobuf.ExtensionSchemaFull").getDeclaredConstructor().newInstance();
        }
        catch(Exception unused_ex) {
        }
        x.b = w0;
    }
}

