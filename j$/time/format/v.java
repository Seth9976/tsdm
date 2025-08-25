package j$.time.format;

import java.util.AbstractMap.SimpleImmutableEntry;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

final class v {
    private final Map a;
    private final HashMap b;

    v(Map map0) {
        this.a = map0;
        HashMap hashMap0 = new HashMap();
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: map0.entrySet()) {
            HashMap hashMap1 = new HashMap();
            for(Object object1: ((Map)((Map.Entry)object0).getValue()).entrySet()) {
                hashMap1.put(((String)((Map.Entry)object1).getValue()), new AbstractMap.SimpleImmutableEntry(((String)((Map.Entry)object1).getValue()), ((Long)((Map.Entry)object1).getKey())));
            }
            ArrayList arrayList1 = new ArrayList(hashMap1.values());
            Collections.sort(arrayList1, b.b);
            hashMap0.put(((A)((Map.Entry)object0).getKey()), arrayList1);
            arrayList0.addAll(arrayList1);
            hashMap0.put(null, arrayList0);
        }
        Collections.sort(arrayList0, b.b);
        this.b = hashMap0;
    }

    final String a(long v, A a0) {
        Map map0 = (Map)this.a.get(a0);
        return map0 == null ? null : ((String)map0.get(v));
    }

    final Iterator b(A a0) {
        List list0 = (List)this.b.get(a0);
        return list0 == null ? null : list0.iterator();
    }
}

