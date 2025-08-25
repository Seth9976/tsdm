package j$.util;

import java.util.Collection;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.function.UnaryOperator;

public final class List.-CC {
    public static void $default$replaceAll(List list0, UnaryOperator unaryOperator0) {
        Objects.requireNonNull(unaryOperator0);
        ListIterator listIterator0 = list0.listIterator();
        while(listIterator0.hasNext()) {
            listIterator0.set(unaryOperator0.apply(listIterator0.next()));
        }
    }

    public static Spliterator $default$spliterator(List list0) {
        return list0 instanceof RandomAccess ? new a(list0) : new r0(16, ((Collection)Objects.requireNonNull(list0)));
    }
}

