package M1;

import e2.g;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import n1.B;
import n1.n;
import n1.s;
import t2.c;
import z1.i;

public final class p {
    public static final LinkedHashSet a;
    public static final LinkedHashSet b;
    public static final LinkedHashSet c;
    public static final LinkedHashSet d;
    public static final LinkedHashSet e;
    public static final LinkedHashSet f;

    static {
        p.a = B.m(g.g("Collection", new String[]{"toArray()[Ljava/lang/Object;", "toArray([Ljava/lang/Object;)[Ljava/lang/Object;"}), "java/lang/annotation/Annotation.annotationType()Ljava/lang/Class;");
        List list0 = n.q(new c[]{c.m, c.n});
        LinkedHashSet linkedHashSet0 = new LinkedHashSet();
        for(Object object0: list0) {
            String s = ((c)object0).e().f().b();
            i.d(s, "it.wrapperFqName.shortName().asString()");
            s.w(g.f(s, new String[]{((c)object0).j + "Value()" + ((c)object0).c()}), linkedHashSet0);
        }
        LinkedHashSet linkedHashSet1 = B.l(g.g("List", new String[]{"sort(Ljava/util/Comparator;)V"}), linkedHashSet0);
        LinkedHashSet linkedHashSet2 = B.l(g.f("String", new String[]{"codePointAt(I)I", "codePointBefore(I)I", "codePointCount(II)I", "compareToIgnoreCase(Ljava/lang/String;)I", "concat(Ljava/lang/String;)Ljava/lang/String;", "contains(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/CharSequence;)Z", "contentEquals(Ljava/lang/StringBuffer;)Z", "endsWith(Ljava/lang/String;)Z", "equalsIgnoreCase(Ljava/lang/String;)Z", "getBytes()[B", "getBytes(II[BI)V", "getBytes(Ljava/lang/String;)[B", "getBytes(Ljava/nio/charset/Charset;)[B", "getChars(II[CI)V", "indexOf(I)I", "indexOf(II)I", "indexOf(Ljava/lang/String;)I", "indexOf(Ljava/lang/String;I)I", "intern()Ljava/lang/String;", "isEmpty()Z", "lastIndexOf(I)I", "lastIndexOf(II)I", "lastIndexOf(Ljava/lang/String;)I", "lastIndexOf(Ljava/lang/String;I)I", "matches(Ljava/lang/String;)Z", "offsetByCodePoints(II)I", "regionMatches(ILjava/lang/String;II)Z", "regionMatches(ZILjava/lang/String;II)Z", "replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(CC)Ljava/lang/String;", "replaceFirst(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;", "split(Ljava/lang/String;I)[Ljava/lang/String;", "split(Ljava/lang/String;)[Ljava/lang/String;", "startsWith(Ljava/lang/String;I)Z", "startsWith(Ljava/lang/String;)Z", "substring(II)Ljava/lang/String;", "substring(I)Ljava/lang/String;", "toCharArray()[C", "toLowerCase()Ljava/lang/String;", "toLowerCase(Ljava/util/Locale;)Ljava/lang/String;", "toUpperCase()Ljava/lang/String;", "toUpperCase(Ljava/util/Locale;)Ljava/lang/String;", "trim()Ljava/lang/String;", "isBlank()Z", "lines()Ljava/util/stream/Stream;", "repeat(I)Ljava/lang/String;"}), linkedHashSet1);
        LinkedHashSet linkedHashSet3 = B.l(g.f("Double", new String[]{"isInfinite()Z", "isNaN()Z"}), linkedHashSet2);
        LinkedHashSet linkedHashSet4 = B.l(g.f("Float", new String[]{"isInfinite()Z", "isNaN()Z"}), linkedHashSet3);
        LinkedHashSet linkedHashSet5 = B.l(g.f("Enum", new String[]{"getDeclaringClass()Ljava/lang/Class;", "finalize()V"}), linkedHashSet4);
        p.b = B.l(g.f("CharSequence", new String[]{"isEmpty()Z"}), linkedHashSet5);
        LinkedHashSet linkedHashSet6 = g.f("CharSequence", new String[]{"codePoints()Ljava/util/stream/IntStream;", "chars()Ljava/util/stream/IntStream;"});
        LinkedHashSet linkedHashSet7 = B.l(g.g("Iterator", new String[]{"forEachRemaining(Ljava/util/function/Consumer;)V"}), linkedHashSet6);
        LinkedHashSet linkedHashSet8 = B.l(g.f("Iterable", new String[]{"forEach(Ljava/util/function/Consumer;)V", "spliterator()Ljava/util/Spliterator;"}), linkedHashSet7);
        LinkedHashSet linkedHashSet9 = B.l(g.f("Throwable", new String[]{"setStackTrace([Ljava/lang/StackTraceElement;)V", "fillInStackTrace()Ljava/lang/Throwable;", "getLocalizedMessage()Ljava/lang/String;", "printStackTrace()V", "printStackTrace(Ljava/io/PrintStream;)V", "printStackTrace(Ljava/io/PrintWriter;)V", "getStackTrace()[Ljava/lang/StackTraceElement;", "initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;", "getSuppressed()[Ljava/lang/Throwable;", "addSuppressed(Ljava/lang/Throwable;)V"}), linkedHashSet8);
        LinkedHashSet linkedHashSet10 = B.l(g.g("Collection", new String[]{"spliterator()Ljava/util/Spliterator;", "parallelStream()Ljava/util/stream/Stream;", "stream()Ljava/util/stream/Stream;", "removeIf(Ljava/util/function/Predicate;)Z"}), linkedHashSet9);
        LinkedHashSet linkedHashSet11 = B.l(g.g("List", new String[]{"replaceAll(Ljava/util/function/UnaryOperator;)V"}), linkedHashSet10);
        p.c = B.l(g.g("Map", new String[]{"getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "forEach(Ljava/util/function/BiConsumer;)V", "replaceAll(Ljava/util/function/BiFunction;)V", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;"}), linkedHashSet11);
        LinkedHashSet linkedHashSet12 = g.g("Collection", new String[]{"removeIf(Ljava/util/function/Predicate;)Z"});
        LinkedHashSet linkedHashSet13 = B.l(g.g("List", new String[]{"replaceAll(Ljava/util/function/UnaryOperator;)V", "sort(Ljava/util/Comparator;)V"}), linkedHashSet12);
        p.d = B.l(g.g("Map", new String[]{"computeIfAbsent(Ljava/lang/Object;Ljava/util/function/Function;)Ljava/lang/Object;", "computeIfPresent(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "compute(Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "merge(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/function/BiFunction;)Ljava/lang/Object;", "putIfAbsent(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "remove(Ljava/lang/Object;Ljava/lang/Object;)Z", "replaceAll(Ljava/util/function/BiFunction;)V", "replace(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "replace(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Z"}), linkedHashSet13);
        List list1 = n.q(new c[]{c.m, c.o, c.t, c.r, c.o, c.q, c.s, c.p});
        LinkedHashSet linkedHashSet14 = new LinkedHashSet();
        for(Object object1: list1) {
            String s1 = ((c)object1).e().f().b();
            i.d(s1, "it.wrapperFqName.shortName().asString()");
            String[] arr_s = g.b(new String[]{"Ljava/lang/String;"});
            s.w(g.f(s1, ((String[])Arrays.copyOf(arr_s, arr_s.length))), linkedHashSet14);
        }
        String[] arr_s1 = g.b(new String[]{"D"});
        LinkedHashSet linkedHashSet15 = B.l(g.f("Float", ((String[])Arrays.copyOf(arr_s1, arr_s1.length))), linkedHashSet14);
        String[] arr_s2 = g.b(new String[]{"[C", "[CII", "[III", "[BIILjava/lang/String;", "[BIILjava/nio/charset/Charset;", "[BLjava/lang/String;", "[BLjava/nio/charset/Charset;", "[BII", "[B", "Ljava/lang/StringBuffer;", "Ljava/lang/StringBuilder;"});
        p.e = B.l(g.f("String", ((String[])Arrays.copyOf(arr_s2, arr_s2.length))), linkedHashSet15);
        String[] arr_s3 = g.b(new String[]{"Ljava/lang/String;Ljava/lang/Throwable;ZZ"});
        p.f = g.f("Throwable", ((String[])Arrays.copyOf(arr_s3, arr_s3.length)));
    }
}

