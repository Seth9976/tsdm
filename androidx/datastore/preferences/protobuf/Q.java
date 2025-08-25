package androidx.datastore.preferences.protobuf;

public abstract class q {
    public static final p a;
    public static final p b;

    static {
        p p0;
        q.a = new p();  // 初始化器: Ljava/lang/Object;-><init>()V
        try {
            p0 = null;
            p0 = (p)Class.forName("androidx.datastore.preferences.protobuf.ExtensionSchemaFull").getDeclaredConstructor().newInstance();
        }
        catch(Exception unused_ex) {
        }
        q.b = p0;
    }
}

