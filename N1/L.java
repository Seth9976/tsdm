package n1;

import C2.X;
import D1.c;
import M2.p;
import M2.q;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.RandomAccess;
import java.util.Set;
import m1.f;
import s3.h;
import y1.b;
import z1.i;

public abstract class l extends s {
    public static boolean A(Collection collection0, Object object0) {
        i.e(collection0, "<this>");
        return collection0.contains(object0);
    }

    public static List B(List list0) {
        int v = list0.size();
        if(v - 1 <= 0) {
            return u.i;
        }
        if(v - 1 == 1) {
            return m.j(l.L(list0));
        }
        List list1 = new ArrayList(v - 1);
        if(list0 instanceof RandomAccess) {
            int v2 = list0.size();
            for(int v1 = 1; v1 < v2; ++v1) {
                ((ArrayList)list1).add(list0.get(v1));
            }
            return list1;
        }
        ListIterator listIterator0 = list0.listIterator(1);
        while(listIterator0.hasNext()) {
            Object object0 = listIterator0.next();
            ((ArrayList)list1).add(object0);
        }
        return list1;
    }

    public static List C(List list0) {
        i.e(list0, "<this>");
        int v = list0.size() - 1;
        if(v < 0) {
            v = 0;
        }
        return l.X(v, list0);
    }

    public static Object D(Collection collection0) {
        i.e(collection0, "<this>");
        if(collection0 instanceof List) {
            return l.E(((List)collection0));
        }
        Iterator iterator0 = collection0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        return iterator0.next();
    }

