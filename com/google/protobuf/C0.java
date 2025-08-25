package com.google.protobuf;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;

public final class c0 extends LinkedHashMap {
    public boolean i;
    public static final c0 j;

    static {
        c0 c00 = new c0();
        c0.j = c00;
        c00.i = false;
    }

    public c0() {
        this.i = true;
    }

    public final void a() {
        if(!this.i) {
            throw new UnsupportedOperationException();
        }
    }

    public final c0 b() {
        if(this.isEmpty()) {
            return new c0();
        }
        c0 c00 = new c0(this);  // 初始化器: Ljava/util/LinkedHashMap;-><init>(Ljava/util/Map;)V
        c00.i = true;
        return c00;
    }

    @Override
    public final void clear() {
        this.a();
        super.clear();
    }

    // 去混淆评级： 低(20)
    @Override
    public final Set entrySet() {
        return this.isEmpty() ? Collections.EMPTY_SET : super.entrySet();
    }

    @Override
    public final boolean equals(Object object0) {
        if(object0 instanceof Map) {
            if(this != ((Map)object0)) {
                if(this.size() == ((Map)object0).size()) {
                    Iterator iterator0 = this.entrySet().iterator();
                    while(true) {
                        if(!iterator0.hasNext()) {
                            return true;
                        }
                        Object object1 = iterator0.next();
                        if(!((Map)object0).containsKey(((Map.Entry)object1).getKey())) {
                            break;
                        }
                        Object object2 = ((Map.Entry)object1).getValue();
                        Object object3 = ((Map)object0).get(((Map.Entry)object1).getKey());
                        if((!(object2 instanceof byte[]) || !(object3 instanceof byte[]) ? object2.equals(object3) : Arrays.equals(((byte[])object2), ((byte[])object3)))) {
                            continue;
                        }
                        return false;
                    }
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @Override
    public final int hashCode() {
        int v3;
        int v1;
        int v = 0;
        for(Object object0: this.entrySet()) {
            Object object1 = ((Map.Entry)object0).getKey();
            if(object1 instanceof byte[]) {
                byte[] arr_b = (byte[])object1;
                v1 = arr_b.length;
                for(int v2 = 0; v2 < arr_b.length; ++v2) {
                    v1 = v1 * 0x1F + arr_b[v2];
                }
                if(v1 == 0) {
                    v1 = 1;
                }
            }
            else {
                v1 = object1.hashCode();
            }
            Object object2 = ((Map.Entry)object0).getValue();
            if(object2 instanceof byte[]) {
                byte[] arr_b1 = (byte[])object2;
                v3 = arr_b1.length;
                for(int v4 = 0; v4 < arr_b1.length; ++v4) {
                    v3 = v3 * 0x1F + arr_b1[v4];
                }
                if(v3 == 0) {
                    v3 = 1;
                }
            }
            else {
                v3 = object2.hashCode();
            }
            v += v1 ^ v3;
        }
        return v;
    }

    @Override
    public final Object put(Object object0, Object object1) {
        this.a();
        object0.getClass();
        object1.getClass();
        return super.put(object0, object1);
    }

    @Override
    public final void putAll(Map map0) {
        this.a();
        for(Object object0: map0.keySet()) {
            object0.getClass();
            map0.get(object0).getClass();
        }
        super.putAll(map0);
    }

    @Override
    public final Object remove(Object object0) {
        this.a();
        return super.remove(object0);
    }
}

