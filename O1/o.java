package O1;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import m1.f;
import n1.B;
import n1.l;
import n1.m;
import n1.n;
import n1.y;
import z1.i;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class o extends Enum {
    public static final enum o A;
    public static final enum o B;
    public static final enum o C;
    public static final enum o D;
    public static final enum o E;
    public static final o[] F;
    public final boolean i;
    public static final HashMap j;
    public static final enum o k;
    public static final enum o l;
    public static final enum o m;
    public static final enum o n;
    public static final enum o o;
    public static final enum o p;
    public static final enum o q;
    public static final enum o r;
    public static final enum o s;
    public static final enum o t;
    public static final enum o u;
    public static final enum o v;
    public static final enum o w;
    public static final enum o x;
    public static final enum o y;
    public static final enum o z;

    static {
        int v3;
        o.k = new o("CLASS", 0, true);
        o.l = new o("ANNOTATION_CLASS", 1, true);
        o.m = new o("TYPE_PARAMETER", 2, false);
        o.n = new o("PROPERTY", 3, true);
        o.o = new o("FIELD", 4, true);
        o.p = new o("LOCAL_VARIABLE", 5, true);
        o.q = new o("VALUE_PARAMETER", 6, true);
        o.r = new o("CONSTRUCTOR", 7, true);
        o.s = new o("FUNCTION", 8, true);
        o.t = new o("PROPERTY_GETTER", 9, true);
        o.u = new o("PROPERTY_SETTER", 10, true);
        o.v = new o("TYPE", 11, false);
        o o0 = new o("EXPRESSION", 12, false);
        o.w = new o("FILE", 13, false);
        o o1 = new o("TYPEALIAS", 14, false);
        o o2 = new o("TYPE_PROJECTION", 15, false);
        o o3 = new o("STAR_PROJECTION", 16, false);
        o o4 = new o("PROPERTY_PARAMETER", 17, false);
        o.x = new o("CLASS_ONLY", 18, false);
        o.y = new o("OBJECT", 19, false);
        o.z = new o("STANDALONE_OBJECT", 20, false);
        o.A = new o("COMPANION_OBJECT", 21, false);
        o.B = new o("INTERFACE", 22, false);
        o.C = new o("ENUM_CLASS", 23, false);
        o.D = new o("ENUM_ENTRY", 24, false);
        o.E = new o("LOCAL_CLASS", 25, false);
        o.F = new o[]{o.k, o.l, o.m, o.n, o.o, o.p, o.q, o.r, o.s, o.t, o.u, o.v, o0, o.w, o1, o2, o3, o4, o.x, o.y, o.z, o.A, o.B, o.C, o.D, o.E, new o("LOCAL_FUNCTION", 26, false), new o("MEMBER_FUNCTION", 27, false), new o("TOP_LEVEL_FUNCTION", 28, false), new o("MEMBER_PROPERTY", 29, false), new o("MEMBER_PROPERTY_WITH_BACKING_FIELD", 30, false), new o("MEMBER_PROPERTY_WITH_DELEGATE", 0x1F, false), new o("MEMBER_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 0x20, false), new o("TOP_LEVEL_PROPERTY", 33, false), new o("TOP_LEVEL_PROPERTY_WITH_BACKING_FIELD", 34, false), new o("TOP_LEVEL_PROPERTY_WITH_DELEGATE", 35, false), new o("TOP_LEVEL_PROPERTY_WITHOUT_FIELD_OR_DELEGATE", 36, false), new o("BACKING_FIELD", 37, true), new o("INITIALIZER", 38, false), new o("DESTRUCTURING_DECLARATION", 39, false), new o("LAMBDA_EXPRESSION", 40, false), new o("ANONYMOUS_FUNCTION", 41, false), new o("OBJECT_LITERAL", 42, false)};
        o.j = new HashMap();
        o[] arr_o = (o[])o.F.clone();
        for(int v = 0; v < arr_o.length; ++v) {
            o o5 = arr_o[v];
            o.j.put(o5.name(), o5);
        }
        o[] arr_o1 = (o[])o.F.clone();
        ArrayList arrayList0 = new ArrayList();
        for(int v1 = 0; v1 < arr_o1.length; ++v1) {
            o o6 = arr_o1[v1];
            if(o6.i) {
                arrayList0.add(o6);
            }
        }
        if(arrayList0 instanceof Collection) {
            switch(arrayList0.size()) {
                case 0: {
                    break;
                }
                case 1: {
                    i.d(Collections.singleton((arrayList0 instanceof List ? arrayList0.get(0) : arrayList0.iterator().next())), "singleton(...)");
                    break;
                }
                default: {
                    int v2 = arrayList0.size();
                    if(v2 < 0) {
                        v3 = v2;
                    }
                    else if(v2 < 3) {
                        v3 = v2 + 1;
                    }
                    else {
                        v3 = v2 >= 0x40000000 ? 0x7FFFFFFF : ((int)(((float)v2) / 0.75f + 1.0f));
                    }
                    l.Y(arrayList0, new LinkedHashSet(v3));
                }
            }
        }
        else {
            Set set0 = new LinkedHashSet();
            i.e(arrayList0, "<this>");
            for(Object object0: arrayList0) {
                ((AbstractCollection)set0).add(object0);
            }
            if(set0.size() == 1) {
                Object object1 = set0.iterator().next();
                i.d(Collections.singleton(object1), "singleton(...)");
            }
        }
        Object[] arr_object = (o[])o.F.clone();
        i.e(arr_object, "<this>");
        switch(arr_object.length) {
            case 0: {
                break;
            }
            case 1: {
                B.p(arr_object[0]);
                break;
            }
            default: {
                Set set1 = new LinkedHashSet(y.n(arr_object.length));
                for(int v4 = 0; v4 < arr_object.length; ++v4) {
                    set1.add(arr_object[v4]);
                }
            }
        }
        Object[] arr_object1 = {o.l, o.k};
        i.e(arr_object1, "<this>");
        i.d(Arrays.asList(arr_object1), "asList(...)");
        Object[] arr_object2 = {o.E, o.k};
        i.e(arr_object2, "<this>");
        i.d(Arrays.asList(arr_object2), "asList(...)");
        Object[] arr_object3 = {o.x, o.k};
        i.e(arr_object3, "elements");
        n1.i.x(arr_object3);
        Object[] arr_object4 = {o.A, o.y, o.k};
        i.e(arr_object4, "elements");
        n1.i.x(arr_object4);
        Object[] arr_object5 = {o.z, o.y, o.k};
        i.e(arr_object5, "elements");
        n1.i.x(arr_object5);
        Object[] arr_object6 = {o.B, o.k};
        i.e(arr_object6, "elements");
        n1.i.x(arr_object6);
        n.q(new o[]{o.C, o.k});
        n.q(new o[]{o.D, o.n, o.o});
        m.j(o.u);
        m.j(o.t);
        m.j(o.s);
        m.j(o.w);
        y.p(new f[]{new f(e.p, o.q), new f(e.j, o.o), new f(e.l, o.n), new f(e.k, o.w), new f(e.m, o.t), new f(e.n, o.u), new f(e.o, o.q), new f(e.q, o.q), new f(e.r, o.o)});
    }

    public o(String s, int v, boolean z) {
        super(s, v);
        this.i = z;
    }

    public static o valueOf(String s) {
        return (o)Enum.valueOf(o.class, s);
    }

    public static o[] values() [...] // Inlined contents
}

