package n2;

import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import n1.B;
import n1.w;
import n1.y;
import z1.i;

public enum h {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);

    public final boolean i;
    public static final Set j;
    public static final Set k;

    static {
        Set set7;
        Set set2;
        int v2;
        h[] arr_h = (h[])h.z.clone();
        ArrayList arrayList0 = new ArrayList();
        for(int v = 0; v < arr_h.length; ++v) {
            h h0 = arr_h[v];
            if(h0.i) {
                arrayList0.add(h0);
            }
        }
        Set set0 = w.i;
        if(arrayList0 instanceof Collection) {
            switch(arrayList0.size()) {
                case 0: {
                    set2 = set0;
                    break;
                }
                case 1: {
                    Set set3 = Collections.singleton((arrayList0 instanceof List ? arrayList0.get(0) : arrayList0.iterator().next()));
                    i.d(set3, "singleton(...)");
                    set2 = set3;
                    break;
                }
                default: {
                    int v1 = arrayList0.size();
                    if(v1 < 0) {
                        v2 = v1;
                    }
                    else if(v1 < 3) {
                        v2 = v1 + 1;
                    }
                    else {
                        v2 = v1 >= 0x40000000 ? 0x7FFFFFFF : ((int)(((float)v1) / 0.75f + 1.0f));
                    }
                    Set set1 = new LinkedHashSet(v2);
                    i.e(arrayList0, "<this>");
                    for(Object object0: arrayList0) {
                        ((AbstractCollection)set1).add(object0);
                    }
                    set2 = set1;
                }
            }
        }
        else {
            Set set4 = new LinkedHashSet();
            i.e(arrayList0, "<this>");
            for(Object object1: arrayList0) {
                ((AbstractCollection)set4).add(object1);
            }
            switch(set4.size()) {
                case 0: {
                    set2 = set0;
                    break;
                }
                case 1: {
                    Object object2 = set4.iterator().next();
                    Set set5 = Collections.singleton(object2);
                    i.d(set5, "singleton(...)");
                    set2 = set5;
                    break;
                }
                default: {
                    set2 = set4;
                }
            }
        }
        h.j = set2;
        Object[] arr_object = (h[])h.z.clone();
        i.e(arr_object, "<this>");
        switch(arr_object.length) {
            case 0: {
                set7 = w.i;
                break;
            }
            case 1: {
                set7 = B.p(arr_object[0]);
                break;
            }
            default: {
                Set set6 = new LinkedHashSet(y.n(arr_object.length));
                for(int v3 = 0; v3 < arr_object.length; ++v3) {
                    set6.add(arr_object[v3]);
                }
                set7 = set6;
            }
        }
        h.k = set7;
    }

    public h(boolean z) {
        this.i = z;
    }
}

