package P;

import androidx.datastore.preferences.protobuf.A;
import androidx.datastore.preferences.protobuf.I;
import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.T;
import androidx.datastore.preferences.protobuf.V;
import androidx.datastore.preferences.protobuf.W;
import androidx.datastore.preferences.protobuf.c0;
import androidx.datastore.preferences.protobuf.k;
import androidx.datastore.preferences.protobuf.o;
import androidx.datastore.preferences.protobuf.u;
import androidx.datastore.preferences.protobuf.v;
import androidx.datastore.preferences.protobuf.w;
import j..util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

public final class e extends w {
    private static final e DEFAULT_INSTANCE = null;
    private static volatile S PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private I preferences_;

    static {
        e e0 = new e();
        e.DEFAULT_INSTANCE = e0;
        w.j(e.class, e0);
    }

    public e() {
        this.preferences_ = I.j;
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
                return new V(e.DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", d.a});
            }
            case 3: {
                return new e();
            }
            case 4: {
                return new c(e.DEFAULT_INSTANCE);  // 初始化器: Landroidx/datastore/preferences/protobuf/u;-><init>(Landroidx/datastore/preferences/protobuf/w;)V
            }
            case 5: {
                return e.DEFAULT_INSTANCE;
            }
            case 6: {
                S s0 = e.PARSER;
                if(s0 == null) {
                    Class class0 = e.class;
                    synchronized(class0) {
                        S s1 = e.PARSER;
                        if(s1 == null) {
                            s1 = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
                            e.PARSER = s1;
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

    public static I l(e e0) {
        I i0 = e0.preferences_;
        if(!i0.i) {
            e0.preferences_ = i0.b();
        }
        return e0.preferences_;
    }

    public final Map m() {
        return DesugarCollections.unmodifiableMap(this.preferences_);
    }

    public static c n() {
        return (c)(((u)e.DEFAULT_INSTANCE.c(5)));
    }

    public static e o(InputStream inputStream0) {
        androidx.datastore.preferences.protobuf.i i0 = new androidx.datastore.preferences.protobuf.i(inputStream0);
        o o0 = o.a();
        w w0 = e.DEFAULT_INSTANCE.i();
        try {
            T.c.getClass();
            Class class0 = w0.getClass();
            W w1 = T.c.a(class0);
            w1.e(w0, (i0.b == null ? new k(i0) : i0.b), o0);
            w1.c(w0);
        }
        catch(A a0) {
            if(a0.i) {
                a0 = new A(a0.getMessage(), a0);  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
            }
            throw a0;
        }
        catch(c0 c00) {
            throw new A(c00.getMessage());  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
        }
        catch(IOException iOException0) {
            throw iOException0.getCause() instanceof A ? ((A)iOException0.getCause()) : new A(iOException0.getMessage(), iOException0);  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V
        }
        catch(RuntimeException runtimeException0) {
            if(runtimeException0.getCause() instanceof A) {
                throw (A)runtimeException0.getCause();
            }
            throw runtimeException0;
        }
        if(!w.f(w0, true)) {
            throw new A("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");  // 初始化器: Ljava/io/IOException;-><init>(Ljava/lang/String;)V
        }
        return (e)w0;
    }
}