    public static Object E(List list0) {
        i.e(list0, "<this>");
        if(list0.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list0.get(0);
    }

    public static Object F(Iterable iterable0) {
        if(iterable0 instanceof List) {
            return ((List)iterable0).isEmpty() ? null : ((List)iterable0).get(0);
        }
        Iterator iterator0 = iterable0.iterator();
        return !iterator0.hasNext() ? null : iterator0.next();
    }

    // 去混淆评级： 低(20)
    public static Object G(List list0) {
        return list0.isEmpty() ? null : list0.get(0);
    }

    public static Object H(int v, List list0) {
        i.e(list0, "<this>");
        return v < 0 || v >= list0.size() ? null : list0.get(v);
    }

    public static final void I(Iterable iterable0, StringBuilder stringBuilder0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, CharSequence charSequence3, b b0) {
        i.e(iterable0, "<this>");
        i.e(stringBuilder0, "buffer");
        i.e(charSequence1, "prefix");
        i.e(charSequence2, "postfix");
        stringBuilder0.append(charSequence1);
        int v = 0;
        for(Object object0: iterable0) {
            ++v;
            if(v > 1) {
                stringBuilder0.append(charSequence0);
            }
            h.a(stringBuilder0, object0, b0);
        }
        stringBuilder0.append(charSequence2);
    }

    public static void J(Collection collection0, StringBuilder stringBuilder0, String s, String s1, String s2, b b0, int v) {
        if((v & 4) != 0) {
            s1 = "";
        }
        if((v & 8) != 0) {
            s2 = "";
        }
        if((v & 0x40) != 0) {
            b0 = null;
        }
        l.I(collection0, stringBuilder0, s, s1, s2, "...", b0);
    }

    public static String K(Iterable iterable0, String s, String s1, String s2, b b0, int v) {
        if((v & 1) != 0) {
            s = ", ";
        }
        if((v & 0x20) != 0) {
            b0 = null;
        }
        i.e(iterable0, "<this>");
        StringBuilder stringBuilder0 = new StringBuilder();
        l.I(iterable0, stringBuilder0, s, ((v & 2) == 0 ? s1 : ""), ((v & 4) == 0 ? s2 : ""), "...", b0);
        return stringBuilder0.toString();
    }

    public static Object L(Collection collection0) {
        if(collection0 instanceof List) {
            return l.M(((List)collection0));
        }
        Iterator iterator0 = collection0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object object0;
        for(object0 = iterator0.next(); iterator0.hasNext(); object0 = iterator0.next()) {
        }
        return object0;
    }

    public static Object M(List list0) {
        i.e(list0, "<this>");
        if(list0.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return list0.get(n.p(list0));
    }

    public static Object N(List list0) {
        i.e(list0, "<this>");
        return list0.isEmpty() ? null : list0.get(list0.size() - 1);
    }

    public static ArrayList O(Iterable iterable0, Iterable iterable1) {
        i.e(iterable0, "<this>");
        if(iterable0 instanceof Collection) {
            return l.Q(iterable1, ((Collection)iterable0));
        }
        ArrayList arrayList0 = new ArrayList();
        s.w(iterable0, arrayList0);
        s.w(iterable1, arrayList0);
        return arrayList0;
    }

    public static ArrayList P(Iterable iterable0, Object object0) {
        if(iterable0 instanceof Collection) {
            return l.R(((Collection)iterable0), object0);
        }
        ArrayList arrayList0 = new ArrayList();
        s.w(iterable0, arrayList0);
        arrayList0.add(object0);
        return arrayList0;
    }

    public static ArrayList Q(Iterable iterable0, Collection collection0) {
        i.e(collection0, "<this>");
        i.e(iterable0, "elements");
        if(iterable0 instanceof Collection) {
            ArrayList arrayList0 = new ArrayList(((Collection)iterable0).size() + collection0.size());
            arrayList0.addAll(collection0);
            arrayList0.addAll(((Collection)iterable0));
            return arrayList0;
        }
        ArrayList arrayList1 = new ArrayList(collection0);
        s.w(iterable0, arrayList1);
        return arrayList1;
    }

    public static ArrayList R(Collection collection0, Object object0) {
        ArrayList arrayList0 = new ArrayList(collection0.size() + 1);
        arrayList0.addAll(collection0);
        arrayList0.add(object0);
        return arrayList0;
    }

    public static Object S(Iterable iterable0) {
        i.e(iterable0, "<this>");
        if(iterable0 instanceof List) {
            return l.T(((List)iterable0));
        }
        Iterator iterator0 = iterable0.iterator();
        if(!iterator0.hasNext()) {
            throw new NoSuchElementException("Collection is empty.");
        }
        Object object0 = iterator0.next();
        if(iterator0.hasNext()) {
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        return object0;
    }

    public static Object T(List list0) {
        i.e(list0, "<this>");
        switch(list0.size()) {
            case 0: {
                throw new NoSuchElementException("List is empty.");
            }
            case 1: {
                return list0.get(0);
            }
            default: {
                throw new IllegalArgumentException("List has more than one element.");
            }
        }
    }

    public static Object U(Collection collection0) {
        i.e(collection0, "<this>");
        if(collection0 instanceof List) {
            return ((List)collection0).size() == 1 ? ((List)collection0).get(0) : null;
        }
        Iterator iterator0 = collection0.iterator();
        if(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            return iterator0.hasNext() ? null : object0;
        }
        return null;
    }

    public static Object V(List list0) {
        i.e(list0, "<this>");
        return list0.size() == 1 ? list0.get(0) : null;
    }

    public static List W(Iterable iterable0, Comparator comparator0) {
        List list0;
        i.e(iterable0, "<this>");
        if(iterable0 instanceof Collection) {
            if(((Collection)iterable0).size() <= 1) {
                return l.Z(iterable0);
            }
            Object[] arr_object = ((Collection)iterable0).toArray(new Object[0]);
            i.e(arr_object, "<this>");
            if(arr_object.length > 1) {
                Arrays.sort(arr_object, comparator0);
            }
            return n1.i.x(arr_object);
        }
        if(iterable0 instanceof Collection) {
            list0 = new ArrayList(((Collection)iterable0));
        }
        else {
            list0 = new ArrayList();
            l.Y(iterable0, ((AbstractCollection)list0));
        }
        r.v(list0, comparator0);
        return list0;
    }

    public static List X(int v, List list0) {
        i.e(list0, "<this>");
        if(v < 0) {
            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
        }
        if(v == 0) {
            return u.i;
        }
        if(v >= list0.size()) {
            return l.Z(list0);
        }
        if(v == 1) {
            return m.j(l.D(list0));
        }
        ArrayList arrayList0 = new ArrayList(v);
        int v1 = 0;
        for(Object object0: list0) {
            arrayList0.add(object0);
            ++v1;
            if(v1 == v) {
                break;
            }
        }
        return n.s(arrayList0);
    }

    public static final void Y(Iterable iterable0, AbstractCollection abstractCollection0) [...] // Inlined contents

    public static List Z(Iterable iterable0) {
        i.e(iterable0, "<this>");
        if(iterable0 instanceof Collection) {
            switch(((Collection)iterable0).size()) {
                case 0: {
                    return u.i;
                }
                case 1: {
                    if(iterable0 instanceof List) {
                        return m.j(((List)iterable0).get(0));
                    }
                    Object object0 = ((Collection)iterable0).iterator().next();
                    return m.j(object0);
                }
                default: {
                    return new ArrayList(((Collection)iterable0));
                }
            }
        }
        if(iterable0 instanceof Collection) {
            return n.s(new ArrayList(((Collection)iterable0)));
        }
        ArrayList arrayList0 = new ArrayList();
        l.Y(iterable0, arrayList0);
        return n.s(arrayList0);
    }

    public static Set a0(Iterable iterable0) {
        i.e(iterable0, "<this>");
        if(iterable0 instanceof Collection) {
            return new LinkedHashSet(((Collection)iterable0));
        }
        Set set0 = new LinkedHashSet();
        l.Y(iterable0, ((AbstractCollection)set0));
        return set0;
    }

    public static Set b0(Iterable iterable0) [...] // Inlined contents

    public static q c0(List list0) {
        i.e(list0, "<this>");
        return new q(new K0.b(list0, 3), 2);
    }

    public static ArrayList d0(Collection collection0, Collection collection1) {
        i.e(collection0, "<this>");
        i.e(collection1, "other");
        Iterator iterator0 = collection0.iterator();
        Iterator iterator1 = collection1.iterator();
        ArrayList arrayList0 = new ArrayList(Math.min(o.u(collection0), o.u(collection1)));
        while(iterator0.hasNext() && iterator1.hasNext()) {
            Object object0 = iterator0.next();
            Object object1 = iterator1.next();
            arrayList0.add(new f(object0, object1));
        }
        return arrayList0;
    }

    public static final int x(A a0, int v) {
        if(v >= 0 && v <= n.p(a0)) {
            return n.p(a0) - v;
        }
        StringBuilder stringBuilder0 = X.j("Element index ", v, " must be in range [");
        stringBuilder0.append(new c(0, n.p(a0), 1));  // 初始化器: LD1/a;-><init>(III)V
        stringBuilder0.append("].");
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public static final int y(A a0, int v) {
        if(v >= 0 && v <= a0.size()) {
            return a0.size() - v;
        }
        StringBuilder stringBuilder0 = X.j("Position index ", v, " must be in range [");
        stringBuilder0.append(new c(0, a0.size(), 1));  // 初始化器: LD1/a;-><init>(III)V
        stringBuilder0.append("].");
        throw new IndexOutOfBoundsException(stringBuilder0.toString());
    }

    public static p z(Iterable iterable0) {
        i.e(iterable0, "<this>");
        return new p(iterable0, 3);
    }
}

