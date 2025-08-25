package com.google.protobuf;

public abstract class n0 {
    public static final m0 a;
    public static final m0 b;

    static {
        m0 m00 = null;
        try {
            m00 = (m0)Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor().newInstance();
        }
        catch(Exception unused_ex) {
        }
        n0.a = m00;
        n0.b = new m0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }
}

