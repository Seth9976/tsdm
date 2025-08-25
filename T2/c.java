package t2;

import K1.k;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;

public enum c {
    BOOLEAN(k.n, "boolean", "Z", "java.lang.Boolean"),
    CHAR(k.o, "char", "C", "java.lang.Character"),
    BYTE(k.p, "byte", "B", "java.lang.Byte"),
    SHORT(k.q, "short", "S", "java.lang.Short"),
    INT(k.r, "int", "I", "java.lang.Integer"),
    FLOAT(k.s, "float", "F", "java.lang.Float"),
    LONG(k.t, "long", "J", "java.lang.Long"),
    DOUBLE(k.u, "double", "D", "java.lang.Double");

    public final k i;
    public final String j;
    public final String k;
    public final l2.c l;
    public static final HashSet u;
    public static final HashMap v;
    public static final EnumMap w;
    public static final HashMap x;
    public static final c[] y;

    static {
        arr_c[0] = c.m;
        arr_c[1] = c.n;
        arr_c[2] = c.o;
        arr_c[3] = c.p;
        arr_c[4] = c.q;
        arr_c[5] = c.r;
        arr_c[6] = c.s;
        arr_c[7] = c.t;
        c.y = arr_c;
        c.u = new HashSet();
        c.v = new HashMap();
        c.w = new EnumMap(k.class);
        c.x = new HashMap();
        c[] arr_c1 = (c[])c.y.clone();
        for(int v = 0; v < arr_c1.length; ++v) {
            c c0 = arr_c1[v];
            l2.c c1 = c0.e();
            c.u.add(c1);
            c.v.put(c0.j, c0);
            k k0 = c0.d();
            c.w.put(k0, c0);
            String s = c0.c();
            c.x.put(s, c0);
        }
    }

    public c(k k0, String s1, String s2, String s3) {
        if(k0 != null) {
            super(s, v);
            this.i = k0;
            this.j = s1;
            this.k = s2;
            this.l = new l2.c(s3);
            return;
        }
        c.a(6);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 2 || v == 4 || (v == 10 || v == 11 || v == 12 || v == 13) ? 2 : 3)];
        switch(v) {
            case 3: {
                arr_object[0] = "type";
                break;
            }
            case 6: {
                arr_object[0] = "primitiveType";
                break;
            }
            case 1: 
            case 7: {
                arr_object[0] = "name";
                break;
            }
            case 5: 
            case 8: {
                arr_object[0] = "desc";
                break;
            }
            case 9: {
                arr_object[0] = "wrapperClassName";
                break;
            }
            case 2: 
            case 4: 
            case 10: 
            case 11: 
            case 12: 
            case 13: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                break;
            }
            default: {
                arr_object[0] = "className";
            }
        }
        if(v == 2 || v == 4) {
            arr_object[1] = "get";
        }
        else {
            switch(v) {
                case 10: {
                    arr_object[1] = "getPrimitiveType";
                    break;
                }
                case 11: {
                    arr_object[1] = "getJavaKeywordName";
                    break;
                }
                case 12: {
                    arr_object[1] = "getDesc";
                    break;
                }
                case 13: {
                    arr_object[1] = "getWrapperFqName";
                    break;
                }
                default: {
                    arr_object[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmPrimitiveType";
                }
            }
        }
        switch(v) {
            case 1: 
            case 3: {
                arr_object[2] = "get";
                break;
            }
            case 5: {
                arr_object[2] = "getByDesc";
                break;
            }
            case 6: 
            case 7: 
            case 8: 
            case 9: {
                arr_object[2] = "<init>";
                break;
            }
            case 2: 
            case 4: 
            case 10: 
            case 11: 
            case 12: 
            case 13: {
                break;
            }
            default: {
                arr_object[2] = "isWrapperClassName";
            }
        }
        String s = String.format((v == 2 || v == 4 || (v == 10 || v == 11 || v == 12 || v == 13) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter \'%s\' of %s.%s must not be null"), arr_object);
        IllegalStateException illegalStateException0 = v == 2 || v == 4 || (v == 10 || v == 11 || v == 12 || v == 13) ? new IllegalStateException(s) : new IllegalArgumentException(s);
        throw illegalStateException0;
    }

    public static c b(String s) {
        c c0 = (c)c.v.get(s);
        if(c0 == null) {
            throw new AssertionError("Non-primitive type name passed: " + s);
        }
        return c0;
    }

    public final String c() {
        String s = this.k;
        if(s != null) {
            return s;
        }
        c.a(12);
        throw null;
    }

    public final k d() {
        k k0 = this.i;
        if(k0 != null) {
            return k0;
        }
        c.a(10);
        throw null;
    }

    public final l2.c e() {
        l2.c c0 = this.l;
        if(c0 != null) {
            return c0;
        }
        c.a(13);
        throw null;
    }
}

