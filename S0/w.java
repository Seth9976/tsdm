package S0;

import B2.m;
import D.l;
import I2.p;
import P.i;
import android.view.KeyEvent;
import c1.f;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;

public final class w implements y {
    public final f i;
    public final HashMap j;
    public final HashMap k;
    public final p l;

    public w(f f0) {
        this.j = new HashMap();
        HashMap hashMap0 = new HashMap();
        this.k = hashMap0;
        this.l = new p();
        this.i = f0;
        C c0 = new C();  // 初始化器: Ljava/lang/Object;-><init>()V
        c0.a = false;
        c0.getClass();
        hashMap0.put(0x100000104L, c0);
    }

    @Override  // S0.y
    public final void a(KeyEvent keyEvent0, m m0) {
        int v19;
        String s;
        Long long4;
        int v16;
        boolean z5;
        HashMap hashMap3;
        Boolean[] arr_boolean1;
        long v7;
        HashMap hashMap1;
        boolean[] arr_z1;
        long v10;
        int v9;
        long v8;
        HashMap hashMap2;
        int v6;
        HashMap hashMap0;
        Long long0;
        if(keyEvent0.getScanCode() != 0 || keyEvent0.getKeyCode() != 0) {
            long v = (long)keyEvent0.getScanCode();
            if(v == 0L) {
                long0 = (long)(((long)keyEvent0.getKeyCode()) & 0xFFFFFFFFL | 0x1100000000L);
            }
            else {
                long0 = (Long)D.a.get(v);
                if(long0 == null) {
                    long0 = (long)(((long)keyEvent0.getScanCode()) & 0xFFFFFFFFL | 0x1100000000L);
                }
            }
            Long long1 = (long)keyEvent0.getKeyCode();
            Long long2 = (Long)D.b.get(long1);
            if(long2 == null) {
                long2 = (long)(((long)keyEvent0.getKeyCode()) & 0xFFFFFFFFL | 0x1100000000L);
            }
            ArrayList arrayList0 = new ArrayList();
            l[] arr_l = D.c;
            for(int v1 = 0; true; ++v1) {
                hashMap0 = this.j;
                if(v1 >= arr_l.length) {
                    break;
                }
                l l0 = arr_l[v1];
                boolean z = (keyEvent0.getMetaState() & l0.a) != 0;
                long v2 = (long)long2;
                long v3 = (long)long0;
                B[] arr_b = (B[])l0.b;
                boolean[] arr_z = new boolean[2];
                Boolean[] arr_boolean = new Boolean[2];
                int v4 = 0;
                int v5 = 0;
                while(v5 < 2) {
                    B b0 = arr_b[v5];
                    boolean z1 = hashMap0.containsKey(b0.a);
                    arr_z[v5] = z1;
                    if(b0.b == v2) {
                        boolean z2 = keyEvent0.getRepeatCount() > 0;
                        switch(keyEvent0.getAction()) {
                            case 0: {
                                v6 = z2 ? 3 : 1;
                                break;
                            }
                            case 1: {
                                v6 = 2;
                                break;
                            }
                            default: {
                                throw new AssertionError("Unexpected event type");
                            }
                        }
                        switch(i.b(v6)) {
                            case 0: {
                                arr_z1 = arr_z;
                                arr_boolean1 = arr_boolean;
                                arr_boolean1[v5] = Boolean.FALSE;
                                hashMap2 = hashMap0;
                                if(z) {
                                    v8 = v3;
                                }
                                else {
                                    v8 = v3;
                                    arrayList0.add(new v(this, b0, v3, keyEvent0, 0));
                                }
                                v9 = 1;
                                break;
                            }
                            case 1: {
                                arr_z1 = arr_z;
                                hashMap1 = hashMap0;
                                v7 = v3;
                                arr_boolean1 = arr_boolean;
                                arr_boolean1[v5] = Boolean.valueOf(arr_z1[v5]);
                                v9 = v4;
                                hashMap2 = hashMap1;
                                v8 = v7;
                                break;
                            }
                            case 2: {
                                if(z) {
                                    arr_z1 = arr_z;
                                    hashMap2 = hashMap0;
                                    v10 = v3;
                                    arr_boolean1 = arr_boolean;
                                }
                                else {
                                    arr_z1 = arr_z;
                                    hashMap2 = hashMap0;
                                    arr_boolean1 = arr_boolean;
                                    v10 = v3;
                                    arrayList0.add(new v(this, b0, v10, keyEvent0, 1));
                                }
                                arr_boolean1[v5] = Boolean.valueOf(arr_z1[v5]);
                                v8 = v10;
                                v9 = 1;
                                break;
                            }
                            default: {
                                arr_z1 = arr_z;
                                hashMap1 = hashMap0;
                                v7 = v3;
                                arr_boolean1 = arr_boolean;
                                v9 = v4;
                                hashMap2 = hashMap1;
                                v8 = v7;
                                break;
                            }
                        }
                        hashMap3 = hashMap2;
                    }
                    else {
                        arr_z1 = arr_z;
                        v8 = v3;
                        arr_boolean1 = arr_boolean;
                        hashMap3 = hashMap0;
                        v9 = v4 != 0 || z1 ? 1 : 0;
                    }
                    v4 = v9;
                    ++v5;
                    hashMap0 = hashMap3;
                    arr_boolean = arr_boolean1;
                    v3 = v8;
                    arr_z = arr_z1;
                }
                boolean[] arr_z2 = arr_z;
                Boolean[] arr_boolean2 = arr_boolean;
                if(z) {
                    for(int v11 = 0; v11 < 2; ++v11) {
                        if(arr_boolean2[v11] == null) {
                            if(v4 == 0) {
                                arr_boolean2[v11] = Boolean.TRUE;
                                v4 = 1;
                            }
                            else {
                                arr_boolean2[v11] = Boolean.valueOf(arr_z2[v11]);
                            }
                        }
                    }
                    if(v4 == 0) {
                        arr_boolean2[0] = Boolean.TRUE;
                    }
                }
                else {
                    for(int v12 = 0; v12 < 2; ++v12) {
                        if(arr_boolean2[v12] == null) {
                            arr_boolean2[v12] = Boolean.FALSE;
                        }
                    }
                }
                for(int v13 = 0; v13 < 2; ++v13) {
                    if(arr_z2[v13] != arr_boolean2[v13].booleanValue()) {
                        B b1 = arr_b[v13];
                        boolean z3 = arr_boolean2[v13].booleanValue();
                        long v14 = keyEvent0.getEventTime();
                        this.c(z3, b1.b, b1.a, v14);
                    }
                }
            }
            HashMap hashMap4 = this.k;
            for(Object object0: hashMap4.values()) {
                C c0 = (C)object0;
                int v15 = keyEvent0.getMetaState();
                c0.getClass();
                if(0x100000104L != ((long)long2) && c0.a != ((v15 & 0x100000) != 0)) {
                    boolean z4 = hashMap0.containsKey(0x70039L);
                    if(!z4) {
                        c0.a = !c0.a;
                    }
                    this.c(!z4, 0x100000104L, 0x70039L, keyEvent0.getEventTime());
                    if(z4) {
                        c0.a = !c0.a;
                    }
                    this.c(z4, 0x100000104L, 0x70039L, keyEvent0.getEventTime());
                }
            }
            switch(keyEvent0.getAction()) {
                case 0: {
                    z5 = true;
                    break;
                }
                case 1: {
                    z5 = false;
                    break;
                }
                default: {
                    this.c(true, 0L, 0L, 0L);
                    m0.c(true);
                    return;
                }
            }
            Object object1 = hashMap0.get(long0);
            Long long3 = null;
            if(z5) {
                if(((Long)object1) == null) {
                    v16 = 1;
                    long4 = long0;
                }
                else if(keyEvent0.getRepeatCount() > 0) {
                    v16 = 3;
                    long4 = long0;
                }
                else {
                    long4 = long0;
                    this.c(false, ((Long)object1), long4, keyEvent0.getEventTime());
                    v16 = 1;
                }
                int v17 = keyEvent0.getUnicodeChar();
                int v18 = this.l.a(v17).charValue();
                s = v18 == 0 ? null : "" + ((char)v18);
                v19 = v16;
                goto label_168;
            }
            long4 = long0;
            if(((Long)object1) != null) {
                s = null;
                v19 = 2;
            label_168:
                if(v19 != 3) {
                    if(z5) {
                        long3 = long2;
                    }
                    this.d(long4, long3);
                }
                if(v19 == 1) {
                    C c1 = (C)hashMap4.get(long2);
                    if(c1 != null) {
                        c1.a = !c1.a;
                    }
                }
                t t0 = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
                switch(keyEvent0.getSource()) {
                    case 0x201: {
                        t0.f = 2;
                        break;
                    }
                    case 0x401: {
                        t0.f = 3;
                        break;
                    }
                    case 0x1000010: {
                        t0.f = 4;
                        break;
                    }
                    case 0x2000001: {
                        t0.f = 5;
                        break;
                    }
                    default: {
                        t0.f = 1;
                    }
                }
                t0.a = keyEvent0.getEventTime();
                t0.b = v19;
                t0.d = (long)long2;
                t0.c = (long)long4;
                t0.g = s;
                t0.e = false;
                this.b(t0, m0);
                for(Object object2: arrayList0) {
                    ((Runnable)object2).run();
                }
                return;
            }
        }
        this.c(true, 0L, 0L, 0L);
        m0.c(true);
    }

