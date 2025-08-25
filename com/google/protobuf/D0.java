package com.google.protobuf;

import java.util.Iterator;
import java.util.Map.Entry;

public final class d0 {
    public static void a(Object object0, Object object1) {
        if(object1 != null) {
            throw new ClassCastException();
        }
        if(!((c0)object0).isEmpty()) {
            Iterator iterator0 = ((c0)object0).entrySet().iterator();
            if(iterator0.hasNext()) {
                Object object2 = iterator0.next();
                ((Map.Entry)object2).getKey();
                ((Map.Entry)object2).getValue();
                throw null;
            }
        }
    }

    public static c0 b(Object object0, Object object1) {
        c0 c00 = (c0)object0;
        if(!((c0)object1).isEmpty()) {
            if(!c00.i) {
                c00 = c00.b();
            }
            c00.a();
            if(!((c0)object1).isEmpty()) {
                c00.putAll(((c0)object1));
            }
        }
        return c00;
    }
}

