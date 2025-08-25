package j$.util;

import j..util.stream.Stream;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.SortedSet;
import java.util.function.Consumer;

public final class Collection.-EL {
    public static void a(Collection collection0, Consumer consumer0) {
        if(collection0 instanceof b) {
            ((b)collection0).forEach(consumer0);
            return;
        }
        Objects.requireNonNull(consumer0);
        for(Object object0: collection0) {
            consumer0.accept(object0);
        }
    }

    // 去混淆评级： 低(20)
    public static Stream b(Collection collection0) {
        return collection0 instanceof b ? ((b)collection0).parallelStream() : Collection.-CC.$default$parallelStream(collection0);
    }

    public static Spliterator c(Collection collection0) {
        if(collection0 instanceof b) {
            return ((b)collection0).spliterator();
        }
        if(collection0 instanceof LinkedHashSet) {
            return new r0(17, ((Collection)Objects.requireNonNull(((LinkedHashSet)collection0))));
        }
        if(collection0 instanceof SortedSet) {
            return new S(((SortedSet)collection0), ((SortedSet)collection0));
        }
        if(collection0 instanceof Set) {
            return new r0(1, ((Collection)Objects.requireNonNull(((Set)collection0))));
        }
        return collection0 instanceof List ? List.-CC.$default$spliterator(((List)collection0)) : new r0(0, ((Collection)Objects.requireNonNull(collection0)));
    }

    // 去混淆评级： 低(20)
    public static Stream stream(Collection collection0) {
        return collection0 instanceof b ? ((b)collection0).stream() : Collection.-CC.$default$stream(collection0);
    }
}

