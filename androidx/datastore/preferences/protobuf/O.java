package androidx.datastore.preferences.protobuf;

public final class o {
    public static volatile o a;
    public static final o b;

    static {
        o.b = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static o a() {
        o o0 = o.a;
        if(o0 == null) {
            synchronized(o.class) {
                o o1 = o.a;
                if(o1 == null) {
                    o o2 = null;
                    Class class1 = n.a;
                    if(class1 != null) {
                        try {
                            o2 = (o)class1.getDeclaredMethod("getEmptyRegistry").invoke(null);
                        }
                        catch(Exception unused_ex) {
                        }
                    }
                    o1 = o2 == null ? o.b : o2;
                    o.a = o1;
                }
                return o1;
            }
        }
        return o0;
    }
}

