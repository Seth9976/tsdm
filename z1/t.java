package z1;

import H1.u0;

public abstract class t {
    public static final u a;

    static {
        u u0 = null;
        try {
            u0 = (u)u0.class.newInstance();
        }
        catch(ClassCastException | ClassNotFoundException | InstantiationException | IllegalAccessException unused_ex) {
        }
        if(u0 == null) {
            u0 = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
        }
        t.a = u0;
    }
}

