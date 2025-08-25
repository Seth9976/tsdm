package d2;

import L0.a;
import java.util.LinkedHashMap;

public abstract class m {
    public static final f a;
    public static final f b;
    public static final f c;
    public static final LinkedHashMap d;

    static {
        m.a = new f(i.j, false);
        m.b = new f(i.k, false);
        m.c = new f(i.k, true);
        q q0 = new q(0);
        new a(q0, "java/util/Iterator").p("forEachRemaining", new k("java/util/function/Consumer", 0));
        new a(q0, "java/lang/Iterable").p("spliterator", new o(1, 4));
        a a0 = new a(q0, "java/util/Collection");
        a0.p("removeIf", new k("java/util/function/Predicate", 6));
        a0.p("stream", new k("java/util/stream/Stream", 7));
        a0.p("parallelStream", new k("java/util/stream/Stream", 8));
        new a(q0, "java/util/List").p("replaceAll", new k("java/util/function/UnaryOperator", 9));
        a a1 = new a(q0, "java/util/Map");
        a1.p("forEach", new k("java/util/function/BiConsumer", 10));
        a1.p("putIfAbsent", new k("java/lang/Object", 11));
        a1.p("replace", new k("java/lang/Object", 12));
        a1.p("replace", new k("java/lang/Object", 13));
        a1.p("replaceAll", new k("java/util/function/BiFunction", 14));
        a1.p("compute", new l("java/lang/Object", 0, "java/util/function/BiFunction"));
        a1.p("computeIfAbsent", new l("java/lang/Object", 1, "java/util/function/Function"));
        a1.p("computeIfPresent", new l("java/lang/Object", 2, "java/util/function/BiFunction"));
        a1.p("merge", new l("java/lang/Object", 3, "java/util/function/BiFunction"));
        a a2 = new a(q0, "java/util/Optional");
        a2.p("empty", new k("java/util/Optional", 15));
        a2.p("of", new l("java/lang/Object", 4, "java/util/Optional"));
        a2.p("ofNullable", new l("java/lang/Object", 5, "java/util/Optional"));
        a2.p("get", new k("java/lang/Object", 16));
        a2.p("ifPresent", new k("java/util/function/Consumer", 17));
        new a(q0, "java/lang/ref/Reference").p("get", new k("java/lang/Object", 18));
        new a(q0, "java/util/function/Predicate").p("test", new k("java/lang/Object", 19));
        new a(q0, "java/util/function/BiPredicate").p("test", new k("java/lang/Object", 20));
        new a(q0, "java/util/function/Consumer").p("accept", new k("java/lang/Object", 1));
        new a(q0, "java/util/function/BiConsumer").p("accept", new k("java/lang/Object", 2));
        new a(q0, "java/util/function/Function").p("apply", new k("java/lang/Object", 3));
        new a(q0, "java/util/function/BiFunction").p("apply", new k("java/lang/Object", 4));
        new a(q0, "java/util/function/Supplier").p("get", new k("java/lang/Object", 5));
        m.d = q0.a;
    }
}

