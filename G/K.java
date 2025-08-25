package G;

import j..util.DesugarCollections;
import java.util.Map;
import java.util.WeakHashMap;

public abstract class k {
    public static final Map a;

    static {
        k.a = DesugarCollections.synchronizedMap(new WeakHashMap());
    }
}

