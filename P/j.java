package P;

import androidx.datastore.preferences.protobuf.S;
import androidx.datastore.preferences.protobuf.V;
import androidx.datastore.preferences.protobuf.u;
import androidx.datastore.preferences.protobuf.v;
import androidx.datastore.preferences.protobuf.w;

public final class j extends w {
    public static final int BOOLEAN_FIELD_NUMBER = 1;
    public static final int BYTES_FIELD_NUMBER = 8;
    private static final j DEFAULT_INSTANCE = null;
    public static final int DOUBLE_FIELD_NUMBER = 7;
    public static final int FLOAT_FIELD_NUMBER = 2;
    public static final int INTEGER_FIELD_NUMBER = 3;
    public static final int LONG_FIELD_NUMBER = 4;
    private static volatile S PARSER = null;
    public static final int STRING_FIELD_NUMBER = 5;
    public static final int STRING_SET_FIELD_NUMBER = 6;
    private int valueCase_;
    private Object value_;

    static {
        j j0 = new j();
        j.DEFAULT_INSTANCE = j0;
        w.j(j.class, j0);
    }

    public j() {
        this.valueCase_ = 0;
    }

    public final String A() {
        return this.valueCase_ == 5 ? ((String)this.value_) : "";
    }

    public final g B() {
        return this.valueCase_ == 6 ? ((g)this.value_) : g.m();
    }

    public final int C() {
        switch(this.valueCase_) {
            case 0: {
                return 9;
            }
            case 1: {
                return 1;
            }
            case 2: {
                return 2;
            }
            case 3: {
                return 3;
            }
            case 4: {
                return 4;
            }
            case 5: {
                return 5;
            }
            case 6: {
                return 6;
            }
            case 7: {
                return 7;
            }
            case 8: {
                return 8;
            }
            default: {
                return 0;
            }
        }
    }

    public static h D() {
        return (h)(((u)j.DEFAULT_INSTANCE.c(5)));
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
                return new V(j.DEFAULT_INSTANCE, "\u0001\b\u0001\u0000\u0001\b\b\u0000\u0000\u0000\u0001:\u0000\u00024\u0000\u00037\u0000\u00045\u0000\u0005;\u0000\u0006<\u0000\u00073\u0000\b=\u0000", new Object[]{"value_", "valueCase_", g.class});
            }
            case 3: {
                return new j();
            }
            case 4: {
                return new h(j.DEFAULT_INSTANCE);  // 初始化器: Landroidx/datastore/preferences/protobuf/u;-><init>(Landroidx/datastore/preferences/protobuf/w;)V
            }
            case 5: {
                return j.DEFAULT_INSTANCE;
            }
            case 6: {
                S s0 = j.PARSER;
                if(s0 == null) {
                    Class class0 = j.class;
                    synchronized(class0) {
                        S s1 = j.PARSER;
                        if(s1 == null) {
                            s1 = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
                            j.PARSER = s1;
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

    public static void l(j j0, long v) {
        j0.valueCase_ = 4;
        j0.value_ = v;
    }

    public static void m(j j0, String s) {
        j0.getClass();
        s.getClass();
        j0.valueCase_ = 5;
        j0.value_ = s;
    }

    public static void n(j j0, g g0) {
        j0.getClass();
        j0.value_ = g0;
        j0.valueCase_ = 6;
    }

    public static void o(j j0, double f) {
        j0.valueCase_ = 7;
        j0.value_ = f;
    }

    public static void p(j j0, androidx.datastore.preferences.protobuf.g g0) {
        j0.getClass();
        j0.valueCase_ = 8;
        j0.value_ = g0;
    }

    public static void q(j j0, boolean z) {
        j0.valueCase_ = 1;
        j0.value_ = Boolean.valueOf(z);
    }

    public static void r(j j0, float f) {
        j0.valueCase_ = 2;
        j0.value_ = f;
    }

    public static void s(j j0, int v) {
        j0.valueCase_ = 3;
        j0.value_ = v;
    }

    public final boolean t() {
        return this.valueCase_ == 1 ? ((Boolean)this.value_).booleanValue() : false;
    }

    public final androidx.datastore.preferences.protobuf.g u() {
        return this.valueCase_ == 8 ? ((androidx.datastore.preferences.protobuf.g)this.value_) : androidx.datastore.preferences.protobuf.g.k;
    }

    public static j v() {
        return j.DEFAULT_INSTANCE;
    }

    public final double w() {
        return this.valueCase_ == 7 ? ((double)(((Double)this.value_))) : 0.0;
    }

    public final float x() {
        return this.valueCase_ == 2 ? ((float)(((Float)this.value_))) : 0.0f;
    }

    public final int y() {
        return this.valueCase_ == 3 ? ((int)(((Integer)this.value_))) : 0;
    }

    public final long z() {
        return this.valueCase_ == 4 ? ((long)(((Long)this.value_))) : 0L;
    }
}

