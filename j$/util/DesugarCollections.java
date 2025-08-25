package j$.util;

import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;

public class DesugarCollections {
    public static Map synchronizedMap(Map map0) {
        return new j(map0);
    }

    public static Collection unmodifiableCollection(Collection collection0) {
        return new m(collection0);
    }

    public static List unmodifiableList(List list0) {
        return list0 instanceof RandomAccess ? new u(list0) : new o(list0);  // 初始化器: Lj$/util/o;-><init>(Ljava/util/List;)V
    }

    public static Map unmodifiableMap(Map map0) {
        return new t(map0);
    }

    public static Set unmodifiableSet(Set set0) {
        return new v(set0);  // 初始化器: Lj$/util/m;-><init>(Ljava/util/Collection;)V
    }

    public static SortedMap unmodifiableSortedMap(SortedMap sortedMap0) {
        return new w(sortedMap0);
    }
}

