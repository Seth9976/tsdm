package j$.util;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.ListIterator;

public final class List.-EL {
    public static void sort(List list0, Comparator comparator0) {
        if(list0 instanceof j..util.List) {
            ((j..util.List)list0).sort(comparator0);
            return;
        }
        Object[] arr_object = list0.toArray();
        Arrays.sort(arr_object, comparator0);
        ListIterator listIterator0 = list0.listIterator();
        for(int v = 0; v < arr_object.length; ++v) {
            Object object0 = arr_object[v];
            listIterator0.next();
            listIterator0.set(object0);
        }
    }
}

