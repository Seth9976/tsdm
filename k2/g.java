package k2;

import M2.b;
import M2.q;
import N2.m;
import i2.f;
import j2.h;
import j2.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import m2.d;
import n1.l;
import n1.n;
import n1.o;
import n1.w;
import n1.x;
import n1.y;
import z1.i;

public final class g implements f {
    public final String[] i;
    public final Set j;
    public final ArrayList k;
    public static final List l;

    static {
        List list0 = n.q(new String[]{"kotlin" + "/Any", "kotlin" + "/Nothing", "kotlin" + "/Unit", "kotlin" + "/Throwable", "kotlin" + "/Number", "kotlin" + "/Byte", "kotlin" + "/Double", "kotlin" + "/Float", "kotlin" + "/Int", "kotlin" + "/Long", "kotlin" + "/Short", "kotlin" + "/Boolean", "kotlin" + "/Char", "kotlin" + "/CharSequence", "kotlin" + "/String", "kotlin" + "/Comparable", "kotlin" + "/Enum", "kotlin" + "/Array", "kotlin" + "/ByteArray", "kotlin" + "/DoubleArray", "kotlin" + "/FloatArray", "kotlin" + "/IntArray", "kotlin" + "/LongArray", "kotlin" + "/ShortArray", "kotlin" + "/BooleanArray", "kotlin" + "/CharArray", "kotlin" + "/Cloneable", "kotlin" + "/Annotation", "kotlin" + "/collections/Iterable", "kotlin" + "/collections/MutableIterable", "kotlin" + "/collections/Collection", "kotlin" + "/collections/MutableCollection", "kotlin" + "/collections/List", "kotlin" + "/collections/MutableList", "kotlin" + "/collections/Set", "kotlin" + "/collections/MutableSet", "kotlin" + "/collections/Map", "kotlin" + "/collections/MutableMap", "kotlin" + "/collections/Map.Entry", "kotlin" + "/collections/MutableMap.MutableEntry", "kotlin" + "/collections/Iterator", "kotlin" + "/collections/MutableIterator", "kotlin" + "/collections/ListIterator", "kotlin" + "/collections/MutableListIterator"});
        g.l = list0;
        q q0 = l.c0(list0);
        int v = y.n(o.u(q0));
        if(v < 16) {
            v = 16;
        }
        LinkedHashMap linkedHashMap0 = new LinkedHashMap(v);
        Iterator iterator0 = q0.iterator();
        while(((b)iterator0).j.hasNext()) {
            x x0 = (x)((b)iterator0).next();
            linkedHashMap0.put(((String)x0.b), x0.a);
        }
    }

    public g(j j0, String[] arr_s) {
        i.e(arr_s, "strings");
        List list0 = j0.k;
        Set set0 = list0.isEmpty() ? w.i : l.b0(list0);
        List list1 = j0.j;
        i.d(list1, "types.recordList");
        ArrayList arrayList0 = new ArrayList();
        arrayList0.ensureCapacity(list1.size());
        for(Object object0: list1) {
            j2.i i0 = (j2.i)object0;
            int v = i0.k;
            for(int v1 = 0; v1 < v; ++v1) {
                arrayList0.add(i0);
            }
        }
        arrayList0.trimToSize();
        super();
        this.i = arr_s;
        this.j = set0;
        this.k = arrayList0;
    }

    @Override  // i2.f
    public final boolean G(int v) {
        return this.j.contains(v);
    }

    @Override  // i2.f
    public final String p(int v) {
        String s;
        j2.i i0 = (j2.i)this.k.get(v);
        int v1 = i0.j;
        if((v1 & 4) == 4) {
            Object object0 = i0.m;
            if(object0 instanceof String) {
                s = (String)object0;
            }
            else {
                String s1 = ((d)object0).v();
                if(((d)object0).p()) {
                    i0.m = s1;
                }
                s = s1;
            }
        }
        else if((v1 & 2) == 2) {
            List list0 = g.l;
            int v2 = i0.l;
            s = v2 < 0 || v2 >= list0.size() ? this.i[v] : ((String)list0.get(v2));
        }
        else {
            s = this.i[v];
        }
        if(i0.o.size() >= 2) {
            List list1 = i0.o;
            i.d(list1, "substringIndexList");
            Integer integer0 = (Integer)list1.get(0);
            Integer integer1 = (Integer)list1.get(1);
            i.d(integer0, "begin");
            if(((int)integer0) >= 0) {
                i.d(integer1, "end");
                if(((int)integer0) <= ((int)integer1) && ((int)integer1) <= s.length()) {
                    s = s.substring(((int)integer0), ((int)integer1));
                    i.d(s, "this as java.lang.String…ing(startIndex, endIndex)");
                }
            }
        }
        if(i0.q.size() >= 2) {
            List list2 = i0.q;
            i.d(list2, "replaceCharList");
            Integer integer2 = (Integer)list2.get(0);
            Integer integer3 = (Integer)list2.get(1);
            i.d(s, "string");
            s = m.Z(s, ((char)(((int)integer2))), ((char)(((int)integer3))));
        }
        switch((i0.n == null ? h.j : i0.n).ordinal()) {
            case 1: {
                i.d(s, "string");
                s = m.Z(s, '$', '.');
                break;
            }
            case 2: {
                if(s.length() >= 2) {
                    s = s.substring(1, s.length() - 1);
                    i.d(s, "this as java.lang.String…ing(startIndex, endIndex)");
                }
                s = m.Z(s, '$', '.');
            }
        }
        i.d(s, "string");
        return s;
    }

    @Override  // i2.f
    public final String u0(int v) {
        return this.p(v);
    }
}