    public final void b(t t0, m m0) {
        long v2;
        long v1;
        byte[] arr_b = null;
        u u0 = m0 == null ? null : new u(m0);
        String s = t0.g;
        if(s != null) {
            try {
                arr_b = s.getBytes("UTF-8");
            }
            catch(UnsupportedEncodingException unused_ex) {
                throw new AssertionError("UTF-8 not supported");
            }
        }
        int v = arr_b == null ? 0 : arr_b.length;
        ByteBuffer byteBuffer0 = ByteBuffer.allocateDirect(v + 56);
        byteBuffer0.order(ByteOrder.LITTLE_ENDIAN);
        byteBuffer0.putLong(((long)v));
        byteBuffer0.putLong(t0.a);
        switch(t0.b) {
            case 1: {
                v1 = 0L;
                break;
            }
            case 2: {
                v1 = 1L;
                break;
            }
            case 3: {
                v1 = 2L;
                break;
            }
            default: {
                throw null;
            }
        }
        byteBuffer0.putLong(v1);
        byteBuffer0.putLong(t0.c);
        byteBuffer0.putLong(t0.d);
        byteBuffer0.putLong((t0.e ? 1L : 0L));
        switch(t0.f) {
            case 1: {
                v2 = 0L;
                break;
            }
            case 2: {
                v2 = 1L;
                break;
            }
            case 3: {
                v2 = 2L;
                break;
            }
            case 4: {
                v2 = 3L;
                break;
            }
            case 5: {
                v2 = 4L;
                break;
            }
            default: {
                throw null;
            }
        }
        byteBuffer0.putLong(v2);
        if(arr_b != null) {
            byteBuffer0.put(arr_b);
        }
        this.i.w("flutter/keydata", byteBuffer0, u0);
    }

    public final void c(boolean z, Long long0, Long long1, long v) {
        t t0 = new t();  // 初始化器: Ljava/lang/Object;-><init>()V
        t0.a = v;
        t0.b = z ? 1 : 2;
        t0.d = (long)long0;
        t0.c = (long)long1;
        t0.g = null;
        t0.e = true;
        t0.f = 1;
        if(((long)long1) != 0L && ((long)long0) != 0L) {
            if(!z) {
                long0 = null;
            }
            this.d(long1, long0);
        }
        this.b(t0, null);
    }

    public final void d(Long long0, Long long1) {
        HashMap hashMap0 = this.j;
        if(long1 != null) {
            if(((Long)hashMap0.put(long0, long1)) != null) {
                throw new AssertionError("The key was not empty");
            }
            return;
        }
        if(((Long)hashMap0.remove(long0)) == null) {
            throw new AssertionError("The key was empty");
        }
    }
}

