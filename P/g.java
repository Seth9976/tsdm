package P;

import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.U;
import androidx.datastore.preferences.protobuf.V;
import androidx.datastore.preferences.protobuf.b;
import androidx.datastore.preferences.protobuf.u;
import androidx.datastore.preferences.protobuf.v;
import androidx.datastore.preferences.protobuf.w;
import androidx.datastore.preferences.protobuf.x;
import java.util.ArrayList;
import java.util.Set;

public final class g extends w {
    private static final g DEFAULT_INSTANCE = null;
    private static volatile S PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private x strings_;

    static {
        g g0 = new g();
        g.DEFAULT_INSTANCE = g0;
        w.j(g.class, g0);
    }

    public g() {
        this.strings_ = U.l;
    }

    @Override  // androidx.datastore.preferences.protobuf.w
    public final Object c(int v) {
        switch(i.b(v)) {
            case 0: {
                return (byte)1;
            }
            case 1: {
                return null;
            }
            case 2: {
                return new V(g.DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001A", new Object[]{"strings_"});
            }
            case 3: {
                return new g();
            }
            case 4: {
                return new f(g.DEFAULT_INSTANCE);  // 初始化器: Landroidx/datastore/preferences/protobuf/u;-><init>(Landroidx/datastore/preferences/protobuf/w;)V
            }
            case 5: {
                return g.DEFAULT_INSTANCE;
            }
            case 6: {
                S s0 = g.PARSER;
                if(s0 == null) {
                    Class class0 = g.class;
                    synchronized(class0) {
                        S s1 = g.PARSER;
                        if(s1 == null) {
                            s1 = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
                            g.PARSER = s1;
                        }
                        return s1;
                    }
                }
                return s0;
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }

    public static void l(g g0, Set set0) {
        x x0 = g0.strings_;
        if(!((b)x0).i) {
            int v = ((U)x0).k;
            g0.strings_ = ((U)x0).l((v == 0 ? 10 : v * 2));
        }
        x x1 = g0.strings_;
        set0.getClass();
        if(x1 instanceof ArrayList) {
            ((ArrayList)x1).ensureCapacity(set0.size() + ((U)x1).k);
        }
        int v1 = ((U)x1).k;
        for(Object object0: set0) {
            if(object0 == null) {
                String s = "Element at index " + (((U)x1).k - v1) + " is null.";
                for(int v2 = ((U)x1).k - 1; v2 >= v1; --v2) {
                    ((U)x1).remove(v2);
                }
                throw new NullPointerException(s);
            }
            ((U)x1).add(object0);
        }
    }

    public static g m() {
        return g.DEFAULT_INSTANCE;
    }

    public final x n() {
        return this.strings_;
    }

    public static f o() {
        return (f)(((u)g.DEFAULT_INSTANCE.c(5)));
    }
}

