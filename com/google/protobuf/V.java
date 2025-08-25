package com.google.protobuf;

public final class v {
    public static volatile v a;
    public static final v b;

    static {
        v.b = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static v a() {
        v v0 = v.a;
        if(v0 == null) {
            synchronized(v.class) {
                v v2 = v.a;
                if(v2 == null) {
                    v v3 = null;
                    Class class1 = u.a;
                    if(class1 != null) {
                        try {
                            v3 = (v)class1.getDeclaredMethod("getEmptyRegistry").invoke(null);
                        }
                        catch(Exception unused_ex) {
                        }
                    }
                    v2 = v3 == null ? v.b : v3;
                    v.a = v2;
                }
                return v2;
            }
        }
        return v0;
    }
}

