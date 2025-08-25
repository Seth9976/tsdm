package n1;

import M2.e;
import M2.k;
import M2.p;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import s3.h;
import y1.b;

public abstract class i extends j {
    public static void A(int v, int v1, int v2, byte[] arr_b, byte[] arr_b1) {
        z1.i.e(arr_b, "<this>");
        z1.i.e(arr_b1, "destination");
        System.arraycopy(arr_b, v1, arr_b1, v, v2 - v1);
    }

    public static void B(int v, int v1, int v2, int[] arr_v, int[] arr_v1) {
        z1.i.e(arr_v, "<this>");
        z1.i.e(arr_v1, "destination");
        System.arraycopy(arr_v, v1, arr_v1, v, v2 - v1);
    }

    public static void C(Object[] arr_object, Object[] arr_object1, int v, int v1, int v2) {
        z1.i.e(arr_object, "<this>");
        z1.i.e(arr_object1, "destination");
        System.arraycopy(arr_object, v1, arr_object1, v, v2 - v1);
    }

    public static void D(Object[] arr_object, Object[] arr_object1, int v, int v1, int v2) {
        if((v2 & 4) != 0) {
            v = 0;
        }
        i.C(arr_object, arr_object1, 0, v, v1);
    }

    public static Object[] E(Object[] arr_object, int v, int v1) {
        z1.i.e(arr_object, "<this>");
        j.d(v1, arr_object.length);
        Object[] arr_object1 = Arrays.copyOfRange(arr_object, v, v1);
        z1.i.d(arr_object1, "copyOfRange(...)");
        return arr_object1;
    }

    public static Object F(Object[] arr_object) {
        if(arr_object.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_object[0];
    }

    public static Object G(Object[] arr_object) {
        return arr_object.length == 0 ? null : arr_object[0];
    }

    public static Integer H(int[] arr_v, int v) {
        z1.i.e(arr_v, "<this>");
        return v < 0 || v >= arr_v.length ? null : ((int)arr_v[v]);
    }

    public static int I(Object object0, Object[] arr_object) {
        z1.i.e(arr_object, "<this>");
        int v = 0;
        if(object0 == null) {
            while(v < arr_object.length) {
                if(arr_object[v] == null) {
                    return v;
                }
                ++v;
            }
            return -1;
        }
        while(v < arr_object.length) {
            if(object0.equals(arr_object[v])) {
                return v;
            }
            ++v;
        }
        return -1;
    }

    public static final void J(Object[] arr_object, StringBuilder stringBuilder0, CharSequence charSequence0, CharSequence charSequence1, CharSequence charSequence2, CharSequence charSequence3, b b0) {
        z1.i.e(arr_object, "<this>");
        stringBuilder0.append(charSequence1);
        int v1 = 0;
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            ++v1;
            if(v1 > 1) {
                stringBuilder0.append(charSequence0);
            }
            h.a(stringBuilder0, object0, b0);
        }
        stringBuilder0.append(charSequence2);
    }

    public static String K(Object[] arr_object, String s, String s1, b b0, int v) {
        if((v & 0x20) != 0) {
            b0 = null;
        }
        z1.i.e(arr_object, "<this>");
        StringBuilder stringBuilder0 = new StringBuilder();
        i.J(arr_object, stringBuilder0, ((v & 1) == 0 ? "" : ", "), ((v & 2) == 0 ? s : ""), ((v & 4) == 0 ? s1 : ""), "...", b0);
        return stringBuilder0.toString();
    }

    public static Object L(Object[] arr_object) {
        if(arr_object.length == 0) {
            throw new NoSuchElementException("Array is empty.");
        }
        return arr_object[arr_object.length - 1];
    }

    public static Object M(Object[] arr_object) {
        switch(arr_object.length) {
            case 0: {
                throw new NoSuchElementException("Array is empty.");
            }
            case 1: {
                return arr_object[0];
            }
            default: {
                throw new IllegalArgumentException("Array has more than one element.");
            }
        }
    }

    public static List N(Object[] arr_object) {
        switch(arr_object.length) {
            case 0: {
                return u.i;
            }
            case 1: {
                return m.j(arr_object[0]);
            }
            default: {
                return new ArrayList(new g(arr_object, false));
            }
        }
    }

    public static Set O(Object[] arr_object) [...] // Inlined contents

    public static List x(Object[] arr_object) [...] // Inlined contents

    public static k y(Object[] arr_object) {
        return arr_object.length == 0 ? e.a : new p(arr_object, 2);
    }

    public static boolean z(Object object0, Object[] arr_object) {
        z1.i.e(arr_object, "<this>");
        return i.I(object0, arr_object) >= 0;
    }
}

