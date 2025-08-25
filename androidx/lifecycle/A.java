package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;

public final class a {
    public final HashMap a;
    public final HashMap b;

    public a(HashMap hashMap0) {
        this.b = hashMap0;
        this.a = new HashMap();
        for(Object object0: hashMap0.entrySet()) {
            k k0 = (k)((Map.Entry)object0).getValue();
            List list0 = (List)this.a.get(k0);
            if(list0 == null) {
                list0 = new ArrayList();
                this.a.put(k0, list0);
            }
            list0.add(((b)((Map.Entry)object0).getKey()));
        }
    }

    public static void a(List list0, r r0, k k0, q q0) {
        if(list0 != null) {
            for(int v = list0.size() - 1; v >= 0; --v) {
                b b0 = (b)list0.get(v);
                b0.getClass();
                Method method0 = b0.b;
                try {
                    switch(b0.a) {
                        case 0: {
                            method0.invoke(q0);
                            break;
                        }
                        case 1: {
                            method0.invoke(q0, r0);
                            break;
                        }
                        case 2: {
                            method0.invoke(q0, r0, k0);
                        }
                    }
                }
                catch(InvocationTargetException invocationTargetException0) {
                    throw new RuntimeException("Failed to call observer method", invocationTargetException0.getCause());
                }
                catch(IllegalAccessException illegalAccessException0) {
                    throw new RuntimeException(illegalAccessException0);
                }
            }
        }
    }
}

