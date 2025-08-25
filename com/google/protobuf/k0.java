package com.google.protobuf;

import C2.X;
import android.support.v4.media.session.a;
import d2.b;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

public final class k0 implements t0 {
    public final int[] a;
    public final Object[] b;
    public final int c;
    public final int d;
    public final h0 e;
    public final boolean f;
    public final boolean g;
    public final int[] h;
    public final int i;
    public final int j;
    public final m0 k;
    public final Y l;
    public final x0 m;
    public final d0 n;
    public static final int[] o;
    public static final Unsafe p;

    static {
        k0.o = new int[0];
        k0.p = E0.h();
    }

    public k0(int[] arr_v, Object[] arr_object, int v, int v1, h0 h00, boolean z, int[] arr_v1, int v2, int v3, m0 m00, Y y0, x0 x00, w w0, d0 d00) {
        this.a = arr_v;
        this.b = arr_object;
        this.c = v;
        this.d = v1;
        this.f = h00 instanceof G;
        this.g = z;
        this.h = arr_v1;
        this.i = v2;
        this.j = v3;
        this.k = m00;
        this.l = y0;
        this.m = x00;
        this.e = h00;
        this.n = d00;
    }

    public final Object A(int v, int v1, Object object0) {
        t0 t00 = this.o(v1);
        if(!this.t(v, v1, object0)) {
            return t00.newInstance();
        }
        int v2 = this.W(v1);
        Object object1 = k0.p.getObject(object0, ((long)(v2 & 0xFFFFF)));
        if(k0.s(object1)) {
            return object1;
        }
        Object object2 = t00.newInstance();
        if(object1 != null) {
            t00.b(object2, object1);
        }
        return object2;
    }

    public static k0 B(s0 s00, m0 m00, Y y0, x0 x00, w w0, d0 d00) {
        if(s00 instanceof s0) {
            return k0.C(s00, m00, y0, x00, w0, d00);
        }
        s00.getClass();
        throw new ClassCastException();
    }

    public static k0 C(s0 s00, m0 m00, Y y0, x0 x00, w w0, d0 d00) {
        int v95;
        int v94;
        Field field3;
        int v92;
        int v84;
        int v83;
        int v82;
        int v81;
        Field field1;
        int[] arr_v2;
        Field field0;
        int v78;
        int v72;
        int v66;
        Object[] arr_object1;
        int v65;
        int v49;
        int v14;
        int v13;
        int v12;
        int v11;
        int v10;
        int v9;
        int v8;
        int[] arr_v;
        int v2;
        boolean z = (s00.d & 1) != 1;
        String s = s00.b;
        int v = s.length();
        if(s.charAt(0) >= 0xD800) {
            for(int v1 = 1; true; v1 = v2) {
                v2 = v1 + 1;
                if(s.charAt(v1) < 0xD800) {
                    break;
                }
            }
        }
        else {
            v2 = 1;
        }
        int v3 = v2 + 1;
        int v4 = s.charAt(v2);
        if(v4 >= 0xD800) {
            int v5 = v4 & 0x1FFF;
            int v6 = 13;
            int v7;
            while((v7 = s.charAt(v3)) >= 0xD800) {
                v5 |= (v7 & 0x1FFF) << v6;
                v6 += 13;
                ++v3;
            }
            v4 = v5 | v7 << v6;
            ++v3;
        }
        if(v4 == 0) {
            arr_v = k0.o;
            v8 = 0;
            v9 = 0;
            v10 = 0;
            v11 = 0;
            v12 = 0;
            v13 = 0;
            v14 = 0;
        }
        else {
            int v15 = v3 + 1;
            int v16 = s.charAt(v3);
            if(v16 >= 0xD800) {
                int v17 = v16 & 0x1FFF;
                int v18 = 13;
                int v19;
                while((v19 = s.charAt(v15)) >= 0xD800) {
                    v17 |= (v19 & 0x1FFF) << v18;
                    v18 += 13;
                    ++v15;
                }
                v16 = v17 | v19 << v18;
                ++v15;
            }
            int v20 = v15 + 1;
            int v21 = s.charAt(v15);
            if(v21 >= 0xD800) {
                int v22 = v21 & 0x1FFF;
                int v23 = 13;
                int v24;
                while((v24 = s.charAt(v20)) >= 0xD800) {
                    v22 |= (v24 & 0x1FFF) << v23;
                    v23 += 13;
                    ++v20;
                }
                v21 = v22 | v24 << v23;
                ++v20;
            }
            int v25 = v20 + 1;
            int v26 = s.charAt(v20);
            if(v26 >= 0xD800) {
                int v27 = v26 & 0x1FFF;
                int v28 = 13;
                int v29;
                while((v29 = s.charAt(v25)) >= 0xD800) {
                    v27 |= (v29 & 0x1FFF) << v28;
                    v28 += 13;
                    ++v25;
                }
                v26 = v27 | v29 << v28;
                ++v25;
            }
            int v30 = v25 + 1;
            int v31 = s.charAt(v25);
            if(v31 >= 0xD800) {
                int v32 = v31 & 0x1FFF;
                int v33 = 13;
                int v34;
                while((v34 = s.charAt(v30)) >= 0xD800) {
                    v32 |= (v34 & 0x1FFF) << v33;
                    v33 += 13;
                    ++v30;
                }
                v31 = v32 | v34 << v33;
                ++v30;
            }
            int v35 = v30 + 1;
            int v36 = s.charAt(v30);
            if(v36 >= 0xD800) {
                int v37 = v36 & 0x1FFF;
                int v38 = 13;
                int v39;
                while((v39 = s.charAt(v35)) >= 0xD800) {
                    v37 |= (v39 & 0x1FFF) << v38;
                    v38 += 13;
                    ++v35;
                }
                v36 = v37 | v39 << v38;
                ++v35;
            }
            int v40 = v35 + 1;
            v13 = s.charAt(v35);
            if(v13 >= 0xD800) {
                int v41 = v13 & 0x1FFF;
                int v42 = 13;
                int v43;
                while((v43 = s.charAt(v40)) >= 0xD800) {
                    v41 |= (v43 & 0x1FFF) << v42;
                    v42 += 13;
                    ++v40;
                }
                v13 = v41 | v43 << v42;
                ++v40;
            }
            int v44 = s.charAt(v40);
            if(v44 >= 0xD800) {
                int v45 = v44 & 0x1FFF;
                int v46 = v40 + 1;
                int v47 = 13;
                int v48;
                while((v48 = s.charAt(v46)) >= 0xD800) {
                    v45 |= (v48 & 0x1FFF) << v47;
                    v47 += 13;
                    ++v46;
                }
                v44 = v45 | v48 << v47;
                v49 = v46 + 1;
            }
            else {
                v49 = v40 + 1;
            }
            int v50 = v49 + 1;
            int v51 = s.charAt(v49);
            if(v51 >= 0xD800) {
                int v52 = v51 & 0x1FFF;
                int v53 = v50;
                int v54 = 13;
                int v55;
                while((v55 = s.charAt(v53)) >= 0xD800) {
                    v52 |= (v55 & 0x1FFF) << v54;
                    v54 += 13;
                    ++v53;
                }
                v51 = v52 | v55 << v54;
                v50 = v53 + 1;
            }
            v14 = v16 * 2 + v21;
            v10 = v26;
            v11 = v31;
            arr_v = new int[v51 + v13 + v44];
            v9 = v36;
            v12 = v51;
            v8 = v16;
            v3 = v50;
        }
        Unsafe unsafe0 = k0.p;
        Class class0 = s00.a.getClass();
        int[] arr_v1 = new int[v9 * 3];
        Object[] arr_object = new Object[v9 * 2];
        int v56 = v13 + v12;
        int v57 = v12;
        int v58 = v56;
        int v59 = 0;
        int v60 = 0;
        while(v3 < v) {
            int v61 = s.charAt(v3);
            if(v61 >= 0xD800) {
                int v62 = v61 & 0x1FFF;
                int v63 = v3 + 1;
                int v64 = 13;
                while(true) {
                    v65 = s.charAt(v63);
                    arr_object1 = arr_object;
                    if(v65 < 0xD800) {
                        break;
                    }
                    v62 |= (v65 & 0x1FFF) << v64;
                    v64 += 13;
                    ++v63;
                    arr_object = arr_object1;
                }
                v61 = v62 | v65 << v64;
                v66 = v63 + 1;
            }
            else {
                arr_object1 = arr_object;
                v66 = v3 + 1;
            }
            int v67 = s.charAt(v66);
            if(v67 >= 0xD800) {
                int v68 = v67 & 0x1FFF;
                int v69 = v66 + 1;
                int v70 = 13;
                int v71;
                while((v71 = s.charAt(v69)) >= 0xD800) {
                    v68 |= (v71 & 0x1FFF) << v70;
                    v70 += 13;
                    ++v69;
                }
                v67 = v68 | v71 << v70;
                v72 = v69 + 1;
            }
            else {
                v72 = v66 + 1;
            }
            if((v67 & 0x400) != 0) {
                arr_v[v59] = v60;
                ++v59;
            }
            Object[] arr_object2 = s00.c;
            if((v67 & 0xFF) >= 51) {
                int v73 = s.charAt(v72);
                if(v73 >= 0xD800) {
                    int v74 = v73 & 0x1FFF;
                    int v75 = v72 + 1;
                    int v76 = 13;
                    int v77;
                    while((v77 = s.charAt(v75)) >= 0xD800) {
                        v74 |= (v77 & 0x1FFF) << v76;
                        v76 += 13;
                        ++v75;
                    }
                    v73 = v74 | v77 << v76;
                    v78 = v75 + 1;
                }
                else {
                    v78 = v72 + 1;
                }
                switch((v67 & 0xFF) - 51) {
                    case 12: {
                        if(!z) {
                            arr_object1[v60 / 3 * 2 + 1] = arr_object2[v14];
                            ++v14;
                        }
                        break;
                    }
                    case 9: 
                    case 17: {
                        arr_object1[v60 / 3 * 2 + 1] = arr_object2[v14];
                        ++v14;
                    }
                }
                Object object0 = arr_object2[v73 * 2];
                if(object0 instanceof Field) {
                    field0 = (Field)object0;
                }
                else {
                    field0 = k0.P(class0, ((String)object0));
                    arr_object2[v73 * 2] = field0;
                }
                arr_v2 = arr_v1;
                int v79 = (int)unsafe0.objectFieldOffset(field0);
                int v80 = v73 * 2 + 1;
                Object object1 = arr_object2[v80];
                if(object1 instanceof Field) {
                    field1 = (Field)object1;
                }
                else {
                    field1 = k0.P(class0, ((String)object1));
                    arr_object2[v80] = field1;
                }
                v81 = (int)unsafe0.objectFieldOffset(field1);
                v82 = v79;
                v83 = v78;
                v84 = 0;
            }
            else {
                arr_v2 = arr_v1;
                Field field2 = k0.P(class0, ((String)arr_object2[v14]));
                int v85 = v14 + 1;
                switch(v67 & 0xFF) {
                    case 9: 
                    case 17: {
                        arr_object1[v60 / 3 * 2 + 1] = field2.getType();
                        v14 = v85;
                        break;
                    }
                    case 12: 
                    case 30: 
                    case 44: {
                        if(!z) {
                            v14 += 2;
                            arr_object1[v60 / 3 * 2 + 1] = arr_object2[v85];
                            break;
                        }
                        v14 = v85;
                        break;
                    }
                    case 27: 
                    case 49: {
                        v14 += 2;
                        arr_object1[v60 / 3 * 2 + 1] = arr_object2[v85];
                        break;
                    }
                    case 50: {
                        arr_v[v57] = v60;
                        int v86 = v60 / 3 * 2;
                        arr_object1[v86] = arr_object2[v85];
                        if((v67 & 0x800) == 0) {
                            v14 += 2;
                        }
                        else {
                            arr_object1[v86 + 1] = arr_object2[v14 + 2];
                            v14 += 3;
                        }
                        ++v57;
                        break;
                    }
                    default: {
                        v14 = v85;
                        break;
                    }
                }
                int v87 = (int)unsafe0.objectFieldOffset(field2);
                if((v67 & 0x1000) != 0x1000 || (v67 & 0xFF) > 17) {
                    v95 = 0xFFFFF;
                    v83 = v72;
                    v94 = 0;
                }
                else {
                    int v88 = v72 + 1;
                    int v89 = s.charAt(v72);
                    if(v89 >= 0xD800) {
                        int v90 = v89 & 0x1FFF;
                        int v91 = 13;
                        while(true) {
                            v83 = v88 + 1;
                            v92 = s.charAt(v88);
                            if(v92 < 0xD800) {
                                break;
                            }
                            v90 |= (v92 & 0x1FFF) << v91;
                            v91 += 13;
                            v88 = v83;
                        }
                        v89 = v90 | v92 << v91;
                    }
                    else {
                        v83 = v88;
                    }
                    int v93 = v89 / 0x20 + v8 * 2;
                    Object object2 = arr_object2[v93];
                    if(object2 instanceof Field) {
                        field3 = (Field)object2;
                    }
                    else {
                        field3 = k0.P(class0, ((String)object2));
                        arr_object2[v93] = field3;
                    }
                    v94 = v89 % 0x20;
                    v95 = (int)unsafe0.objectFieldOffset(field3);
                }
                if((v67 & 0xFF) >= 18 && (v67 & 0xFF) <= 49) {
                    arr_v[v58] = v87;
                    ++v58;
                }
                v81 = v95;
                v84 = v94;
                v82 = v87;
            }
            arr_v2[v60] = v61;
            int v96 = v60 + 2;
            arr_v2[v60 + 1] = ((v67 & 0x200) == 0 ? 0 : 0x20000000) | ((v67 & 0x100) == 0 ? 0 : 0x10000000) | (v67 & 0xFF) << 20 | v82;
            v60 += 3;
            arr_v2[v96] = v84 << 20 | v81;
            arr_object = arr_object1;
            v3 = v83;
            arr_v1 = arr_v2;
        }
        return new k0(arr_v1, arr_object, v10, v11, s00.a, z, arr_v, v12, v56, m00, y0, x00, w0, d00);
    }

    public static long D(int v) [...] // Inlined contents

    public static int E(long v, Object object0) {
        return (int)(((Integer)E0.c.j(v, object0)));
    }

    public static long F(long v, Object object0) {
        return (long)(((Long)E0.c.j(v, object0)));
    }

    public final void G(long v, Object object0, int v1) {
        Unsafe unsafe0 = k0.p;
        Object object1 = this.n(v1);
        Object object2 = unsafe0.getObject(object0, v);
        this.n.getClass();
        if(!((c0)object2).i) {
            c0 c00 = c0.j.b();
            d0.b(c00, object2);
            unsafe0.putObject(object0, v, c00);
        }
        X.k(object1);
        throw null;
    }

    public final int H(Object object0, byte[] arr_b, int v, int v1, int v2, int v3, int v4, int v5, int v6, long v7, int v8, f f0) {
        Unsafe unsafe0 = k0.p;
        long v9 = (long)(this.a[v8 + 2] & 0xFFFFF);
        boolean z = true;
        switch(v6) {
            case 51: {
                if(v4 == 1) {
                    unsafe0.putObject(object0, v7, Double.longBitsToDouble(a.k(arr_b, v)));
                    unsafe0.putInt(object0, v9, v3);
                    return v + 8;
                }
                break;
            }
            case 52: {
                if(v4 == 5) {
                    unsafe0.putObject(object0, v7, Float.intBitsToFloat(a.j(arr_b, v)));
                    unsafe0.putInt(object0, v9, v3);
                    return v + 4;
                }
                break;
            }
            case 53: 
            case 54: {
                if(v4 == 0) {
                    int v10 = a.v(arr_b, v, f0);
                    unsafe0.putObject(object0, v7, f0.b);
                    unsafe0.putInt(object0, v9, v3);
                    return v10;
                }
                break;
            }
            case 58: {
                if(v4 == 0) {
                    int v12 = a.v(arr_b, v, f0);
                    if(f0.b == 0L) {
                        z = false;
                    }
                    unsafe0.putObject(object0, v7, Boolean.valueOf(z));
                    unsafe0.putInt(object0, v9, v3);
                    return v12;
                }
                break;
            }
            case 59: {
                if(v4 == 2) {
                    int v13 = a.t(arr_b, v, f0);
                    int v14 = f0.a;
                    if(v14 == 0) {
                        unsafe0.putObject(object0, v7, "");
                    }
                    else {
                        if((v5 & 0x20000000) != 0 && !G0.a.c(arr_b, v13, v13 + v14)) {
                            throw S.b();
                        }
                        unsafe0.putObject(object0, v7, new String(arr_b, v13, v14, P.a));
                        v13 += v14;
                    }
                    unsafe0.putInt(object0, v9, v3);
                    return v13;
                }
                break;
            }
            case 60: {
                if(v4 == 2) {
                    Object object1 = this.A(v3, v8, object0);
                    int v15 = a.M(object1, this.o(v8), arr_b, v, v1, f0);
                    this.U(v3, v8, object0, object1);
                    return v15;
                }
                break;
            }
            case 61: {
                if(v4 == 2) {
                    int v16 = a.i(arr_b, v, f0);
                    unsafe0.putObject(object0, v7, f0.c);
                    unsafe0.putInt(object0, v9, v3);
                    return v16;
                }
                break;
            }
            case 55: 
            case 62: {
                if(v4 == 0) {
                    int v11 = a.t(arr_b, v, f0);
                    unsafe0.putObject(object0, v7, f0.a);
                    unsafe0.putInt(object0, v9, v3);
                    return v11;
                }
                break;
            }
            case 0x3F: {
                if(v4 == 0) {
                    int v17 = a.t(arr_b, v, f0);
                    int v18 = f0.a;
                    this.m(v8);
                    unsafe0.putObject(object0, v7, v18);
                    unsafe0.putInt(object0, v9, v3);
                    return v17;
                }
                break;
            }
            case 57: 
            case 0x40: {
                if(v4 == 5) {
                    unsafe0.putObject(object0, v7, a.j(arr_b, v));
                    unsafe0.putInt(object0, v9, v3);
                    return v + 4;
                }
                break;
            }
            case 56: 
            case 65: {
                if(v4 == 1) {
                    unsafe0.putObject(object0, v7, a.k(arr_b, v));
                    unsafe0.putInt(object0, v9, v3);
                    return v + 8;
                }
                break;
            }
            case 66: {
                if(v4 == 0) {
                    int v19 = a.t(arr_b, v, f0);
                    unsafe0.putObject(object0, v7, ((int)(-(f0.a & 1) ^ f0.a >>> 1)));
                    unsafe0.putInt(object0, v9, v3);
                    return v19;
                }
                break;
            }
            case 67: {
                if(v4 == 0) {
                    int v20 = a.v(arr_b, v, f0);
                    unsafe0.putObject(object0, v7, ((long)(-(f0.b & 1L) ^ f0.b >>> 1)));
                    unsafe0.putInt(object0, v9, v3);
                    return v20;
                }
                break;
            }
            case 68: {
                if(v4 == 3) {
                    Object object2 = this.A(v3, v8, object0);
                    int v21 = a.L(object2, this.o(v8), arr_b, v, v1, v2 & -8 | 4, f0);
                    this.U(v3, v8, object0, object2);
                    return v21;
                }
                break;
            }
            default: {
                return v;
            }
        }
        return v;
    }

    public final int I(Object object0, byte[] arr_b, int v, int v1, int v2, f f0) {
        int v38;
        int v37;
        int v36;
        int v26;
        int v25;
        Object object3;
        Unsafe unsafe2;
        int v29;
        Object object4;
        Unsafe unsafe3;
        f f4;
        int v31;
        f f6;
        Object object6;
        int v30;
        f f5;
        int v27;
        int v24;
        Unsafe unsafe1;
        int v17;
        int v16;
        Object object2;
        int v15;
        Object object1 = object0;
        f f1 = f0;
        k0.k(object1);
        Unsafe unsafe0 = k0.p;
        int v3 = v;
        int v4 = -1;
        int v5 = 0;
        int v6 = 0xFFFFF;
        int v7 = 0;
        int v8 = 0;
        while(true) {
            if(v3 >= v1) {
                unsafe1 = unsafe0;
                object2 = object1;
                break;
            }
            int v9 = v3 + 1;
            int v10 = arr_b[v3];
            if(v10 < 0) {
                v9 = a.s(v10, arr_b, v9, f1);
                v10 = f1.a;
            }
            v8 = v10;
            v3 = v9;
            int v11 = v8 >>> 3;
            int v12 = v8 & 7;
            int v13 = this.d;
            int v14 = this.c;
            if(v11 <= v4) {
                v15 = v11 < v14 || v11 > v13 ? -1 : this.S(v11, 0);
            }
            else if(v11 < v14 || v11 > v13) {
                v15 = -1;
            }
            else {
                v15 = this.S(v11, v5 / 3);
            }
            if(v15 == -1) {
                object2 = object1;
                v16 = v8;
                v17 = v11;
                v5 = 0;
                unsafe1 = unsafe0;
            }
            else {
                int[] arr_v = this.a;
                int v18 = arr_v[v15 + 1];
                int v19 = (v18 & 0xFF00000) >>> 20;
                long v20 = (long)(v18 & 0xFFFFF);
                if(v19 <= 17) {
                    int v21 = arr_v[v15 + 2];
                    int v22 = 1 << (v21 >>> 20);
                    int v23 = v21 & 0xFFFFF;
                    if(v23 == v6) {
                        v24 = v6;
                    }
                    else {
                        if(v6 != 0xFFFFF) {
                            unsafe0.putInt(object1, ((long)v6), v7);
                        }
                        v7 = unsafe0.getInt(object1, ((long)v23));
                        v24 = v23;
                    }
                    switch(v19) {
                        case 0: {
                            unsafe2 = unsafe0;
                            v25 = v3;
                            v26 = v15;
                            if(v12 == 1) {
                                double f2 = Double.longBitsToDouble(a.k(arr_b, v25));
                                E0.c.n(object1, v20, f2);
                                v3 = v25 + 8;
                                v5 = v26;
                                v4 = v11;
                                v6 = v24;
                                v7 |= v22;
                                unsafe0 = unsafe2;
                                continue;
                            }
                            object3 = object1;
                            break;
                        }
                        case 1: {
                            unsafe2 = unsafe0;
                            v25 = v3;
                            v26 = v15;
                            if(v12 == 5) {
                                float f3 = Float.intBitsToFloat(a.j(arr_b, v25));
                                E0.c.o(object1, v20, f3);
                                v3 = v25 + 4;
                                v27 = v7 | v22;
                                v5 = v26;
                                goto label_89;
                            }
                            object3 = object1;
                            break;
                        }
                        case 2: 
                        case 3: {
                            v25 = v3;
                            v26 = v15;
                            if(v12 == 0) {
                                int v28 = a.v(arr_b, v25, f1);
                                unsafe0.putLong(object1, v20, f1.b);
                                unsafe2 = unsafe0;
                                v27 = v7 | v22;
                                v5 = v26;
                                v3 = v28;
                            label_89:
                                v4 = v11;
                                v6 = v24;
                                v7 = v27;
                                unsafe0 = unsafe2;
                                continue;
                            }
                            else {
                                unsafe2 = unsafe0;
                            }
                            object3 = object1;
                            break;
                        }
                        case 7: {
                            unsafe3 = unsafe0;
                            object4 = object1;
                            f5 = f1;
                            v26 = v15;
                            v29 = v3;
                            if(v12 == 0) {
                                v30 = a.v(arr_b, v29, f5);
                                E0.c.l(v20, object4, f5.b != 0L);
                                goto label_163;
                            }
                            object3 = object4;
                            unsafe2 = unsafe3;
                            v25 = v29;
                            break;
                        }
                        case 8: {
                            unsafe3 = unsafe0;
                            object4 = object1;
                            f5 = f1;
                            v26 = v15;
                            v29 = v3;
                            if(v12 == 2) {
                                v30 = (0x20000000 & v18) == 0 ? a.o(arr_b, v29, f5) : a.p(arr_b, v29, f5);
                                unsafe3.putObject(object4, v20, f5.c);
                                goto label_163;
                            }
                            object3 = object4;
                            unsafe2 = unsafe3;
                            v25 = v29;
                            break;
                        }
                        case 9: {
                            object4 = object1;
                            v26 = v15;
                            v29 = v3;
                            if(v12 == 2) {
                                Object object5 = this.z(v26, object4);
                                unsafe3 = unsafe0;
                                v30 = a.M(object5, this.o(v26), arr_b, v29, v1, f1);
                                f5 = f1;
                                this.T(object4, object5, v26);
                            label_163:
                                v7 |= v22;
                                v3 = v30;
                                object1 = object4;
                                v5 = v26;
                                v4 = v11;
                                f1 = f5;
                                unsafe0 = unsafe3;
                                v6 = v24;
                                continue;
                            }
                            else {
                                unsafe3 = unsafe0;
                            }
                            object3 = object4;
                            unsafe2 = unsafe3;
                            v25 = v29;
                            break;
                        }
                        case 10: {
                            object6 = object1;
                            f6 = f1;
                            v26 = v15;
                            v29 = v3;
                            if(v12 == 2) {
                                v31 = a.i(arr_b, v29, f6);
                                unsafe0.putObject(object6, v20, f6.c);
                                goto label_201;
                            }
                            unsafe2 = unsafe0;
                            object3 = object6;
                            v25 = v29;
                            break;
                        }
                        case 4: 
                        case 11: {
                            f4 = f1;
                            v25 = v3;
                            v26 = v15;
                            if(v12 == 0) {
                                v3 = a.t(arr_b, v25, f4);
                                unsafe0.putInt(object1, v20, f4.a);
                                goto label_112;
                            }
                            else {
                                unsafe2 = unsafe0;
                                object3 = object1;
                                break;
                            }
                            goto label_107;
                        }
                        case 12: {
                            object6 = object1;
                            f6 = f1;
                            v26 = v15;
                            v29 = v3;
                            if(v12 == 0) {
                                v31 = a.t(arr_b, v29, f6);
                                int v32 = f6.a;
                                this.m(v26);
                                unsafe0.putInt(object6, v20, v32);
                                goto label_201;
                            }
                            unsafe2 = unsafe0;
                            object3 = object6;
                            v25 = v29;
                            break;
                        }
                        case 6: 
                        case 13: {
                        label_122:
                            unsafe3 = unsafe0;
                            object4 = object1;
                            v26 = v15;
                            v29 = v3;
                            if(v12 == 5) {
                                unsafe3.putInt(object4, v20, a.j(arr_b, v29));
                                v3 = v29 + 4;
                                v5 = v26;
                                v4 = v11;
                                v7 |= v22;
                                unsafe0 = unsafe3;
                                object1 = object4;
                                v6 = v24;
                                continue;
                            }
                            object3 = object4;
                            unsafe2 = unsafe3;
                            v25 = v29;
                            break;
                        }
                        case 5: 
                        case 14: {
                        label_107:
                            v26 = v15;
                            if(v12 == 1) {
                                f4 = f1;
                                unsafe0.putLong(object1, v20, a.k(arr_b, v3));
                                v3 += 8;
                            label_112:
                                v7 |= v22;
                                f1 = f4;
                                v5 = v26;
                                v4 = v11;
                                v6 = v24;
                                continue;
                            }
                            else {
                                v25 = v3;
                                unsafe2 = unsafe0;
                                object3 = object1;
                                break;
                            }
                            goto label_122;
                        }
                        case 15: {
                            object6 = object1;
                            f6 = f1;
                            v26 = v15;
                            v29 = v3;
                            if(v12 == 0) {
                                v31 = a.t(arr_b, v29, f6);
                                unsafe0.putInt(object6, v20, -(f6.a & 1) ^ f6.a >>> 1);
                            label_201:
                                v7 |= v22;
                                v5 = v26;
                                f1 = f6;
                                v3 = v31;
                                object1 = object6;
                                v4 = v11;
                                v6 = v24;
                                continue;
                            }
                            unsafe2 = unsafe0;
                            object3 = object6;
                            v25 = v29;
                            break;
                        }
                        case 16: {
                            v26 = v15;
                            if(v12 == 0) {
                                int v33 = a.v(arr_b, v3, f1);
                                unsafe0.putLong(object1, v20, -(f1.b & 1L) ^ f1.b >>> 1);
                                object2 = object1;
                                v3 = v33;
                                v5 = v26;
                                v4 = v11;
                                v6 = v24;
                                v7 |= v22;
                                object1 = object2;
                                continue;
                            }
                            else {
                                unsafe2 = unsafe0;
                                object3 = object1;
                                v25 = v3;
                                break;
                            }
                            goto label_228;
                        }
                        case 17: {
                        label_228:
                            if(v12 == 3) {
                                Object object7 = this.z(v15, object1);
                                int v34 = a.L(object7, this.o(v15), arr_b, v3, v1, v11 << 3 | 4, f1);
                                this.T(object1, object7, v15);
                                v7 |= v22;
                                v5 = v15;
                                v3 = v34;
                                v4 = v11;
                                v6 = v24;
                                continue;
                            }
                            else {
                                v26 = v15;
                                unsafe2 = unsafe0;
                                object3 = object1;
                                v25 = v3;
                            }
                            break;
                        }
                        default: {
                            unsafe2 = unsafe0;
                            object3 = object1;
                            v25 = v3;
                            v26 = v15;
                        }
                    }
                    v3 = v25;
                    v16 = v8;
                    v5 = v26;
                    v17 = v11;
                    v6 = v24;
                    unsafe1 = unsafe2;
                    object2 = object3;
                }
                else {
                    if(v19 == 27) {
                        if(v12 == 2) {
                            O o0 = (O)unsafe0.getObject(object1, v20);
                            if(!((d)o0).i) {
                                int v35 = o0.size();
                                o0 = o0.f((v35 == 0 ? 10 : v35 * 2));
                                unsafe0.putObject(object1, v20, o0);
                            }
                            v3 = a.n(this.o(v15), v8, arr_b, v3, v1, o0, f0);
                            v5 = v15;
                            v4 = v11;
                            f1 = f0;
                            object1 = object0;
                            continue;
                        }
                        else {
                            v16 = v8;
                            v36 = v6;
                            v37 = v7;
                            v17 = v11;
                            unsafe1 = unsafe0;
                            v38 = v15;
                            object2 = object0;
                            goto label_314;
                        }
                        goto label_271;
                    }
                    else {
                    label_271:
                        v16 = v8;
                        if(v19 <= 49) {
                            v17 = v11;
                            unsafe1 = unsafe0;
                            int v39 = this.K(object0, arr_b, v3, v1, v16, v12, v15, ((long)v18), v19, v20, f0);
                            if(v39 == v3) {
                                object2 = object0;
                                v3 = v39;
                                v5 = v15;
                                goto label_317;
                            }
                            else {
                                f1 = f0;
                                v3 = v39;
                                v5 = v15;
                                v4 = v17;
                                v8 = v16;
                                object1 = object0;
                                unsafe0 = unsafe1;
                                continue;
                            }
                            goto label_289;
                        }
                        else {
                        label_289:
                            v36 = v6;
                            v37 = v7;
                            v17 = v11;
                            unsafe1 = unsafe0;
                            v38 = v15;
                            if(v19 == 50) {
                                if(v12 != 2) {
                                    object2 = object0;
                                    goto label_314;
                                }
                                this.G(v20, object0, v38);
                                throw null;
                            }
                            else {
                                int v40 = this.H(object0, arr_b, v3, v1, v16, v17, v12, v18, v19, v20, v38, f0);
                                object2 = object0;
                                if(v40 == v3) {
                                    v3 = v40;
                                }
                                else {
                                    f1 = f0;
                                    v3 = v40;
                                    v5 = v38;
                                    unsafe0 = unsafe1;
                                    v7 = v37;
                                    v4 = v17;
                                    v6 = v36;
                                    v8 = v16;
                                    object1 = object2;
                                    continue;
                                }
                            }
                        }
                    }
                label_314:
                    v5 = v38;
                    v7 = v37;
                    v6 = v36;
                }
            }
        label_317:
            if(v16 == v2 && v2 != 0) {
                v8 = v16;
                break;
            }
            w0 w00 = ((G)object2).unknownFields;
            if(w00 == w0.f) {
                w00 = new w0();
                ((G)object2).unknownFields = w00;
            }
            f1 = f0;
            v8 = v16;
            unsafe0 = unsafe1;
            v4 = v17;
            v3 = a.q(v16, arr_b, v3, v1, w00, f0);
            object1 = object2;
        }
        if(v6 != 0xFFFFF) {
            unsafe1.putInt(object2, ((long)v6), v7);
        }
        for(int v41 = this.i; v41 < this.j; ++v41) {
            this.l(object2, null, this.h[v41]);
        }
        if(v2 == 0) {
            if(v3 != v1) {
                throw S.f();
            }
            return v3;
        }
        if(v3 > v1 || v8 != v2) {
            throw S.f();
        }
        return v3;
    }

    public final void J(Object object0, byte[] arr_b, int v, int v1, f f0) {
        int v32;
        int v31;
        Object object3;
        Unsafe unsafe2;
        int v26;
        Unsafe unsafe3;
        byte[] arr_b3;
        Object object4;
        Object object6;
        int v23;
        byte[] arr_b2;
        int v22;
        int v15;
        int v14;
        int v13;
        Unsafe unsafe1;
        int v12;
        Object object2;
        int v11;
        Object object1 = object0;
        byte[] arr_b1 = arr_b;
        k0.k(object1);
        Unsafe unsafe0 = k0.p;
        int v2 = v;
        int v3 = -1;
        int v4 = 0;
        int v5 = 0xFFFFF;
        int v6 = 0;
        while(v2 < v1) {
            int v7 = v2 + 1;
            int v8 = arr_b1[v2];
            if(v8 < 0) {
                v7 = a.s(v8, arr_b1, v7, f0);
                v8 = f0.a;
            }
            int v9 = this.d;
            int v10 = this.c;
            if(v8 >>> 3 <= v3) {
                v11 = v8 >>> 3 < v10 || v8 >>> 3 > v9 ? -1 : this.S(v8 >>> 3, 0);
            }
            else if(v8 >>> 3 < v10 || v8 >>> 3 > v9) {
                v11 = -1;
            }
            else {
                v11 = this.S(v8 >>> 3, v4 / 3);
            }
            if(v11 == -1) {
                object2 = object1;
                v12 = v7;
                unsafe1 = unsafe0;
                v13 = v8;
                v14 = v8 >>> 3;
                v15 = 0;
            }
            else {
                int v16 = this.a[v11 + 1];
                int v17 = (v16 & 0xFF00000) >>> 20;
                int[] arr_v = this.a;
                long v18 = (long)(v16 & 0xFFFFF);
                if(v17 <= 17) {
                    int v19 = arr_v[v11 + 2];
                    int v20 = 1 << (v19 >>> 20);
                    int v21 = v19 & 0xFFFFF;
                    if(v21 == v5) {
                        v22 = v16;
                    }
                    else {
                        v22 = v16;
                        if(v5 != 0xFFFFF) {
                            unsafe0.putInt(object1, ((long)v5), v6);
                        }
                        if(v21 != 0xFFFFF) {
                            v6 = unsafe0.getInt(object1, ((long)v21));
                        }
                        v5 = v21;
                    }
                    switch(v17) {
                        case 0: {
                            unsafe2 = unsafe0;
                            arr_b2 = arr_b1;
                            v23 = v7;
                            if((v8 & 7) == 1) {
                                double f1 = Double.longBitsToDouble(a.k(arr_b2, v23));
                                E0.c.n(object1, v18, f1);
                                v2 = v23 + 8;
                                v6 |= v20;
                                goto label_70;
                            }
                            object3 = object1;
                            break;
                        }
                        case 1: {
                            unsafe2 = unsafe0;
                            arr_b2 = arr_b1;
                            v23 = v7;
                            if((v8 & 7) == 5) {
                                float f2 = Float.intBitsToFloat(a.j(arr_b2, v23));
                                E0.c.o(object1, v18, f2);
                                v2 = v23 + 4;
                                v6 |= v20;
                            label_70:
                                arr_b1 = arr_b2;
                                v4 = v11;
                                v3 = v8 >>> 3;
                                unsafe0 = unsafe2;
                                continue;
                            }
                            object3 = object1;
                            break;
                        }
                        case 2: 
                        case 3: {
                            v23 = v7;
                            if((v8 & 7) == 0) {
                                int v24 = a.v(arr_b1, v23, f0);
                                unsafe0.putLong(object1, v18, f0.b);
                                v6 |= v20;
                                v2 = v24;
                                v4 = v11;
                                v3 = v8 >>> 3;
                                continue;
                            }
                            else {
                                unsafe2 = unsafe0;
                            }
                            object3 = object1;
                            break;
                        }
                        case 7: {
                            object4 = object1;
                            arr_b3 = arr_b1;
                            unsafe3 = unsafe0;
                            v26 = v7;
                            if((v8 & 7) == 0) {
                                v2 = a.v(arr_b3, v26, f0);
                                E0.c.l(v18, object4, f0.b != 0L);
                                v6 |= v20;
                                goto label_150;
                            }
                            v23 = v26;
                            object3 = object4;
                            unsafe2 = unsafe3;
                            break;
                        }
                        case 8: {
                            object4 = object1;
                            arr_b3 = arr_b1;
                            unsafe3 = unsafe0;
                            v26 = v7;
                            if((v8 & 7) == 2) {
                                v2 = (v22 & 0x20000000) == 0 ? a.o(arr_b3, v26, f0) : a.p(arr_b3, v26, f0);
                                unsafe3.putObject(object4, v18, f0.c);
                                v6 |= v20;
                                goto label_150;
                            }
                            v23 = v26;
                            object3 = object4;
                            unsafe2 = unsafe3;
                            break;
                        }
                        case 9: {
                            object4 = object1;
                            if((v8 & 7) == 2) {
                                Object object5 = this.z(v11, object4);
                                unsafe3 = unsafe0;
                                int v27 = a.M(object5, this.o(v11), arr_b1, v7, v1, f0);
                                arr_b3 = arr_b1;
                                this.T(object4, object5, v11);
                                v6 |= v20;
                                v2 = v27;
                            label_150:
                                unsafe0 = unsafe3;
                                arr_b1 = arr_b3;
                                v4 = v11;
                                v3 = v8 >>> 3;
                                object1 = object4;
                                continue;
                            }
                            else {
                                object3 = object4;
                                unsafe2 = unsafe0;
                                v23 = v7;
                                break;
                            }
                            goto label_159;
                        }
                        case 10: {
                        label_159:
                            object6 = object1;
                            if((v8 & 7) == 2) {
                                v2 = a.i(arr_b1, v7, f0);
                                unsafe0.putObject(object6, v18, f0.c);
                                goto label_173;
                            }
                            unsafe2 = unsafe0;
                            object3 = object6;
                            v23 = v7;
                            break;
                        }
                        case 4: 
                        case 11: {
                            v23 = v7;
                            if((v8 & 7) == 0) {
                                int v25 = a.t(arr_b1, v23, f0);
                                unsafe0.putInt(object1, v18, f0.a);
                                v6 |= v20;
                                v2 = v25;
                                v4 = v11;
                                v3 = v8 >>> 3;
                                continue;
                            }
                            else {
                                unsafe2 = unsafe0;
                                object3 = object1;
                                break;
                            }
                            goto label_99;
                        }
                        case 12: {
                            object6 = object1;
                            if((v8 & 7) == 0) {
                                v2 = a.t(arr_b1, v7, f0);
                                unsafe0.putInt(object6, v18, f0.a);
                                goto label_173;
                            }
                            unsafe2 = unsafe0;
                            object3 = object6;
                            v23 = v7;
                            break;
                        }
                        case 6: 
                        case 13: {
                        label_110:
                            object4 = object1;
                            arr_b3 = arr_b1;
                            unsafe3 = unsafe0;
                            v26 = v7;
                            if((v8 & 7) == 5) {
                                unsafe3.putInt(object4, v18, a.j(arr_b3, v26));
                                v2 = v26 + 4;
                                v6 |= v20;
                                goto label_150;
                            }
                            v23 = v26;
                            object3 = object4;
                            unsafe2 = unsafe3;
                            break;
                        }
                        case 5: 
                        case 14: {
                        label_99:
                            if((v8 & 7) == 1) {
                                unsafe0.putLong(object1, v18, a.k(arr_b1, v7));
                                v2 = v7 + 8;
                                v6 |= v20;
                                v4 = v11;
                                v3 = v8 >>> 3;
                                continue;
                            }
                            else {
                                v23 = v7;
                                unsafe2 = unsafe0;
                                object3 = object1;
                                break;
                            }
                            goto label_110;
                        }
                        case 15: {
                            object6 = object1;
                            if((v8 & 7) == 0) {
                                v2 = a.t(arr_b1, v7, f0);
                                unsafe0.putInt(object6, v18, -(f0.a & 1) ^ f0.a >>> 1);
                            label_173:
                                v6 |= v20;
                                v4 = v11;
                                v3 = v8 >>> 3;
                                object1 = object6;
                                continue;
                            }
                            unsafe2 = unsafe0;
                            object3 = object6;
                            v23 = v7;
                            break;
                        }
                        case 16: {
                            if((v8 & 7) == 0) {
                                int v28 = a.v(arr_b1, v7, f0);
                                unsafe0.putLong(object1, v18, -(f0.b & 1L) ^ f0.b >>> 1);
                                v6 |= v20;
                                v4 = v11;
                                v3 = v8 >>> 3;
                                v2 = v28;
                                continue;
                            }
                            else {
                                unsafe2 = unsafe0;
                                object3 = object1;
                                v23 = v7;
                            }
                            break;
                        }
                        default: {
                            unsafe2 = unsafe0;
                            object3 = object1;
                            v23 = v7;
                            break;
                        }
                    }
                    v13 = v8;
                    object2 = object3;
                    v12 = v23;
                    v14 = v8 >>> 3;
                    unsafe1 = unsafe2;
                    v15 = v11;
                }
                else {
                    if(v17 == 27) {
                        if((v8 & 7) == 2) {
                            O o0 = (O)unsafe0.getObject(object1, v18);
                            if(!((d)o0).i) {
                                int v29 = o0.size();
                                o0 = o0.f((v29 == 0 ? 10 : v29 * 2));
                                unsafe0.putObject(object1, v18, o0);
                            }
                            int v30 = a.n(this.o(v11), v8, arr_b1, v7, v1, o0, f0);
                            object1 = object0;
                            arr_b1 = arr_b;
                            v2 = v30;
                            v4 = v11;
                            v3 = v8 >>> 3;
                            continue;
                        }
                        else {
                            v13 = v8;
                            unsafe1 = unsafe0;
                            v31 = v5;
                            v32 = v6;
                            v14 = v8 >>> 3;
                            v15 = v11;
                            v12 = v7;
                            object2 = object0;
                            goto label_265;
                        }
                        goto label_223;
                    }
                    else {
                    label_223:
                        v13 = v8;
                        if(v17 <= 49) {
                            unsafe1 = unsafe0;
                            v14 = v8 >>> 3;
                            int v33 = this.K(object0, arr_b, v7, v1, v13, v8 & 7, v11, ((long)v16), v17, v18, f0);
                            v15 = v11;
                            if(v33 == v7) {
                                v12 = v33;
                                object2 = object0;
                                goto label_267;
                            }
                            else {
                                arr_b1 = arr_b;
                                object1 = object0;
                                v2 = v33;
                                v4 = v15;
                                v3 = v14;
                                unsafe0 = unsafe1;
                                continue;
                            }
                            goto label_240;
                        }
                        else {
                        label_240:
                            unsafe1 = unsafe0;
                            v14 = v8 >>> 3;
                            v15 = v11;
                            v31 = v5;
                            v32 = v6;
                            if(v17 == 50) {
                                if((v8 & 7) != 2) {
                                    v12 = v7;
                                    object2 = object0;
                                    goto label_265;
                                }
                                this.G(v18, object0, v15);
                                throw null;
                            }
                            else {
                                int v34 = this.H(object0, arr_b, v7, v1, v13, v14, v8 & 7, v16, v17, v18, v15, f0);
                                object2 = object0;
                                if(v34 == v7) {
                                    v12 = v34;
                                }
                                else {
                                    object1 = object2;
                                    v2 = v34;
                                    v4 = v15;
                                    v5 = v31;
                                    v6 = v32;
                                    v3 = v14;
                                    unsafe0 = unsafe1;
                                    arr_b1 = arr_b;
                                    continue;
                                }
                            }
                        }
                    }
                label_265:
                    v5 = v31;
                    v6 = v32;
                }
            }
        label_267:
            w0 w00 = ((G)object2).unknownFields;
            if(w00 == w0.f) {
                w00 = new w0();
                ((G)object2).unknownFields = w00;
            }
            arr_b1 = arr_b;
            object1 = object2;
            v4 = v15;
            v3 = v14;
            unsafe0 = unsafe1;
            v2 = a.q(v13, arr_b, v12, v1, w00, f0);
        }
        if(v5 != 0xFFFFF) {
            unsafe0.putInt(object1, ((long)v5), v6);
        }
        if(v2 != v1) {
            throw S.f();
        }
    }

    public final int K(Object object0, byte[] arr_b, int v, int v1, int v2, int v3, int v4, long v5, int v6, long v7, f f0) {
        int v31;
        int v44;
        Unsafe unsafe0 = k0.p;
        O o0 = (O)unsafe0.getObject(object0, v7);
        if(!((d)o0).i) {
            int v8 = o0.size();
            o0 = o0.f((v8 == 0 ? 10 : v8 * 2));
            unsafe0.putObject(object0, v7, o0);
        }
        switch(v6) {
            case 26: {
                if(v3 == 2) {
                    if((v5 & 0x20000000L) == 0L) {
                        int v23 = a.t(arr_b, v, f0);
                        int v24 = f0.a;
                        if(v24 < 0) {
                            throw S.e();
                        }
                        if(v24 == 0) {
                            o0.add("");
                            goto label_90;
                        }
                        else {
                            o0.add(new String(arr_b, v23, v24, P.a));
                        }
                    alab1:
                        while(true) {
                            v23 += v24;
                            while(true) {
                            label_90:
                                if(v23 >= v1) {
                                    break alab1;
                                }
                                int v25 = a.t(arr_b, v23, f0);
                                if(v2 != f0.a) {
                                    break alab1;
                                }
                                v23 = a.t(arr_b, v25, f0);
                                v24 = f0.a;
                                if(v24 < 0) {
                                    throw S.e();
                                }
                                if(v24 != 0) {
                                    o0.add(new String(arr_b, v23, v24, P.a));
                                    break;
                                }
                                o0.add("");
                            }
                        }
                        return v23;
                    }
                    int v26 = a.t(arr_b, v, f0);
                    int v27 = f0.a;
                    if(v27 < 0) {
                        throw S.e();
                    }
                    if(v27 == 0) {
                        o0.add("");
                        goto label_114;
                    }
                    int v28 = v26 + v27;
                    if(!G0.a.c(arr_b, v26, v28)) {
                        throw S.b();
                    }
                    o0.add(new String(arr_b, v26, v27, P.a));
                alab2:
                    while(true) {
                        v26 = v28;
                        while(true) {
                        label_114:
                            if(v26 >= v1) {
                                return v26;
                            }
                            int v29 = a.t(arr_b, v26, f0);
                            if(v2 != f0.a) {
                                return v26;
                            }
                            v26 = a.t(arr_b, v29, f0);
                            int v30 = f0.a;
                            if(v30 < 0) {
                                throw S.e();
                            }
                            if(v30 != 0) {
                                v28 = v26 + v30;
                                if(!G0.a.c(arr_b, v26, v28)) {
                                    break alab2;
                                }
                                o0.add(new String(arr_b, v26, v30, P.a));
                                break;
                            }
                            o0.add("");
                        }
                    }
                    throw S.b();
                }
                return v;
            }
            case 27: {
                return v3 == 2 ? a.n(this.o(v4), v2, arr_b, v, v1, o0, f0) : v;
            }
            case 28: {
                v44 = v;
                if(v3 == 2) {
                    int v55 = a.t(arr_b, v44, f0);
                    int v56 = f0.a;
                    if(v56 < 0) {
                        throw S.e();
                    }
                    if(v56 > arr_b.length - v55) {
                        throw S.g();
                    }
                    if(v56 == 0) {
                        o0.add(k.j);
                        goto label_273;
                    }
                    else {
                        o0.add(k.l(arr_b, v55, v56));
                    }
                alab3:
                    while(true) {
                        v55 += v56;
                        while(true) {
                        label_273:
                            if(v55 >= v1) {
                                return v55;
                            }
                            int v57 = a.t(arr_b, v55, f0);
                            if(v2 != f0.a) {
                                return v55;
                            }
                            v55 = a.t(arr_b, v57, f0);
                            v56 = f0.a;
                            if(v56 < 0) {
                                throw S.e();
                            }
                            if(v56 > arr_b.length - v55) {
                                break alab3;
                            }
                            if(v56 != 0) {
                                o0.add(k.l(arr_b, v55, v56));
                                break;
                            }
                            o0.add(k.j);
                        }
                    }
                    throw S.g();
                }
                break;
            }
            case 18: 
            case 35: {
                v44 = v;
                if(v3 == 2) {
                    int v45 = a.t(arr_b, v44, f0);
                    int v46 = f0.a + v45;
                    while(v45 < v46) {
                        ((s)o0).k(Double.longBitsToDouble(a.k(arr_b, v45)));
                        v45 += 8;
                    }
                    if(v45 != v46) {
                        throw S.g();
                    }
                    return v45;
                }
                if(v3 == 1) {
                    ((s)o0).k(Double.longBitsToDouble(a.k(arr_b, v)));
                    int v47;
                    while((v47 = v44 + 8) < v1) {
                        v44 = a.t(arr_b, v47, f0);
                        if(v2 != f0.a) {
                            break;
                        }
                        ((s)o0).k(Double.longBitsToDouble(a.k(arr_b, v44)));
                    }
                    return v47;
                }
                break;
            }
            case 19: 
            case 36: {
                v44 = v;
                if(v3 == 2) {
                    int v48 = a.t(arr_b, v44, f0);
                    int v49 = f0.a + v48;
                    while(v48 < v49) {
                        ((z)o0).k(Float.intBitsToFloat(a.j(arr_b, v48)));
                        v48 += 4;
                    }
                    if(v48 != v49) {
                        throw S.g();
                    }
                    return v48;
                }
                if(v3 == 5) {
                    ((z)o0).k(Float.intBitsToFloat(a.j(arr_b, v)));
                    int v50;
                    while((v50 = v44 + 4) < v1) {
                        v44 = a.t(arr_b, v50, f0);
                        if(v2 != f0.a) {
                            break;
                        }
                        ((z)o0).k(Float.intBitsToFloat(a.j(arr_b, v44)));
                    }
                    return v50;
                }
                break;
            }
            case 20: 
            case 21: 
            case 37: 
            case 38: {
                v44 = v;
                if(v3 == 2) {
                    int v51 = a.t(arr_b, v44, f0);
                    int v52 = f0.a + v51;
                    while(v51 < v52) {
                        v51 = a.v(arr_b, v51, f0);
                        ((Z)o0).k(f0.b);
                    }
                    if(v51 != v52) {
                        throw S.g();
                    }
                    return v51;
                }
                if(v3 == 0) {
                    int v53 = a.v(arr_b, v44, f0);
                    ((Z)o0).k(f0.b);
                    while(v53 < v1) {
                        int v54 = a.t(arr_b, v53, f0);
                        if(v2 != f0.a) {
                            break;
                        }
                        v53 = a.v(arr_b, v54, f0);
                        ((Z)o0).k(f0.b);
                    }
                    return v53;
                }
                break;
            }
            case 25: 
            case 42: {
                switch(v3) {
                    case 0: {
                        int v19 = a.v(arr_b, v, f0);
                        ((g)o0).k(f0.b != 0L);
                        while(v19 < v1) {
                            int v20 = a.t(arr_b, v19, f0);
                            if(v2 != f0.a) {
                                break;
                            }
                            v19 = a.v(arr_b, v20, f0);
                            ((g)o0).k(f0.b != 0L);
                        }
                        return v19;
                    }
                    case 2: {
                        int v21 = a.t(arr_b, v, f0);
                        int v22 = f0.a + v21;
                        while(v21 < v22) {
                            v21 = a.v(arr_b, v21, f0);
                            ((g)o0).k(f0.b != 0L);
                        }
                        if(v21 != v22) {
                            throw S.g();
                        }
                        return v21;
                    }
                    default: {
                        return v;
                    }
                }
            }
            case 22: 
            case 29: 
            case 39: 
            case 43: {
                switch(v3) {
                    case 0: {
                        return a.u(v2, arr_b, v, v1, o0, f0);
                    }
                    case 2: {
                        int v9 = a.t(arr_b, v, f0);
                        int v10 = f0.a + v9;
                        while(v9 < v10) {
                            v9 = a.t(arr_b, v9, f0);
                            ((H)o0).k(f0.a);
                        }
                        if(v9 != v10) {
                            throw S.g();
                        }
                        return v9;
                    }
                    default: {
                        return v;
                    }
                }
            }
            case 30: 
            case 44: {
                switch(v3) {
                    case 0: {
                        v31 = a.u(v2, arr_b, v, v1, o0, f0);
                        break;
                    }
                    case 2: {
                        v31 = a.t(arr_b, v, f0);
                        int v32 = f0.a + v31;
                        while(v31 < v32) {
                            v31 = a.t(arr_b, v31, f0);
                            ((H)o0).k(f0.a);
                        }
                        if(v31 != v32) {
                            throw S.g();
                        }
                        break;
                    }
                    default: {
                        return v;
                    }
                }
                this.m(v4);
                return v31;
            }
            case 24: 
            case 0x1F: 
            case 41: 
            case 45: {
                switch(v3) {
                    case 2: {
                        int v15 = a.t(arr_b, v, f0);
                        int v16 = f0.a + v15;
                        while(v15 < v16) {
                            ((H)o0).k(a.j(arr_b, v15));
                            v15 += 4;
                        }
                        if(v15 != v16) {
                            throw S.g();
                        }
                        return v15;
                    }
                    case 5: {
                        ((H)o0).k(a.j(arr_b, v));
                        int v17;
                        for(v17 = v + 4; v17 < v1; v17 = v18 + 4) {
                            int v18 = a.t(arr_b, v17, f0);
                            if(v2 != f0.a) {
                                break;
                            }
                            ((H)o0).k(a.j(arr_b, v18));
                        }
                        return v17;
                    }
                    default: {
                        return v;
                    }
                }
            }
            case 23: 
            case 0x20: 
            case 40: 
            case 46: {
                switch(v3) {
                    case 1: {
                        ((Z)o0).k(a.k(arr_b, v));
                        int v11;
                        for(v11 = v + 8; v11 < v1; v11 = v12 + 8) {
                            int v12 = a.t(arr_b, v11, f0);
                            if(v2 != f0.a) {
                                break;
                            }
                            ((Z)o0).k(a.k(arr_b, v12));
                        }
                        return v11;
                    }
                    case 2: {
                        int v13 = a.t(arr_b, v, f0);
                        int v14 = f0.a + v13;
                        while(v13 < v14) {
                            ((Z)o0).k(a.k(arr_b, v13));
                            v13 += 8;
                        }
                        if(v13 != v14) {
                            throw S.g();
                        }
                        return v13;
                    }
                    default: {
                        return v;
                    }
                }
            }
            case 33: 
            case 0x2F: {
                switch(v3) {
                    case 0: {
                        int v33 = a.t(arr_b, v, f0);
                        ((H)o0).k(-(f0.a & 1) ^ f0.a >>> 1);
                        while(v33 < v1) {
                            int v34 = a.t(arr_b, v33, f0);
                            if(v2 != f0.a) {
                                break;
                            }
                            v33 = a.t(arr_b, v34, f0);
                            ((H)o0).k(-(f0.a & 1) ^ f0.a >>> 1);
                        }
                        return v33;
                    }
                    case 2: {
                        int v35 = a.t(arr_b, v, f0);
                        int v36 = f0.a + v35;
                        while(v35 < v36) {
                            v35 = a.t(arr_b, v35, f0);
                            ((H)o0).k(-(f0.a & 1) ^ f0.a >>> 1);
                        }
                        if(v35 != v36) {
                            throw S.g();
                        }
                        return v35;
                    }
                    default: {
                        return v;
                    }
                }
            }
            case 34: 
            case 0x30: {
                switch(v3) {
                    case 0: {
                        int v37 = a.v(arr_b, v, f0);
                        ((Z)o0).k(-(f0.b & 1L) ^ f0.b >>> 1);
                        while(v37 < v1) {
                            int v38 = a.t(arr_b, v37, f0);
                            if(v2 != f0.a) {
                                break;
                            }
                            v37 = a.v(arr_b, v38, f0);
                            ((Z)o0).k(-(f0.b & 1L) ^ f0.b >>> 1);
                        }
                        return v37;
                    }
                    case 2: {
                        int v39 = a.t(arr_b, v, f0);
                        int v40 = f0.a + v39;
                        while(v39 < v40) {
                            v39 = a.v(arr_b, v39, f0);
                            ((Z)o0).k(-(f0.b & 1L) ^ f0.b >>> 1);
                        }
                        if(v39 != v40) {
                            throw S.g();
                        }
                        return v39;
                    }
                    default: {
                        return v;
                    }
                }
            }
            case 49: {
                if(v3 == 3) {
                    t0 t00 = this.o(v4);
                    int v41 = v2 & -8 | 4;
                    int v42 = a.l(t00, arr_b, v, v1, v41, f0);
                    o0.add(f0.c);
                    while(v42 < v1) {
                        int v43 = a.t(arr_b, v42, f0);
                        if(v2 != f0.a) {
                            break;
                        }
                        v42 = a.l(t00, arr_b, v43, v1, v41, f0);
                        o0.add(f0.c);
                    }
                    return v42;
                }
                return v;
            }
            default: {
                return v;
            }
        }
        return v44;
    }

    public final void L(Object object0, long v, androidx.datastore.preferences.protobuf.k k0, t0 t00, v v1) {
        List list0 = this.l.c(v, object0);
        int v2 = k0.b;
        if((v2 & 7) != 3) {
            throw S.c();
        }
        while(true) {
            Object object1 = t00.newInstance();
            k0.c(object1, t00, v1);
            t00.c(object1);
            list0.add(object1);
            o o0 = (o)k0.e;
            if(o0.e() || k0.d != 0) {
                break;
            }
            int v3 = o0.z();
            if(v3 != v2) {
                k0.d = v3;
                return;
            }
        }
    }

    public final void M(Object object0, int v, androidx.datastore.preferences.protobuf.k k0, t0 t00, v v1) {
        List list0 = this.l.c(((long)(v & 0xFFFFF)), object0);
        int v2 = k0.b;
        if((v2 & 7) != 2) {
            throw S.c();
        }
        while(true) {
            Object object1 = t00.newInstance();
            k0.e(object1, t00, v1);
            t00.c(object1);
            list0.add(object1);
            o o0 = (o)k0.e;
            if(o0.e() || k0.d != 0) {
                break;
            }
            int v3 = o0.z();
            if(v3 != v2) {
                k0.d = v3;
                return;
            }
        }
    }

    public final void N(int v, androidx.datastore.preferences.protobuf.k k0, Object object0) {
        if((0x20000000 & v) != 0) {
            k0.P(2);
            E0.n(v & 0xFFFFF, object0, ((o)k0.e).y());
            return;
        }
        if(this.f) {
            k0.P(2);
            E0.n(v & 0xFFFFF, object0, ((o)k0.e).x());
            return;
        }
        E0.n(v & 0xFFFFF, object0, k0.i());
    }

    public final void O(int v, androidx.datastore.preferences.protobuf.k k0, Object object0) {
        Y y0 = this.l;
        if((0x20000000 & v) != 0) {
            k0.J(y0.c(((long)(v & 0xFFFFF)), object0), true);
            return;
        }
        k0.J(y0.c(((long)(v & 0xFFFFF)), object0), false);
    }

    public static Field P(Class class0, String s) {
        try {
            return class0.getDeclaredField(s);
        }
        catch(NoSuchFieldException unused_ex) {
            Field[] arr_field = class0.getDeclaredFields();
            for(int v = 0; v < arr_field.length; ++v) {
                Field field0 = arr_field[v];
                if(s.equals(field0.getName())) {
                    return field0;
                }
            }
            StringBuilder stringBuilder0 = b.h("Field ", s, " for ");
            stringBuilder0.append(class0.getName());
            stringBuilder0.append(" not found. Known fields are ");
            stringBuilder0.append(Arrays.toString(arr_field));
            throw new RuntimeException(stringBuilder0.toString());
        }
    }

    public final void Q(int v, Object object0) {
        int v1 = this.a[v + 2];
        if(((long)(0xFFFFF & v1)) == 0xFFFFFL) {
            return;
        }
        E0.l(0xFFFFF & v1, object0, 1 << (v1 >>> 20) | E0.c.h(((long)(0xFFFFF & v1)), object0));
    }

    public final void R(int v, int v1, Object object0) {
        E0.l(this.a[v1 + 2] & 0xFFFFF, object0, v);
    }

    public final int S(int v, int v1) {
        int[] arr_v = this.a;
        int v2 = arr_v.length / 3 - 1;
        while(v1 <= v2) {
            int v3 = v2 + v1 >>> 1;
            int v4 = v3 * 3;
            int v5 = arr_v[v4];
            if(v == v5) {
                return v4;
            }
            if(v < v5) {
                v2 = v3 - 1;
            }
            else {
                v1 = v3 + 1;
            }
        }
        return -1;
    }

    public final void T(Object object0, Object object1, int v) {
        int v1 = this.W(v);
        k0.p.putObject(object0, ((long)(v1 & 0xFFFFF)), object1);
        this.Q(v, object0);
    }

    public final void U(int v, int v1, Object object0, Object object1) {
        int v2 = this.W(v1);
        k0.p.putObject(object0, ((long)(v2 & 0xFFFFF)), object1);
        this.R(v, v1, object0);
    }

    public static int V(int v) [...] // Inlined contents

    public final int W(int v) {
        return this.a[v + 1];
    }

    public final void X(Object object0, b0 b00) {
        int v10;
        int v8;
        int[] arr_v = this.a;
        Unsafe unsafe0 = k0.p;
        int v1 = 0xFFFFF;
        int v2 = 0;
        for(int v = 0; v < arr_v.length; v = v10 + 3) {
            int v3 = this.W(v);
            int v4 = arr_v[v];
            int v5 = (v3 & 0xFF00000) >>> 20;
            if(v5 <= 17) {
                int v6 = arr_v[v + 2];
                int v7 = v6 & 0xFFFFF;
                if(v7 != v1) {
                    v2 = unsafe0.getInt(object0, ((long)v7));
                    v1 = v7;
                }
                v8 = 1 << (v6 >>> 20);
            }
            else {
                v8 = 0;
            }
            long v9 = (long)(v3 & 0xFFFFF);
            switch(v5) {
                case 0: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        double f = E0.c.f(v9, object0);
                        ((r)b00.a).getClass();
                        ((r)b00.a).H0(v4, Double.doubleToRawLongBits(f));
                    }
                    break;
                }
                case 1: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        float f1 = E0.c.g(v9, object0);
                        ((r)b00.a).getClass();
                        ((r)b00.a).F0(v4, Float.floatToRawIntBits(f1));
                    }
                    break;
                }
                case 2: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        b00.f(v4, unsafe0.getLong(object0, v9));
                    }
                    break;
                }
                case 3: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        long v11 = unsafe0.getLong(object0, v9);
                        ((r)b00.a).Q0(v4, v11);
                    }
                    break;
                }
                case 4: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        b00.e(v4, unsafe0.getInt(object0, v9));
                    }
                    break;
                }
                case 5: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        b00.c(v4, unsafe0.getLong(object0, v9));
                    }
                    break;
                }
                case 6: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        b00.b(v4, unsafe0.getInt(object0, v9));
                    }
                    break;
                }
                case 7: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        boolean z = E0.c.d(v9, object0);
                        ((r)b00.a).D0(v4, z);
                    }
                    break;
                }
                case 8: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        k0.Y(v4, unsafe0.getObject(object0, v9), b00);
                    }
                    break;
                }
                case 9: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        b00.g(v4, unsafe0.getObject(object0, v9), this.o(v10));
                    }
                    break;
                }
                case 10: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        b00.a(v4, ((k)unsafe0.getObject(object0, v9)));
                    }
                    break;
                }
                case 11: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        int v12 = unsafe0.getInt(object0, v9);
                        ((r)b00.a).O0(v4, v12);
                    }
                    break;
                }
                case 12: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        int v13 = unsafe0.getInt(object0, v9);
                        ((r)b00.a).J0(v4, v13);
                    }
                    break;
                }
                case 13: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        int v14 = unsafe0.getInt(object0, v9);
                        ((r)b00.a).F0(v4, v14);
                    }
                    break;
                }
                case 14: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        long v15 = unsafe0.getLong(object0, v9);
                        ((r)b00.a).H0(v4, v15);
                    }
                    break;
                }
                case 15: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        int v16 = unsafe0.getInt(object0, v9);
                        ((r)b00.a).O0(v4, v16 >> 0x1F ^ v16 << 1);
                    }
                    break;
                }
                case 16: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        long v17 = unsafe0.getLong(object0, v9);
                        ((r)b00.a).Q0(v4, v17 << 1 ^ v17 >> 0x3F);
                    }
                    break;
                }
                case 17: {
                    v10 = v;
                    if((v8 & v2) != 0) {
                        b00.d(v4, unsafe0.getObject(object0, v9), this.o(v10));
                    }
                    break;
                }
                case 18: {
                    v10 = v;
                    u0.B(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, false);
                    break;
                }
                case 19: {
                    v10 = v;
                    u0.F(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, false);
                    break;
                }
                case 20: {
                    v10 = v;
                    u0.I(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, false);
                    break;
                }
                case 21: {
                    v10 = v;
                    u0.Q(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, false);
                    break;
                }
                case 22: {
                    v10 = v;
                    u0.H(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, false);
                    break;
                }
                case 23: {
                    v10 = v;
                    u0.E(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, false);
                    break;
                }
                case 24: {
                    v10 = v;
                    u0.D(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, false);
                    break;
                }
                case 25: {
                    v10 = v;
                    u0.z(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, false);
                    break;
                }
                case 26: {
                    v10 = v;
                    u0.O(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00);
                    break;
                }
                case 27: {
                    v10 = v;
                    u0.J(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, this.o(v10));
                    break;
                }
                case 28: {
                    v10 = v;
                    u0.A(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00);
                    break;
                }
                case 29: {
                    v10 = v;
                    u0.P(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, false);
                    break;
                }
                case 30: {
                    v10 = v;
                    u0.C(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, false);
                    break;
                }
                case 0x1F: {
                    v10 = v;
                    u0.K(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, false);
                    break;
                }
                case 0x20: {
                    v10 = v;
                    u0.L(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, false);
                    break;
                }
                case 33: {
                    v10 = v;
                    u0.M(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, false);
                    break;
                }
                case 34: {
                    v10 = v;
                    u0.N(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, false);
                    break;
                }
                case 35: {
                    v10 = v;
                    u0.B(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, true);
                    break;
                }
                case 36: {
                    v10 = v;
                    u0.F(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, true);
                    break;
                }
                case 37: {
                    v10 = v;
                    u0.I(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, true);
                    break;
                }
                case 38: {
                    v10 = v;
                    u0.Q(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, true);
                    break;
                }
                case 39: {
                    v10 = v;
                    u0.H(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, true);
                    break;
                }
                case 40: {
                    v10 = v;
                    u0.E(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, true);
                    break;
                }
                case 41: {
                    v10 = v;
                    u0.D(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, true);
                    break;
                }
                case 42: {
                    v10 = v;
                    u0.z(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, true);
                    break;
                }
                case 43: {
                    v10 = v;
                    u0.P(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, true);
                    break;
                }
                case 44: {
                    v10 = v;
                    u0.C(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, true);
                    break;
                }
                case 45: {
                    v10 = v;
                    u0.K(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, true);
                    break;
                }
                case 46: {
                    v10 = v;
                    u0.L(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, true);
                    break;
                }
                case 0x2F: {
                    v10 = v;
                    u0.M(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, true);
                    break;
                }
                case 0x30: {
                    v10 = v;
                    u0.N(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, true);
                    break;
                }
                case 49: {
                    v10 = v;
                    u0.G(arr_v[v10], ((List)unsafe0.getObject(object0, v9)), b00, this.o(v10));
                    break;
                }
                case 50: {
                    v10 = v;
                    if(unsafe0.getObject(object0, v9) != null) {
                        Object object1 = this.n(v10);
                        this.n.getClass();
                        X.k(object1);
                        throw null;
                    }
                    break;
                }
                case 51: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        double f2 = (double)(((Double)E0.c.j(v9, object0)));
                        ((r)b00.a).getClass();
                        ((r)b00.a).H0(v4, Double.doubleToRawLongBits(f2));
                    }
                    break;
                }
                case 52: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        float f3 = (float)(((Float)E0.c.j(v9, object0)));
                        ((r)b00.a).getClass();
                        ((r)b00.a).F0(v4, Float.floatToRawIntBits(f3));
                    }
                    break;
                }
                case 53: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        b00.f(v4, k0.F(v9, object0));
                    }
                    break;
                }
                case 54: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        long v18 = k0.F(v9, object0);
                        ((r)b00.a).Q0(v4, v18);
                    }
                    break;
                }
                case 55: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        b00.e(v4, k0.E(v9, object0));
                    }
                    break;
                }
                case 56: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        b00.c(v4, k0.F(v9, object0));
                    }
                    break;
                }
                case 57: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        b00.b(v4, k0.E(v9, object0));
                    }
                    break;
                }
                case 58: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        boolean z1 = ((Boolean)E0.c.j(v9, object0)).booleanValue();
                        ((r)b00.a).D0(v4, z1);
                    }
                    break;
                }
                case 59: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        k0.Y(v4, unsafe0.getObject(object0, v9), b00);
                    }
                    break;
                }
                case 60: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        b00.g(v4, unsafe0.getObject(object0, v9), this.o(v10));
                    }
                    break;
                }
                case 61: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        b00.a(v4, ((k)unsafe0.getObject(object0, v9)));
                    }
                    break;
                }
                case 62: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        int v19 = k0.E(v9, object0);
                        ((r)b00.a).O0(v4, v19);
                    }
                    break;
                }
                case 0x3F: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        int v20 = k0.E(v9, object0);
                        ((r)b00.a).J0(v4, v20);
                    }
                    break;
                }
                case 0x40: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        int v21 = k0.E(v9, object0);
                        ((r)b00.a).F0(v4, v21);
                    }
                    break;
                }
                case 65: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        long v22 = k0.F(v9, object0);
                        ((r)b00.a).H0(v4, v22);
                    }
                    break;
                }
                case 66: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        int v23 = k0.E(v9, object0);
                        ((r)b00.a).O0(v4, v23 >> 0x1F ^ v23 << 1);
                    }
                    break;
                }
                case 67: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        long v24 = k0.F(v9, object0);
                        ((r)b00.a).Q0(v4, v24 << 1 ^ v24 >> 0x3F);
                    }
                    break;
                }
                case 68: {
                    v10 = v;
                    if(this.t(v4, v10, object0)) {
                        b00.d(v4, unsafe0.getObject(object0, v9), this.o(v10));
                    }
                    break;
                }
                default: {
                    v10 = v;
                }
            }
        }
        this.m.getClass();
        ((G)object0).unknownFields.g(b00);
    }

    public static void Y(int v, Object object0, b0 b00) {
        if(object0 instanceof String) {
            ((r)b00.a).M0(v, ((String)object0));
            return;
        }
        b00.a(v, ((k)object0));
    }

    @Override  // com.google.protobuf.t0
    public final boolean a(Object object0) {
        int v = 0;
        int v1 = 0xFFFFF;
        int v2 = 0;
        while(true) {
            boolean z = true;
            if(v >= this.i) {
                break;
            }
            int v3 = this.h[v];
            int v4 = this.a[v3];
            int v5 = this.W(v3);
            int v6 = this.a[v3 + 2];
            int v7 = v6 & 0xFFFFF;
            int v8 = 1 << (v6 >>> 20);
            if(v7 != v1) {
                if(v7 != 0xFFFFF) {
                    v2 = k0.p.getInt(object0, ((long)v7));
                }
                v1 = v7;
            }
            if((0x10000000 & v5) == 0 || (v1 == 0xFFFFF ? this.r(v3, object0) : (v2 & v8) != 0)) {
                switch((v5 & 0xFF00000) >>> 20) {
                    case 9: 
                    case 17: {
                        if(v1 == 0xFFFFF) {
                            z = this.r(v3, object0);
                        }
                        else if((v8 & v2) == 0) {
                            z = false;
                        }
                        if(!z || this.o(v3).a(E0.c.j(((long)(v5 & 0xFFFFF)), object0))) {
                            break;
                        }
                        return false;
                    }
                    case 27: 
                    case 49: {
                        List list0 = (List)E0.c.j(((long)(v5 & 0xFFFFF)), object0);
                        if(!list0.isEmpty()) {
                            t0 t00 = this.o(v3);
                            for(int v9 = 0; v9 < list0.size(); ++v9) {
                                if(!t00.a(list0.get(v9))) {
                                    return false;
                                }
                            }
                        }
                        break;
                    }
                    case 50: {
                        Object object1 = E0.c.j(((long)(v5 & 0xFFFFF)), object0);
                        this.n.getClass();
                        if(!((c0)object1).isEmpty()) {
                            X.k(this.n(v3));
                            throw null;
                        }
                        break;
                    }
                    case 60: 
                    case 68: {
                        if(this.t(v4, v3, object0) && !this.o(v3).a(E0.c.j(((long)(v5 & 0xFFFFF)), object0))) {
                            return false;
                        }
                    }
                }
                ++v;
                continue;
            }
            return false;
        }
        return true;
    }

    @Override  // com.google.protobuf.t0
    public final void b(Object object0, Object object1) {
        k0.k(object0);
        object1.getClass();
        for(int v = 0; true; v += 3) {
            int[] arr_v = this.a;
            if(v >= arr_v.length) {
                break;
            }
            int v1 = this.W(v);
            long v2 = (long)(0xFFFFF & v1);
            int v3 = arr_v[v];
            switch((v1 & 0xFF00000) >>> 20) {
                case 0: {
                    if(this.r(v, object1)) {
                        double f = E0.c.f(v2, object1);
                        E0.c.n(object0, v2, f);
                        this.Q(v, object0);
                    }
                    break;
                }
                case 1: {
                    if(this.r(v, object1)) {
                        float f1 = E0.c.g(v2, object1);
                        E0.c.o(object0, v2, f1);
                        this.Q(v, object0);
                    }
                    break;
                }
                case 2: {
                    if(this.r(v, object1)) {
                        E0.m(object0, v2, E0.c.i(v2, object1));
                        this.Q(v, object0);
                    }
                    break;
                }
                case 3: {
                    if(this.r(v, object1)) {
                        E0.m(object0, v2, E0.c.i(v2, object1));
                        this.Q(v, object0);
                    }
                    break;
                }
                case 4: {
                    if(this.r(v, object1)) {
                        E0.l(v2, object0, E0.c.h(v2, object1));
                        this.Q(v, object0);
                    }
                    break;
                }
                case 5: {
                    if(this.r(v, object1)) {
                        E0.m(object0, v2, E0.c.i(v2, object1));
                        this.Q(v, object0);
                    }
                    break;
                }
                case 6: {
                    if(this.r(v, object1)) {
                        E0.l(v2, object0, E0.c.h(v2, object1));
                        this.Q(v, object0);
                    }
                    break;
                }
                case 7: {
                    if(this.r(v, object1)) {
                        boolean z = E0.c.d(v2, object1);
                        E0.c.l(v2, object0, z);
                        this.Q(v, object0);
                    }
                    break;
                }
                case 8: {
                    if(this.r(v, object1)) {
                        E0.n(v2, object0, E0.c.j(v2, object1));
                        this.Q(v, object0);
                    }
                    break;
                }
                case 9: {
                    this.x(object0, object1, v);
                    break;
                }
                case 10: {
                    if(this.r(v, object1)) {
                        E0.n(v2, object0, E0.c.j(v2, object1));
                        this.Q(v, object0);
                    }
                    break;
                }
                case 11: {
                    if(this.r(v, object1)) {
                        E0.l(v2, object0, E0.c.h(v2, object1));
                        this.Q(v, object0);
                    }
                    break;
                }
                case 12: {
                    if(this.r(v, object1)) {
                        E0.l(v2, object0, E0.c.h(v2, object1));
                        this.Q(v, object0);
                    }
                    break;
                }
                case 13: {
                    if(this.r(v, object1)) {
                        E0.l(v2, object0, E0.c.h(v2, object1));
                        this.Q(v, object0);
                    }
                    break;
                }
                case 14: {
                    if(this.r(v, object1)) {
                        E0.m(object0, v2, E0.c.i(v2, object1));
                        this.Q(v, object0);
                    }
                    break;
                }
                case 15: {
                    if(this.r(v, object1)) {
                        E0.l(v2, object0, E0.c.h(v2, object1));
                        this.Q(v, object0);
                    }
                    break;
                }
                case 16: {
                    if(this.r(v, object1)) {
                        E0.m(object0, v2, E0.c.i(v2, object1));
                        this.Q(v, object0);
                    }
                    break;
                }
                case 17: {
                    this.x(object0, object1, v);
                    break;
                }
                case 18: 
                case 19: 
                case 20: 
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 26: 
                case 27: 
                case 28: 
                case 29: 
                case 30: 
                case 0x1F: 
                case 0x20: 
                case 33: 
                case 34: 
                case 35: 
                case 36: 
                case 37: 
                case 38: 
                case 39: 
                case 40: 
                case 41: 
                case 42: 
                case 43: 
                case 44: 
                case 45: 
                case 46: 
                case 0x2F: 
                case 0x30: 
                case 49: {
                    this.l.b(v2, object0, object1);
                    break;
                }
                case 50: {
                    Object object2 = E0.c.j(v2, object0);
                    Object object3 = E0.c.j(v2, object1);
                    this.n.getClass();
                    E0.n(v2, object0, d0.b(object2, object3));
                    break;
                }
                case 51: 
                case 52: 
                case 53: 
                case 54: 
                case 55: 
                case 56: 
                case 57: 
                case 58: 
                case 59: {
                    if(this.t(v3, v, object1)) {
                        E0.n(v2, object0, E0.c.j(v2, object1));
                        this.R(v3, v, object0);
                    }
                    break;
                }
                case 60: {
                    this.y(object0, object1, v);
                    break;
                }
                case 61: 
                case 62: 
                case 0x3F: 
                case 0x40: 
                case 65: 
                case 66: 
                case 67: {
                    if(this.t(v3, v, object1)) {
                        E0.n(v2, object0, E0.c.j(v2, object1));
                        this.R(v3, v, object0);
                    }
                    break;
                }
                case 68: {
                    this.y(object0, object1, v);
                }
            }
        }
        u0.x(this.m, object0, object1);
    }

    @Override  // com.google.protobuf.t0
    public final void c(Object object0) {
        if(!k0.s(object0)) {
            return;
        }
        if(object0 instanceof G) {
            ((G)object0).clearMemoizedSerializedSize();
            ((G)object0).clearMemoizedHashCode();
            ((G)object0).markImmutable();
        }
        int[] arr_v = this.a;
        for(int v = 0; v < arr_v.length; v += 3) {
            int v1 = this.W(v);
            long v2 = (long)(0xFFFFF & v1);
            switch((v1 & 0xFF00000) >>> 20) {
                case 9: 
                case 17: {
                    if(this.r(v, object0)) {
                        this.o(v).c(k0.p.getObject(object0, v2));
                    }
                    break;
                }
                case 18: 
                case 19: 
                case 20: 
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 26: 
                case 27: 
                case 28: 
                case 29: 
                case 30: 
                case 0x1F: 
                case 0x20: 
                case 33: 
                case 34: 
                case 35: 
                case 36: 
                case 37: 
                case 38: 
                case 39: 
                case 40: 
                case 41: 
                case 42: 
                case 43: 
                case 44: 
                case 45: 
                case 46: 
                case 0x2F: 
                case 0x30: 
                case 49: {
                    this.l.a(v2, object0);
                    break;
                }
                case 50: {
                    Unsafe unsafe0 = k0.p;
                    Object object1 = unsafe0.getObject(object0, v2);
                    if(object1 != null) {
                        this.n.getClass();
                        ((c0)object1).i = false;
                        unsafe0.putObject(object0, v2, object1);
                    }
                    break;
                }
                case 60: 
                case 68: {
                    if(this.t(arr_v[v], v, object0)) {
                        this.o(v).c(k0.p.getObject(object0, v2));
                    }
                }
            }
        }
        this.m.getClass();
        ((G)object0).unknownFields.e = false;
    }

    // 去混淆评级： 低(20)
    @Override  // com.google.protobuf.t0
    public final int d(G g0) {
        return this.g ? this.q(g0) : this.p(g0);
    }

    @Override  // com.google.protobuf.t0
    public final void e(Object object0, b0 b00) {
        b00.getClass();
        if(this.g) {
            int[] arr_v = this.a;
            for(int v = 0; v < arr_v.length; v += 3) {
                int v1 = this.W(v);
                int v2 = arr_v[v];
                r r0 = (r)b00.a;
                switch((v1 & 0xFF00000) >>> 20) {
                    case 0: {
                        if(this.r(v, object0)) {
                            double f = E0.c.f(((long)(v1 & 0xFFFFF)), object0);
                            r0.getClass();
                            r0.H0(v2, Double.doubleToRawLongBits(f));
                        }
                        break;
                    }
                    case 1: {
                        if(this.r(v, object0)) {
                            float f1 = E0.c.g(((long)(v1 & 0xFFFFF)), object0);
                            r0.getClass();
                            r0.F0(v2, Float.floatToRawIntBits(f1));
                        }
                        break;
                    }
                    case 2: {
                        if(this.r(v, object0)) {
                            b00.f(v2, E0.c.i(((long)(v1 & 0xFFFFF)), object0));
                        }
                        break;
                    }
                    case 3: {
                        if(this.r(v, object0)) {
                            r0.Q0(v2, E0.c.i(((long)(v1 & 0xFFFFF)), object0));
                        }
                        break;
                    }
                    case 4: {
                        if(this.r(v, object0)) {
                            b00.e(v2, E0.c.h(((long)(v1 & 0xFFFFF)), object0));
                        }
                        break;
                    }
                    case 5: {
                        if(this.r(v, object0)) {
                            b00.c(v2, E0.c.i(((long)(v1 & 0xFFFFF)), object0));
                        }
                        break;
                    }
                    case 6: {
                        if(this.r(v, object0)) {
                            b00.b(v2, E0.c.h(((long)(v1 & 0xFFFFF)), object0));
                        }
                        break;
                    }
                    case 7: {
                        if(this.r(v, object0)) {
                            r0.D0(v2, E0.c.d(((long)(v1 & 0xFFFFF)), object0));
                        }
                        break;
                    }
                    case 8: {
                        if(this.r(v, object0)) {
                            k0.Y(v2, E0.c.j(((long)(v1 & 0xFFFFF)), object0), b00);
                        }
                        break;
                    }
                    case 9: {
                        if(this.r(v, object0)) {
                            b00.g(v2, E0.c.j(((long)(v1 & 0xFFFFF)), object0), this.o(v));
                        }
                        break;
                    }
                    case 10: {
                        if(this.r(v, object0)) {
                            b00.a(v2, ((k)E0.c.j(((long)(v1 & 0xFFFFF)), object0)));
                        }
                        break;
                    }
                    case 11: {
                        if(this.r(v, object0)) {
                            r0.O0(v2, E0.c.h(((long)(v1 & 0xFFFFF)), object0));
                        }
                        break;
                    }
                    case 12: {
                        if(this.r(v, object0)) {
                            r0.J0(v2, E0.c.h(((long)(v1 & 0xFFFFF)), object0));
                        }
                        break;
                    }
                    case 13: {
                        if(this.r(v, object0)) {
                            r0.F0(v2, E0.c.h(((long)(v1 & 0xFFFFF)), object0));
                        }
                        break;
                    }
                    case 14: {
                        if(this.r(v, object0)) {
                            r0.H0(v2, E0.c.i(((long)(v1 & 0xFFFFF)), object0));
                        }
                        break;
                    }
                    case 15: {
                        if(this.r(v, object0)) {
                            int v3 = E0.c.h(((long)(v1 & 0xFFFFF)), object0);
                            r0.O0(v2, v3 >> 0x1F ^ v3 << 1);
                        }
                        break;
                    }
                    case 16: {
                        if(this.r(v, object0)) {
                            long v4 = E0.c.i(((long)(v1 & 0xFFFFF)), object0);
                            r0.Q0(v2, v4 >> 0x3F ^ v4 << 1);
                        }
                        break;
                    }
                    case 17: {
                        if(this.r(v, object0)) {
                            b00.d(v2, E0.c.j(((long)(v1 & 0xFFFFF)), object0), this.o(v));
                        }
                        break;
                    }
                    case 18: {
                        u0.B(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, false);
                        break;
                    }
                    case 19: {
                        u0.F(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, false);
                        break;
                    }
                    case 20: {
                        u0.I(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, false);
                        break;
                    }
                    case 21: {
                        u0.Q(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, false);
                        break;
                    }
                    case 22: {
                        u0.H(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, false);
                        break;
                    }
                    case 23: {
                        u0.E(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, false);
                        break;
                    }
                    case 24: {
                        u0.D(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, false);
                        break;
                    }
                    case 25: {
                        u0.z(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, false);
                        break;
                    }
                    case 26: {
                        u0.O(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00);
                        break;
                    }
                    case 27: {
                        u0.J(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, this.o(v));
                        break;
                    }
                    case 28: {
                        u0.A(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00);
                        break;
                    }
                    case 29: {
                        u0.P(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, false);
                        break;
                    }
                    case 30: {
                        u0.C(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, false);
                        break;
                    }
                    case 0x1F: {
                        u0.K(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, false);
                        break;
                    }
                    case 0x20: {
                        u0.L(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, false);
                        break;
                    }
                    case 33: {
                        u0.M(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, false);
                        break;
                    }
                    case 34: {
                        u0.N(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, false);
                        break;
                    }
                    case 35: {
                        u0.B(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, true);
                        break;
                    }
                    case 36: {
                        u0.F(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, true);
                        break;
                    }
                    case 37: {
                        u0.I(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, true);
                        break;
                    }
                    case 38: {
                        u0.Q(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, true);
                        break;
                    }
                    case 39: {
                        u0.H(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, true);
                        break;
                    }
                    case 40: {
                        u0.E(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, true);
                        break;
                    }
                    case 41: {
                        u0.D(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, true);
                        break;
                    }
                    case 42: {
                        u0.z(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, true);
                        break;
                    }
                    case 43: {
                        u0.P(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, true);
                        break;
                    }
                    case 44: {
                        u0.C(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, true);
                        break;
                    }
                    case 45: {
                        u0.K(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, true);
                        break;
                    }
                    case 46: {
                        u0.L(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, true);
                        break;
                    }
                    case 0x2F: {
                        u0.M(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, true);
                        break;
                    }
                    case 0x30: {
                        u0.N(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, true);
                        break;
                    }
                    case 49: {
                        u0.G(arr_v[v], ((List)E0.c.j(((long)(v1 & 0xFFFFF)), object0)), b00, this.o(v));
                        break;
                    }
                    case 50: {
                        if(E0.c.j(((long)(v1 & 0xFFFFF)), object0) != null) {
                            Object object1 = this.n(v);
                            this.n.getClass();
                            X.k(object1);
                            throw null;
                        }
                        break;
                    }
                    case 51: {
                        if(this.t(v2, v, object0)) {
                            double f2 = (double)(((Double)E0.c.j(((long)(v1 & 0xFFFFF)), object0)));
                            r0.getClass();
                            r0.H0(v2, Double.doubleToRawLongBits(f2));
                        }
                        break;
                    }
                    case 52: {
                        if(this.t(v2, v, object0)) {
                            float f3 = (float)(((Float)E0.c.j(((long)(v1 & 0xFFFFF)), object0)));
                            r0.getClass();
                            r0.F0(v2, Float.floatToRawIntBits(f3));
                        }
                        break;
                    }
                    case 53: {
                        if(this.t(v2, v, object0)) {
                            b00.f(v2, k0.F(v1 & 0xFFFFF, object0));
                        }
                        break;
                    }
                    case 54: {
                        if(this.t(v2, v, object0)) {
                            r0.Q0(v2, k0.F(v1 & 0xFFFFF, object0));
                        }
                        break;
                    }
                    case 55: {
                        if(this.t(v2, v, object0)) {
                            b00.e(v2, k0.E(v1 & 0xFFFFF, object0));
                        }
                        break;
                    }
                    case 56: {
                        if(this.t(v2, v, object0)) {
                            b00.c(v2, k0.F(v1 & 0xFFFFF, object0));
                        }
                        break;
                    }
                    case 57: {
                        if(this.t(v2, v, object0)) {
                            b00.b(v2, k0.E(v1 & 0xFFFFF, object0));
                        }
                        break;
                    }
                    case 58: {
                        if(this.t(v2, v, object0)) {
                            r0.D0(v2, ((Boolean)E0.c.j(((long)(v1 & 0xFFFFF)), object0)).booleanValue());
                        }
                        break;
                    }
                    case 59: {
                        if(this.t(v2, v, object0)) {
                            k0.Y(v2, E0.c.j(((long)(v1 & 0xFFFFF)), object0), b00);
                        }
                        break;
                    }
                    case 60: {
                        if(this.t(v2, v, object0)) {
                            b00.g(v2, E0.c.j(((long)(v1 & 0xFFFFF)), object0), this.o(v));
                        }
                        break;
                    }
                    case 61: {
                        if(this.t(v2, v, object0)) {
                            b00.a(v2, ((k)E0.c.j(((long)(v1 & 0xFFFFF)), object0)));
                        }
                        break;
                    }
                    case 62: {
                        if(this.t(v2, v, object0)) {
                            r0.O0(v2, k0.E(v1 & 0xFFFFF, object0));
                        }
                        break;
                    }
                    case 0x3F: {
                        if(this.t(v2, v, object0)) {
                            r0.J0(v2, k0.E(v1 & 0xFFFFF, object0));
                        }
                        break;
                    }
                    case 0x40: {
                        if(this.t(v2, v, object0)) {
                            r0.F0(v2, k0.E(v1 & 0xFFFFF, object0));
                        }
                        break;
                    }
                    case 65: {
                        if(this.t(v2, v, object0)) {
                            r0.H0(v2, k0.F(v1 & 0xFFFFF, object0));
                        }
                        break;
                    }
                    case 66: {
                        if(this.t(v2, v, object0)) {
                            int v5 = k0.E(v1 & 0xFFFFF, object0);
                            r0.O0(v2, v5 >> 0x1F ^ v5 << 1);
                        }
                        break;
                    }
                    case 67: {
                        if(this.t(v2, v, object0)) {
                            long v6 = k0.F(v1 & 0xFFFFF, object0);
                            r0.Q0(v2, v6 >> 0x3F ^ v6 << 1);
                        }
                        break;
                    }
                    case 68: {
                        if(this.t(v2, v, object0)) {
                            b00.d(v2, E0.c.j(((long)(v1 & 0xFFFFF)), object0), this.o(v));
                        }
                    }
                }
            }
            this.m.getClass();
            ((G)object0).unknownFields.g(b00);
            return;
        }
        this.X(object0, b00);
    }

    @Override  // com.google.protobuf.t0
    public final boolean f(G g0, G g1) {
        int[] arr_v = this.a;
        int v = 0;
        while(true) {
            boolean z = true;
            if(v >= arr_v.length) {
                break;
            }
            int v1 = this.W(v);
            long v2 = (long)(v1 & 0xFFFFF);
            switch((v1 & 0xFF00000) >>> 20) {
                case 0: {
                    if(!this.j(g0, g1, v) || Double.doubleToLongBits(E0.c.f(v2, g0)) != Double.doubleToLongBits(E0.c.f(v2, g1))) {
                        z = false;
                    }
                    break;
                }
                case 1: {
                    if(!this.j(g0, g1, v) || Float.floatToIntBits(E0.c.g(v2, g0)) != Float.floatToIntBits(E0.c.g(v2, g1))) {
                        z = false;
                    }
                    break;
                }
                case 2: {
                    if(!this.j(g0, g1, v) || E0.c.i(v2, g0) != E0.c.i(v2, g1)) {
                        z = false;
                    }
                    break;
                }
                case 3: {
                    if(!this.j(g0, g1, v) || E0.c.i(v2, g0) != E0.c.i(v2, g1)) {
                        z = false;
                    }
                    break;
                }
                case 4: {
                    if(!this.j(g0, g1, v) || E0.c.h(v2, g0) != E0.c.h(v2, g1)) {
                        z = false;
                    }
                    break;
                }
                case 5: {
                    if(!this.j(g0, g1, v) || E0.c.i(v2, g0) != E0.c.i(v2, g1)) {
                        z = false;
                    }
                    break;
                }
                case 6: {
                    if(!this.j(g0, g1, v) || E0.c.h(v2, g0) != E0.c.h(v2, g1)) {
                        z = false;
                    }
                    break;
                }
                case 7: {
                    if(!this.j(g0, g1, v) || E0.c.d(v2, g0) != E0.c.d(v2, g1)) {
                        z = false;
                    }
                    break;
                }
                case 8: {
                    if(!this.j(g0, g1, v) || !u0.y(E0.c.j(v2, g0), E0.c.j(v2, g1))) {
                        z = false;
                    }
                    break;
                }
                case 9: {
                    if(!this.j(g0, g1, v) || !u0.y(E0.c.j(v2, g0), E0.c.j(v2, g1))) {
                        z = false;
                    }
                    break;
                }
                case 10: {
                    if(!this.j(g0, g1, v) || !u0.y(E0.c.j(v2, g0), E0.c.j(v2, g1))) {
                        z = false;
                    }
                    break;
                }
                case 11: {
                    if(!this.j(g0, g1, v) || E0.c.h(v2, g0) != E0.c.h(v2, g1)) {
                        z = false;
                    }
                    break;
                }
                case 12: {
                    if(!this.j(g0, g1, v) || E0.c.h(v2, g0) != E0.c.h(v2, g1)) {
                        z = false;
                    }
                    break;
                }
                case 13: {
                    if(!this.j(g0, g1, v) || E0.c.h(v2, g0) != E0.c.h(v2, g1)) {
                        z = false;
                    }
                    break;
                }
                case 14: {
                    if(!this.j(g0, g1, v) || E0.c.i(v2, g0) != E0.c.i(v2, g1)) {
                        z = false;
                    }
                    break;
                }
                case 15: {
                    if(!this.j(g0, g1, v) || E0.c.h(v2, g0) != E0.c.h(v2, g1)) {
                        z = false;
                    }
                    break;
                }
                case 16: {
                    if(!this.j(g0, g1, v) || E0.c.i(v2, g0) != E0.c.i(v2, g1)) {
                        z = false;
                    }
                    break;
                }
                case 17: {
                    if(!this.j(g0, g1, v) || !u0.y(E0.c.j(v2, g0), E0.c.j(v2, g1))) {
                        z = false;
                    }
                    break;
                }
                case 18: 
                case 19: 
                case 20: 
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 26: 
                case 27: 
                case 28: 
                case 29: 
                case 30: 
                case 0x1F: 
                case 0x20: 
                case 33: 
                case 34: 
                case 35: 
                case 36: 
                case 37: 
                case 38: 
                case 39: 
                case 40: 
                case 41: 
                case 42: 
                case 43: 
                case 44: 
                case 45: 
                case 46: 
                case 0x2F: 
                case 0x30: 
                case 49: {
                    z = u0.y(E0.c.j(v2, g0), E0.c.j(v2, g1));
                    break;
                }
                case 50: {
                    z = u0.y(E0.c.j(v2, g0), E0.c.j(v2, g1));
                    break;
                }
                case 51: 
                case 52: 
                case 53: 
                case 54: 
                case 55: 
                case 56: 
                case 57: 
                case 58: 
                case 59: 
                case 60: 
                case 61: 
                case 62: 
                case 0x3F: 
                case 0x40: 
                case 65: 
                case 66: 
                case 67: 
                case 68: {
                    long v3 = (long)(arr_v[v + 2] & 0xFFFFF);
                    if(E0.c.h(v3, g0) != E0.c.h(v3, g1) || !u0.y(E0.c.j(v2, g0), E0.c.j(v2, g1))) {
                        z = false;
                    }
                }
            }
            if(z) {
                v += 3;
                continue;
            }
            return false;
        }
        this.m.getClass();
        return g0.unknownFields.equals(g1.unknownFields);
    }

    @Override  // com.google.protobuf.t0
    public final void g(Object object0, byte[] arr_b, int v, int v1, f f0) {
        if(this.g) {
            this.J(object0, arr_b, v, v1, f0);
            return;
        }
        this.I(object0, arr_b, v, v1, 0, f0);
    }

    @Override  // com.google.protobuf.t0
    public final int h(G g0) {
        int v8;
        int v7;
        int[] arr_v = this.a;
        int v1 = 0;
        for(int v = 0; v < arr_v.length; v += 3) {
            int v2 = this.W(v);
            int v3 = arr_v[v];
            long v4 = (long)(0xFFFFF & v2);
            int v5 = 0x4D5;
            int v6 = 37;
            switch((v2 & 0xFF00000) >>> 20) {
                case 0: {
                    v7 = v1 * 53;
                    v8 = P.b(Double.doubleToLongBits(E0.c.f(v4, g0)));
                    v1 = v8 + v7;
                    break;
                }
                case 1: {
                    v7 = v1 * 53;
                    v8 = Float.floatToIntBits(E0.c.g(v4, g0));
                    v1 = v8 + v7;
                    break;
                }
                case 2: {
                    v7 = v1 * 53;
                    v8 = P.b(E0.c.i(v4, g0));
                    v1 = v8 + v7;
                    break;
                }
                case 3: {
                    v7 = v1 * 53;
                    v8 = P.b(E0.c.i(v4, g0));
                    v1 = v8 + v7;
                    break;
                }
                case 4: {
                    v1 = E0.c.h(v4, g0) + v1 * 53;
                    break;
                }
                case 5: {
                    v1 = P.b(E0.c.i(v4, g0)) + v1 * 53;
                    break;
                }
                case 6: {
                    v1 = E0.c.h(v4, g0) + v1 * 53;
                    break;
                }
                case 7: {
                    if(E0.c.d(v4, g0)) {
                        v5 = 0x4CF;
                    }
                    v1 = v5 + v1 * 53;
                    break;
                }
                case 8: {
                    v1 = ((String)E0.c.j(v4, g0)).hashCode() + v1 * 53;
                    break;
                }
                case 9: {
                    Object object0 = E0.c.j(v4, g0);
                    if(object0 != null) {
                        v6 = object0.hashCode();
                    }
                    v1 = v1 * 53 + v6;
                    break;
                }
                case 10: {
                    v1 = E0.c.j(v4, g0).hashCode() + v1 * 53;
                    break;
                }
                case 11: {
                    v1 = E0.c.h(v4, g0) + v1 * 53;
                    break;
                }
                case 12: {
                    v1 = E0.c.h(v4, g0) + v1 * 53;
                    break;
                }
                case 13: {
                    v1 = E0.c.h(v4, g0) + v1 * 53;
                    break;
                }
                case 14: {
                    v1 = P.b(E0.c.i(v4, g0)) + v1 * 53;
                    break;
                }
                case 15: {
                    v1 = E0.c.h(v4, g0) + v1 * 53;
                    break;
                }
                case 16: {
                    v1 = P.b(E0.c.i(v4, g0)) + v1 * 53;
                    break;
                }
                case 17: {
                    Object object1 = E0.c.j(v4, g0);
                    if(object1 != null) {
                        v6 = object1.hashCode();
                    }
                    v1 = v1 * 53 + v6;
                    break;
                }
                case 18: 
                case 19: 
                case 20: 
                case 21: 
                case 22: 
                case 23: 
                case 24: 
                case 25: 
                case 26: 
                case 27: 
                case 28: 
                case 29: 
                case 30: 
                case 0x1F: 
                case 0x20: 
                case 33: 
                case 34: 
                case 35: 
                case 36: 
                case 37: 
                case 38: 
                case 39: 
                case 40: 
                case 41: 
                case 42: 
                case 43: 
                case 44: 
                case 45: 
                case 46: 
                case 0x2F: 
                case 0x30: 
                case 49: {
                    v1 = E0.c.j(v4, g0).hashCode() + v1 * 53;
                    break;
                }
                case 50: {
                    v1 = E0.c.j(v4, g0).hashCode() + v1 * 53;
                    break;
                }
                case 51: {
                    if(this.t(v3, v, g0)) {
                        v1 = P.b(Double.doubleToLongBits(((double)(((Double)E0.c.j(v4, g0)))))) + v1 * 53;
                    }
                    break;
                }
                case 52: {
                    if(this.t(v3, v, g0)) {
                        v1 = Float.floatToIntBits(((float)(((Float)E0.c.j(v4, g0))))) + v1 * 53;
                    }
                    break;
                }
                case 53: {
                    if(this.t(v3, v, g0)) {
                        v1 = P.b(k0.F(v4, g0)) + v1 * 53;
                    }
                    break;
                }
                case 54: {
                    if(this.t(v3, v, g0)) {
                        v1 = P.b(k0.F(v4, g0)) + v1 * 53;
                    }
                    break;
                }
                case 55: {
                    if(this.t(v3, v, g0)) {
                        v1 = k0.E(v4, g0) + v1 * 53;
                    }
                    break;
                }
                case 56: {
                    if(this.t(v3, v, g0)) {
                        v1 = P.b(k0.F(v4, g0)) + v1 * 53;
                    }
                    break;
                }
                case 57: {
                    if(this.t(v3, v, g0)) {
                        v1 = k0.E(v4, g0) + v1 * 53;
                    }
                    break;
                }
                case 58: {
                    if(this.t(v3, v, g0)) {
                        if(((Boolean)E0.c.j(v4, g0)).booleanValue()) {
                            v5 = 0x4CF;
                        }
                        v1 = v5 + v1 * 53;
                    }
                    break;
                }
                case 59: {
                    if(this.t(v3, v, g0)) {
                        v1 = ((String)E0.c.j(v4, g0)).hashCode() + v1 * 53;
                    }
                    break;
                }
                case 60: {
                    if(this.t(v3, v, g0)) {
                        v1 = E0.c.j(v4, g0).hashCode() + v1 * 53;
                    }
                    break;
                }
                case 61: {
                    if(this.t(v3, v, g0)) {
                        v1 = E0.c.j(v4, g0).hashCode() + v1 * 53;
                    }
                    break;
                }
                case 62: {
                    if(this.t(v3, v, g0)) {
                        v1 = k0.E(v4, g0) + v1 * 53;
                    }
                    break;
                }
                case 0x3F: {
                    if(this.t(v3, v, g0)) {
                        v1 = k0.E(v4, g0) + v1 * 53;
                    }
                    break;
                }
                case 0x40: {
                    if(this.t(v3, v, g0)) {
                        v1 = k0.E(v4, g0) + v1 * 53;
                    }
                    break;
                }
                case 65: {
                    if(this.t(v3, v, g0)) {
                        v1 = P.b(k0.F(v4, g0)) + v1 * 53;
                    }
                    break;
                }
                case 66: {
                    if(this.t(v3, v, g0)) {
                        v1 = k0.E(v4, g0) + v1 * 53;
                    }
                    break;
                }
                case 67: {
                    if(this.t(v3, v, g0)) {
                        v1 = P.b(k0.F(v4, g0)) + v1 * 53;
                    }
                    break;
                }
                case 68: {
                    if(this.t(v3, v, g0)) {
                        v1 = E0.c.j(v4, g0).hashCode() + v1 * 53;
                    }
                }
            }
        }
        this.m.getClass();
        return g0.unknownFields.hashCode() + v1 * 53;
    }

    @Override  // com.google.protobuf.t0
    public final void i(Object object0, androidx.datastore.preferences.protobuf.k k0, v v0) {
        v0.getClass();
        k0.k(object0);
        this.v(this.m, object0, k0, v0);
    }

    public final boolean j(G g0, G g1, int v) {
        return this.r(v, g0) == this.r(v, g1);
    }

    public static void k(Object object0) {
        if(!k0.s(object0)) {
            throw new IllegalArgumentException("Mutating immutable message: " + object0);
        }
    }

    public final void l(Object object0, Object object1, int v) {
        int v1 = this.a[v];
        int v2 = this.W(v);
        if(E0.c.j(((long)(v2 & 0xFFFFF)), object0) == null) {
            return;
        }
        this.m(v);
    }

    public final void m(int v) {
        if(this.b[v / 3 * 2 + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final Object n(int v) {
        return this.b[v / 3 * 2];
    }

    @Override  // com.google.protobuf.t0
    public final Object newInstance() {
        this.k.getClass();
        return ((G)this.e).newMutableInstance();
    }

    public final t0 o(int v) {
        int v1 = v / 3 * 2;
        Object[] arr_object = this.b;
        t0 t00 = (t0)arr_object[v1];
        if(t00 != null) {
            return t00;
        }
        t0 t01 = q0.c.a(((Class)arr_object[v1 + 1]));
        arr_object[v1] = t01;
        return t01;
    }

    public final int p(G g0) {
        int v36;
        int v16;
        int v15;
        int v14;
        int v13;
        int v12;
        int v11;
        int v9;
        Unsafe unsafe0 = k0.p;
        int v1 = 0;
        int v2 = 0xFFFFF;
        int v3 = 0;
        for(int v = 0; true; v += 3) {
            int[] arr_v = this.a;
            if(v >= arr_v.length) {
                break;
            }
            int v4 = this.W(v);
            int v5 = arr_v[v];
            int v6 = (v4 & 0xFF00000) >>> 20;
            if(v6 <= 17) {
                int v7 = arr_v[v + 2];
                int v8 = v7 & 0xFFFFF;
                v9 = 1 << (v7 >>> 20);
                if(v8 != v2) {
                    v3 = unsafe0.getInt(g0, ((long)v8));
                    v2 = v8;
                }
            }
            else {
                v9 = 0;
            }
            long v10 = (long)(v4 & 0xFFFFF);
            switch(v6) {
                case 0: {
                    if((v3 & v9) != 0) {
                        v1 = X.f(v5, 8, v1);
                    }
                    break;
                }
                case 1: {
                    if((v3 & v9) != 0) {
                        v1 = X.f(v5, 4, v1);
                    }
                    break;
                }
                case 2: {
                    if((v3 & v9) != 0) {
                        v11 = r.x0(v5);
                        v12 = r.A0(unsafe0.getLong(g0, v10));
                        v15 = v12 + v11;
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 3: {
                    if((v3 & v9) != 0) {
                        v11 = r.x0(v5);
                        v12 = r.A0(unsafe0.getLong(g0, v10));
                        v15 = v12 + v11;
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 4: {
                    if((v3 & v9) != 0) {
                        v13 = r.x0(v5);
                        v14 = r.v0(unsafe0.getInt(g0, v10));
                        v15 = v14 + v13;
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 5: {
                    if((v3 & v9) != 0) {
                        v15 = r.t0(v5);
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 6: {
                    if((v3 & v9) != 0) {
                        v15 = r.s0(v5);
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 7: {
                    if((v3 & v9) != 0) {
                        v1 = X.f(v5, 1, v1);
                    }
                    break;
                }
                case 8: {
                    if((v3 & v9) != 0) {
                        Object object0 = unsafe0.getObject(g0, v10);
                        v16 = object0 instanceof k ? r.q0(v5, ((k)object0)) : r.w0(((String)object0)) + r.x0(v5);
                        v1 = v16 + v1;
                        break;
                    }
                    break;
                }
                case 9: {
                    if((v3 & v9) != 0) {
                        int v17 = ((c)(((h0)unsafe0.getObject(g0, v10)))).getSerializedSize(this.o(v));
                        v1 = X.g(v17, v17, r.x0(v5), v1);
                    }
                    break;
                }
                case 10: {
                    if((v3 & v9) != 0) {
                        v15 = r.q0(v5, ((k)unsafe0.getObject(g0, v10)));
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 11: {
                    if((v3 & v9) != 0) {
                        v15 = r.y0(v5, unsafe0.getInt(g0, v10));
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 12: {
                    if((v3 & v9) != 0) {
                        v13 = r.x0(v5);
                        v14 = r.v0(unsafe0.getInt(g0, v10));
                        v15 = v14 + v13;
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 13: {
                    if((v3 & v9) != 0) {
                        v1 = X.f(v5, 4, v1);
                    }
                    break;
                }
                case 14: {
                    if((v3 & v9) != 0) {
                        v1 = X.f(v5, 8, v1);
                    }
                    break;
                }
                case 15: {
                    if((v3 & v9) != 0) {
                        int v18 = unsafe0.getInt(g0, v10);
                        v13 = r.x0(v5);
                        v14 = r.z0(v18 >> 0x1F ^ v18 << 1);
                        v15 = v14 + v13;
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 16: {
                    if((v3 & v9) != 0) {
                        long v19 = unsafe0.getLong(g0, v10);
                        v11 = r.x0(v5);
                        v12 = r.A0(v19 >> 0x3F ^ v19 << 1);
                        v15 = v12 + v11;
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 17: {
                    if((v3 & v9) != 0) {
                        v15 = r.u0(v5, ((h0)unsafe0.getObject(g0, v10)), this.o(v));
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 18: {
                    v15 = u0.f(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 19: {
                    v15 = u0.d(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 20: {
                    v15 = u0.j(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 21: {
                    v15 = u0.t(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 22: {
                    v15 = u0.h(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 23: {
                    v15 = u0.f(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 24: {
                    v15 = u0.d(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 25: {
                    int v20 = ((List)unsafe0.getObject(g0, v10)).size();
                    v1 += (v20 == 0 ? 0 : (r.x0(v5) + 1) * v20);
                    break;
                }
                case 26: {
                    v15 = u0.q(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 27: {
                    v15 = u0.l(v5, ((List)unsafe0.getObject(g0, v10)), this.o(v));
                    v1 += v15;
                    break;
                }
                case 28: {
                    v15 = u0.a(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 29: {
                    v15 = u0.r(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 30: {
                    v15 = u0.b(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 0x1F: {
                    v15 = u0.d(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 0x20: {
                    v15 = u0.f(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 33: {
                    v15 = u0.m(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 34: {
                    v15 = u0.o(v5, ((List)unsafe0.getObject(g0, v10)));
                    v1 += v15;
                    break;
                }
                case 35: {
                    int v21 = u0.g(((List)unsafe0.getObject(g0, v10)));
                    if(v21 > 0) {
                        v1 = X.g(v21, r.x0(v5), v21, v1);
                    }
                    break;
                }
                case 36: {
                    int v22 = u0.e(((List)unsafe0.getObject(g0, v10)));
                    if(v22 > 0) {
                        v1 = X.g(v22, r.x0(v5), v22, v1);
                    }
                    break;
                }
                case 37: {
                    int v23 = u0.k(((List)unsafe0.getObject(g0, v10)));
                    if(v23 > 0) {
                        v1 = X.g(v23, r.x0(v5), v23, v1);
                    }
                    break;
                }
                case 38: {
                    int v24 = u0.u(((List)unsafe0.getObject(g0, v10)));
                    if(v24 > 0) {
                        v1 = X.g(v24, r.x0(v5), v24, v1);
                    }
                    break;
                }
                case 39: {
                    int v25 = u0.i(((List)unsafe0.getObject(g0, v10)));
                    if(v25 > 0) {
                        v1 = X.g(v25, r.x0(v5), v25, v1);
                    }
                    break;
                }
                case 40: {
                    int v26 = u0.g(((List)unsafe0.getObject(g0, v10)));
                    if(v26 > 0) {
                        v1 = X.g(v26, r.x0(v5), v26, v1);
                    }
                    break;
                }
                case 41: {
                    int v27 = u0.e(((List)unsafe0.getObject(g0, v10)));
                    if(v27 > 0) {
                        v1 = X.g(v27, r.x0(v5), v27, v1);
                    }
                    break;
                }
                case 42: {
                    int v28 = ((List)unsafe0.getObject(g0, v10)).size();
                    if(v28 > 0) {
                        v1 = X.g(v28, r.x0(v5), v28, v1);
                    }
                    break;
                }
                case 43: {
                    int v29 = u0.s(((List)unsafe0.getObject(g0, v10)));
                    if(v29 > 0) {
                        v1 = X.g(v29, r.x0(v5), v29, v1);
                    }
                    break;
                }
                case 44: {
                    int v30 = u0.c(((List)unsafe0.getObject(g0, v10)));
                    if(v30 > 0) {
                        v1 = X.g(v30, r.x0(v5), v30, v1);
                    }
                    break;
                }
                case 45: {
                    int v31 = u0.e(((List)unsafe0.getObject(g0, v10)));
                    if(v31 > 0) {
                        v1 = X.g(v31, r.x0(v5), v31, v1);
                    }
                    break;
                }
                case 46: {
                    int v32 = u0.g(((List)unsafe0.getObject(g0, v10)));
                    if(v32 > 0) {
                        v1 = X.g(v32, r.x0(v5), v32, v1);
                    }
                    break;
                }
                case 0x2F: {
                    int v33 = u0.n(((List)unsafe0.getObject(g0, v10)));
                    if(v33 > 0) {
                        v1 = X.g(v33, r.x0(v5), v33, v1);
                    }
                    break;
                }
                case 0x30: {
                    int v34 = u0.p(((List)unsafe0.getObject(g0, v10)));
                    if(v34 > 0) {
                        v1 = X.g(v34, r.x0(v5), v34, v1);
                    }
                    break;
                }
                case 49: {
                    List list0 = (List)unsafe0.getObject(g0, v10);
                    t0 t00 = this.o(v);
                    int v35 = list0.size();
                    if(v35 == 0) {
                        v36 = 0;
                    }
                    else {
                        v36 = 0;
                        for(int v37 = 0; v37 < v35; ++v37) {
                            v36 += r.u0(v5, ((h0)list0.get(v37)), t00);
                        }
                    }
                    v1 += v36;
                    break;
                }
                case 50: {
                    Object object1 = unsafe0.getObject(g0, v10);
                    Object object2 = this.n(v);
                    this.n.getClass();
                    d0.a(object1, object2);
                    break;
                }
                case 51: {
                    if(this.t(v5, v, g0)) {
                        v1 = X.f(v5, 8, v1);
                    }
                    break;
                }
                case 52: {
                    if(this.t(v5, v, g0)) {
                        v1 = X.f(v5, 4, v1);
                    }
                    break;
                }
                case 53: {
                    if(this.t(v5, v, g0)) {
                        v11 = r.x0(v5);
                        v12 = r.A0(k0.F(v10, g0));
                        v15 = v12 + v11;
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 54: {
                    if(this.t(v5, v, g0)) {
                        v11 = r.x0(v5);
                        v12 = r.A0(k0.F(v10, g0));
                        v15 = v12 + v11;
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 55: {
                    if(this.t(v5, v, g0)) {
                        v13 = r.x0(v5);
                        v14 = r.v0(k0.E(v10, g0));
                        v15 = v14 + v13;
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 56: {
                    if(this.t(v5, v, g0)) {
                        v15 = r.t0(v5);
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 57: {
                    if(this.t(v5, v, g0)) {
                        v15 = r.s0(v5);
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 58: {
                    if(this.t(v5, v, g0)) {
                        v1 = X.f(v5, 1, v1);
                    }
                    break;
                }
                case 59: {
                    if(this.t(v5, v, g0)) {
                        Object object3 = unsafe0.getObject(g0, v10);
                        v16 = object3 instanceof k ? r.q0(v5, ((k)object3)) : r.w0(((String)object3)) + r.x0(v5);
                        v1 = v16 + v1;
                    }
                    break;
                }
                case 60: {
                    if(this.t(v5, v, g0)) {
                        int v38 = ((c)(((h0)unsafe0.getObject(g0, v10)))).getSerializedSize(this.o(v));
                        v1 = X.g(v38, v38, r.x0(v5), v1);
                    }
                    break;
                }
                case 61: {
                    if(this.t(v5, v, g0)) {
                        v15 = r.q0(v5, ((k)unsafe0.getObject(g0, v10)));
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 62: {
                    if(this.t(v5, v, g0)) {
                        v15 = r.y0(v5, k0.E(v10, g0));
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 0x3F: {
                    if(this.t(v5, v, g0)) {
                        v13 = r.x0(v5);
                        v14 = r.v0(k0.E(v10, g0));
                        v15 = v14 + v13;
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 0x40: {
                    if(this.t(v5, v, g0)) {
                        v1 = X.f(v5, 4, v1);
                    }
                    break;
                }
                case 65: {
                    if(this.t(v5, v, g0)) {
                        v1 = X.f(v5, 8, v1);
                    }
                    break;
                }
                case 66: {
                    if(this.t(v5, v, g0)) {
                        int v39 = k0.E(v10, g0);
                        v15 = r.z0(v39 >> 0x1F ^ v39 << 1) + r.x0(v5);
                        v1 += v15;
                        break;
                    }
                    break;
                }
                case 67: {
                    if(this.t(v5, v, g0)) {
                        long v40 = k0.F(v10, g0);
                        v15 = r.A0(v40 >> 0x3F ^ v40 << 1) + r.x0(v5);
                        v1 += v15;
                    }
                    break;
                }
                case 68: {
                    if(this.t(v5, v, g0)) {
                        v1 += r.u0(v5, ((h0)unsafe0.getObject(g0, v10)), this.o(v));
                    }
                }
            }
        }
        this.m.getClass();
        return g0.unknownFields.c() + v1;
    }

    public final int q(G g0) {
        int v32;
        int v12;
        int v11;
        int v10;
        int v9;
        int v8;
        int v7;
        Unsafe unsafe0 = k0.p;
        int v1 = 0;
        for(int v = 0; true; v += 3) {
            int[] arr_v = this.a;
            if(v >= arr_v.length) {
                break;
            }
            int v2 = this.W(v);
            int v3 = (v2 & 0xFF00000) >>> 20;
            int v4 = arr_v[v];
            long v5 = (long)(v2 & 0xFFFFF);
            if(v3 >= y.j.i && v3 <= y.k.i) {
                int v6 = arr_v[v + 2];
            }
            switch(v3) {
                case 0: {
                    if(this.r(v, g0)) {
                        v1 = X.f(v4, 8, v1);
                    }
                    break;
                }
                case 1: {
                    if(this.r(v, g0)) {
                        v1 = X.f(v4, 4, v1);
                    }
                    break;
                }
                case 2: {
                    if(this.r(v, g0)) {
                        v7 = r.x0(v4);
                        v8 = r.A0(E0.c.i(v5, g0));
                        v11 = v8 + v7;
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 3: {
                    if(this.r(v, g0)) {
                        v7 = r.x0(v4);
                        v8 = r.A0(E0.c.i(v5, g0));
                        v11 = v8 + v7;
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 4: {
                    if(this.r(v, g0)) {
                        v9 = r.x0(v4);
                        v10 = r.v0(E0.c.h(v5, g0));
                        v11 = v10 + v9;
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 5: {
                    if(this.r(v, g0)) {
                        v11 = r.t0(v4);
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 6: {
                    if(this.r(v, g0)) {
                        v11 = r.s0(v4);
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 7: {
                    if(this.r(v, g0)) {
                        v1 = X.f(v4, 1, v1);
                    }
                    break;
                }
                case 8: {
                    if(this.r(v, g0)) {
                        Object object0 = E0.c.j(v5, g0);
                        v12 = object0 instanceof k ? r.q0(v4, ((k)object0)) : r.w0(((String)object0)) + r.x0(v4);
                        v1 = v12 + v1;
                        break;
                    }
                    break;
                }
                case 9: {
                    if(this.r(v, g0)) {
                        int v13 = ((c)(((h0)E0.c.j(v5, g0)))).getSerializedSize(this.o(v));
                        v1 = X.g(v13, v13, r.x0(v4), v1);
                    }
                    break;
                }
                case 10: {
                    if(this.r(v, g0)) {
                        v11 = r.q0(v4, ((k)E0.c.j(v5, g0)));
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 11: {
                    if(this.r(v, g0)) {
                        v11 = r.y0(v4, E0.c.h(v5, g0));
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 12: {
                    if(this.r(v, g0)) {
                        v9 = r.x0(v4);
                        v10 = r.v0(E0.c.h(v5, g0));
                        v11 = v10 + v9;
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 13: {
                    if(this.r(v, g0)) {
                        v1 = X.f(v4, 4, v1);
                    }
                    break;
                }
                case 14: {
                    if(this.r(v, g0)) {
                        v1 = X.f(v4, 8, v1);
                    }
                    break;
                }
                case 15: {
                    if(this.r(v, g0)) {
                        int v14 = E0.c.h(v5, g0);
                        v9 = r.x0(v4);
                        v10 = r.z0(v14 >> 0x1F ^ v14 << 1);
                        v11 = v10 + v9;
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 16: {
                    if(this.r(v, g0)) {
                        long v15 = E0.c.i(v5, g0);
                        v11 = r.A0(v15 >> 0x3F ^ v15 << 1) + r.x0(v4);
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 17: {
                    if(this.r(v, g0)) {
                        v11 = r.u0(v4, ((h0)E0.c.j(v5, g0)), this.o(v));
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 18: {
                    v11 = u0.f(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 19: {
                    v11 = u0.d(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 20: {
                    v11 = u0.j(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 21: {
                    v11 = u0.t(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 22: {
                    v11 = u0.h(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 23: {
                    v11 = u0.f(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 24: {
                    v11 = u0.d(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 25: {
                    int v16 = k0.u(g0, v5).size();
                    v1 += (v16 == 0 ? 0 : (r.x0(v4) + 1) * v16);
                    break;
                }
                case 26: {
                    v11 = u0.q(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 27: {
                    v11 = u0.l(v4, k0.u(g0, v5), this.o(v));
                    v1 += v11;
                    break;
                }
                case 28: {
                    v11 = u0.a(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 29: {
                    v11 = u0.r(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 30: {
                    v11 = u0.b(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 0x1F: {
                    v11 = u0.d(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 0x20: {
                    v11 = u0.f(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 33: {
                    v11 = u0.m(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 34: {
                    v11 = u0.o(v4, k0.u(g0, v5));
                    v1 += v11;
                    break;
                }
                case 35: {
                    int v17 = u0.g(((List)unsafe0.getObject(g0, v5)));
                    if(v17 > 0) {
                        v1 = X.g(v17, r.x0(v4), v17, v1);
                    }
                    break;
                }
                case 36: {
                    int v18 = u0.e(((List)unsafe0.getObject(g0, v5)));
                    if(v18 > 0) {
                        v1 = X.g(v18, r.x0(v4), v18, v1);
                    }
                    break;
                }
                case 37: {
                    int v19 = u0.k(((List)unsafe0.getObject(g0, v5)));
                    if(v19 > 0) {
                        v1 = X.g(v19, r.x0(v4), v19, v1);
                    }
                    break;
                }
                case 38: {
                    int v20 = u0.u(((List)unsafe0.getObject(g0, v5)));
                    if(v20 > 0) {
                        v1 = X.g(v20, r.x0(v4), v20, v1);
                    }
                    break;
                }
                case 39: {
                    int v21 = u0.i(((List)unsafe0.getObject(g0, v5)));
                    if(v21 > 0) {
                        v1 = X.g(v21, r.x0(v4), v21, v1);
                    }
                    break;
                }
                case 40: {
                    int v22 = u0.g(((List)unsafe0.getObject(g0, v5)));
                    if(v22 > 0) {
                        v1 = X.g(v22, r.x0(v4), v22, v1);
                    }
                    break;
                }
                case 41: {
                    int v23 = u0.e(((List)unsafe0.getObject(g0, v5)));
                    if(v23 > 0) {
                        v1 = X.g(v23, r.x0(v4), v23, v1);
                    }
                    break;
                }
                case 42: {
                    int v24 = ((List)unsafe0.getObject(g0, v5)).size();
                    if(v24 > 0) {
                        v1 = X.g(v24, r.x0(v4), v24, v1);
                    }
                    break;
                }
                case 43: {
                    int v25 = u0.s(((List)unsafe0.getObject(g0, v5)));
                    if(v25 > 0) {
                        v1 = X.g(v25, r.x0(v4), v25, v1);
                    }
                    break;
                }
                case 44: {
                    int v26 = u0.c(((List)unsafe0.getObject(g0, v5)));
                    if(v26 > 0) {
                        v1 = X.g(v26, r.x0(v4), v26, v1);
                    }
                    break;
                }
                case 45: {
                    int v27 = u0.e(((List)unsafe0.getObject(g0, v5)));
                    if(v27 > 0) {
                        v1 = X.g(v27, r.x0(v4), v27, v1);
                    }
                    break;
                }
                case 46: {
                    int v28 = u0.g(((List)unsafe0.getObject(g0, v5)));
                    if(v28 > 0) {
                        v1 = X.g(v28, r.x0(v4), v28, v1);
                    }
                    break;
                }
                case 0x2F: {
                    int v29 = u0.n(((List)unsafe0.getObject(g0, v5)));
                    if(v29 > 0) {
                        v1 = X.g(v29, r.x0(v4), v29, v1);
                    }
                    break;
                }
                case 0x30: {
                    int v30 = u0.p(((List)unsafe0.getObject(g0, v5)));
                    if(v30 > 0) {
                        v1 = X.g(v30, r.x0(v4), v30, v1);
                    }
                    break;
                }
                case 49: {
                    List list0 = k0.u(g0, v5);
                    t0 t00 = this.o(v);
                    int v31 = list0.size();
                    if(v31 == 0) {
                        v32 = 0;
                    }
                    else {
                        v32 = 0;
                        for(int v33 = 0; v33 < v31; ++v33) {
                            v32 += r.u0(v4, ((h0)list0.get(v33)), t00);
                        }
                    }
                    v1 += v32;
                    break;
                }
                case 50: {
                    Object object1 = E0.c.j(v5, g0);
                    Object object2 = this.n(v);
                    this.n.getClass();
                    d0.a(object1, object2);
                    break;
                }
                case 51: {
                    if(this.t(v4, v, g0)) {
                        v1 = X.f(v4, 8, v1);
                    }
                    break;
                }
                case 52: {
                    if(this.t(v4, v, g0)) {
                        v1 = X.f(v4, 4, v1);
                    }
                    break;
                }
                case 53: {
                    if(this.t(v4, v, g0)) {
                        v7 = r.x0(v4);
                        v8 = r.A0(k0.F(v5, g0));
                        v11 = v8 + v7;
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 54: {
                    if(this.t(v4, v, g0)) {
                        v11 = r.A0(k0.F(v5, g0)) + r.x0(v4);
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 55: {
                    if(this.t(v4, v, g0)) {
                        v9 = r.x0(v4);
                        v10 = r.v0(k0.E(v5, g0));
                        v11 = v10 + v9;
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 56: {
                    if(this.t(v4, v, g0)) {
                        v11 = r.t0(v4);
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 57: {
                    if(this.t(v4, v, g0)) {
                        v11 = r.s0(v4);
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 58: {
                    if(this.t(v4, v, g0)) {
                        v1 = X.f(v4, 1, v1);
                    }
                    break;
                }
                case 59: {
                    if(this.t(v4, v, g0)) {
                        Object object3 = E0.c.j(v5, g0);
                        v12 = object3 instanceof k ? r.q0(v4, ((k)object3)) : r.w0(((String)object3)) + r.x0(v4);
                        v1 = v12 + v1;
                    }
                    break;
                }
                case 60: {
                    if(this.t(v4, v, g0)) {
                        int v34 = ((c)(((h0)E0.c.j(v5, g0)))).getSerializedSize(this.o(v));
                        v1 = X.g(v34, v34, r.x0(v4), v1);
                    }
                    break;
                }
                case 61: {
                    if(this.t(v4, v, g0)) {
                        v11 = r.q0(v4, ((k)E0.c.j(v5, g0)));
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 62: {
                    if(this.t(v4, v, g0)) {
                        v11 = r.y0(v4, k0.E(v5, g0));
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 0x3F: {
                    if(this.t(v4, v, g0)) {
                        v9 = r.x0(v4);
                        v10 = r.v0(k0.E(v5, g0));
                        v11 = v10 + v9;
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 0x40: {
                    if(this.t(v4, v, g0)) {
                        v1 = X.f(v4, 4, v1);
                    }
                    break;
                }
                case 65: {
                    if(this.t(v4, v, g0)) {
                        v1 = X.f(v4, 8, v1);
                    }
                    break;
                }
                case 66: {
                    if(this.t(v4, v, g0)) {
                        int v35 = k0.E(v5, g0);
                        v11 = r.z0(v35 >> 0x1F ^ v35 << 1) + r.x0(v4);
                        v1 += v11;
                        break;
                    }
                    break;
                }
                case 67: {
                    if(this.t(v4, v, g0)) {
                        long v36 = k0.F(v5, g0);
                        v11 = r.A0(v36 >> 0x3F ^ v36 << 1) + r.x0(v4);
                        v1 += v11;
                    }
                    break;
                }
                case 68: {
                    if(this.t(v4, v, g0)) {
                        v1 += r.u0(v4, ((h0)E0.c.j(v5, g0)), this.o(v));
                    }
                }
            }
        }
        this.m.getClass();
        return g0.unknownFields.c() + v1;
    }

    public final boolean r(int v, Object object0) {
        int v1 = this.a[v + 2];
        if(((long)(v1 & 0xFFFFF)) == 0xFFFFFL) {
            int v2 = this.W(v);
            switch((v2 & 0xFF00000) >>> 20) {
                case 0: {
                    return Double.doubleToRawLongBits(E0.c.f(((long)(v2 & 0xFFFFF)), object0)) != 0L;
                }
                case 1: {
                    return Float.floatToRawIntBits(E0.c.g(((long)(v2 & 0xFFFFF)), object0)) != 0;
                }
                case 2: {
                    return E0.c.i(((long)(v2 & 0xFFFFF)), object0) != 0L;
                }
                case 3: {
                    return E0.c.i(((long)(v2 & 0xFFFFF)), object0) != 0L;
                }
                case 4: {
                    return E0.c.h(((long)(v2 & 0xFFFFF)), object0) != 0;
                }
                case 5: {
                    return E0.c.i(((long)(v2 & 0xFFFFF)), object0) != 0L;
                }
                case 6: {
                    return E0.c.h(((long)(v2 & 0xFFFFF)), object0) != 0;
                }
                case 7: {
                    return E0.c.d(((long)(v2 & 0xFFFFF)), object0);
                }
                case 8: {
                    Object object1 = E0.c.j(((long)(v2 & 0xFFFFF)), object0);
                    if(object1 instanceof String) {
                        return !((String)object1).isEmpty();
                    }
                    if(!(object1 instanceof k)) {
                        throw new IllegalArgumentException();
                    }
                    return !k.j.equals(object1);
                }
                case 9: {
                    return E0.c.j(((long)(v2 & 0xFFFFF)), object0) != null;
                }
                case 10: {
                    Object object2 = E0.c.j(((long)(v2 & 0xFFFFF)), object0);
                    return !k.j.equals(object2);
                }
                case 11: {
                    return E0.c.h(((long)(v2 & 0xFFFFF)), object0) != 0;
                }
                case 12: {
                    return E0.c.h(((long)(v2 & 0xFFFFF)), object0) != 0;
                }
                case 13: {
                    return E0.c.h(((long)(v2 & 0xFFFFF)), object0) != 0;
                }
                case 14: {
                    return E0.c.i(((long)(v2 & 0xFFFFF)), object0) != 0L;
                }
                case 15: {
                    return E0.c.h(((long)(v2 & 0xFFFFF)), object0) != 0;
                }
                case 16: {
                    return E0.c.i(((long)(v2 & 0xFFFFF)), object0) != 0L;
                }
                case 17: {
                    return E0.c.j(((long)(v2 & 0xFFFFF)), object0) != null;
                }
                default: {
                    throw new IllegalArgumentException();
                }
            }
        }
        return (1 << (v1 >>> 20) & E0.c.h(((long)(v1 & 0xFFFFF)), object0)) != 0;
    }

    public static boolean s(Object object0) {
        if(object0 == null) {
            return false;
        }
        return object0 instanceof G ? ((G)object0).isMutable() : true;
    }

    public final boolean t(int v, int v1, Object object0) {
        return E0.c.h(((long)(this.a[v1 + 2] & 0xFFFFF)), object0) == v;
    }

    public static List u(G g0, long v) {
        return (List)E0.c.j(v, g0);
    }

    public final void v(x0 x00, Object object0, androidx.datastore.preferences.protobuf.k k0, v v0) {
        int v6;
        t0 t03;
        t0 t02;
        androidx.datastore.preferences.protobuf.k k2;
        int v5;
        int v4;
        int v3;
        androidx.datastore.preferences.protobuf.k k1 = k0;
        int[] arr_v = this.h;
        int v1 = this.j;
        int v2 = this.i;
        w0 w00 = null;
    alab1:
        while(true) {
            try {
            label_5:
                v3 = k1.a();
                v4 = v3 < this.c || v3 > this.d ? -1 : this.S(v3, 0);
                if(v4 < 0) {
                    goto label_377;
                }
                v5 = this.W(v4);
            }
            catch(Throwable throwable0) {
                goto label_391;
            }
            o o0 = (o)k1.e;
            Y y0 = this.l;
            switch((v5 & 0xFF00000) >>> 20) {
                case 0: {
                    try {
                        try {
                            v6 = v2;
                            k2 = k1;
                            k2.P(1);
                            double f = o0.l();
                            E0.c.n(object0, ((long)(v5 & 0xFFFFF)), f);
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_34:
                            v6 = v2;
                            k2 = k1;
                            k2.P(5);
                            float f1 = o0.p();
                            E0.c.o(object0, ((long)(v5 & 0xFFFFF)), f1);
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_41:
                            v6 = v2;
                            k2 = k1;
                            k2.P(0);
                            E0.m(object0, ((long)(v5 & 0xFFFFF)), o0.r());
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_47:
                            v6 = v2;
                            k2 = k1;
                            k2.P(0);
                            E0.m(object0, ((long)(v5 & 0xFFFFF)), o0.B());
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_53:
                            v6 = v2;
                            k2 = k1;
                            k2.P(0);
                            E0.l(v5 & 0xFFFFF, object0, o0.q());
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_59:
                            v6 = v2;
                            k2 = k1;
                            k2.P(1);
                            E0.m(object0, ((long)(v5 & 0xFFFFF)), o0.o());
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_65:
                            v6 = v2;
                            k2 = k1;
                            k2.P(5);
                            E0.l(v5 & 0xFFFFF, object0, o0.n());
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_71:
                            v6 = v2;
                            k2 = k1;
                            k2.P(0);
                            boolean z = o0.j();
                            E0.c.l(((long)(v5 & 0xFFFFF)), object0, z);
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_78:
                            v6 = v2;
                            k2 = k1;
                            this.N(v5, k2, object0);
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_83:
                            v6 = v2;
                            k2 = k1;
                            h0 h00 = (h0)this.z(v4, object0);
                            t0 t00 = this.o(v4);
                            k2.P(2);
                            k2.e(h00, t00, v0);
                            this.T(object0, h00, v4);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_91:
                            v6 = v2;
                            k2 = k1;
                            E0.n(v5 & 0xFFFFF, object0, k2.i());
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_96:
                            v6 = v2;
                            k2 = k1;
                            k2.P(0);
                            E0.l(v5 & 0xFFFFF, object0, o0.A());
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_102:
                            v6 = v2;
                            k2 = k1;
                            k2.P(0);
                            int v7 = o0.m();
                            this.m(v4);
                            E0.l(v5 & 0xFFFFF, object0, v7);
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_110:
                            v6 = v2;
                            k2 = k1;
                            k2.P(5);
                            E0.l(v5 & 0xFFFFF, object0, o0.t());
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_116:
                            v6 = v2;
                            k2 = k1;
                            k2.P(1);
                            E0.m(object0, ((long)(v5 & 0xFFFFF)), o0.u());
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_122:
                            v6 = v2;
                            k2 = k1;
                            k2.P(0);
                            E0.l(v5 & 0xFFFFF, object0, o0.v());
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_128:
                            v6 = v2;
                            k2 = k1;
                            k2.P(0);
                            E0.m(object0, ((long)(v5 & 0xFFFFF)), o0.w());
                            this.Q(v4, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_134:
                            v6 = v2;
                            k2 = k1;
                            h0 h01 = (h0)this.z(v4, object0);
                            t0 t01 = this.o(v4);
                            k2.P(3);
                            k2.c(h01, t01, v0);
                            this.T(object0, h01, v4);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_142:
                            v6 = v2;
                            k2 = k1;
                            k2.m(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_146:
                            v6 = v2;
                            k2 = k1;
                            k2.v(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_150:
                            v6 = v2;
                            k2 = k1;
                            k2.z(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_154:
                            v6 = v2;
                            k2 = k1;
                            k2.N(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_158:
                            v6 = v2;
                            k2 = k1;
                            k2.x(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_162:
                            v6 = v2;
                            k2 = k1;
                            k2.t(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_166:
                            v6 = v2;
                            k2 = k1;
                            k2.r(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_170:
                            v6 = v2;
                            k2 = k1;
                            k2.g(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_174:
                            v6 = v2;
                            k2 = k1;
                            this.O(v5, k2, object0);
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        }
                        catch(Q unused_ex) {
                            goto label_355;
                        }
                        try {
                        label_178:
                            v6 = v2;
                            t02 = this.o(v4);
                        }
                        catch(Q unused_ex) {
                            goto label_362;
                        }
                        try {
                            k2 = k1;
                            this.M(object0, v5, k1, t02, v0);
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        }
                        catch(Q unused_ex) {
                            goto label_355;
                        }
                        try {
                        label_184:
                            v6 = v2;
                            k1.k(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_187:
                            v6 = v2;
                            k1.L(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_190:
                            v6 = v2;
                            k1.o(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            this.m(v4);
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_194:
                            v6 = v2;
                            k1.B(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_197:
                            v6 = v2;
                            k1.D(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_200:
                            v6 = v2;
                            k1.F(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_203:
                            v6 = v2;
                            k1.H(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_206:
                            v6 = v2;
                            k1.m(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_209:
                            v6 = v2;
                            k1.v(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_212:
                            v6 = v2;
                            k1.z(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_215:
                            v6 = v2;
                            k1.N(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_218:
                            v6 = v2;
                            k1.x(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_221:
                            v6 = v2;
                            k1.t(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_224:
                            v6 = v2;
                            k1.r(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_227:
                            v6 = v2;
                            k1.g(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_230:
                            v6 = v2;
                            k1.L(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_233:
                            v6 = v2;
                            k1.o(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            this.m(v4);
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_237:
                            v6 = v2;
                            k1.B(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_240:
                            v6 = v2;
                            k1.D(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_243:
                            v6 = v2;
                            k1.F(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        label_246:
                            v6 = v2;
                            k1.H(y0.c(((long)(v5 & 0xFFFFF)), object0));
                            k2 = k1;
                            k1 = k2;
                            v2 = v6;
                            goto label_5;
                        }
                        catch(Q unused_ex) {
                            goto label_362;
                        }
                        try {
                            v6 = v2;
                            t03 = this.o(v4);
                            goto label_254;
                        }
                        catch(Q unused_ex) {
                        }
                        k2 = k0;
                        goto label_355;
                    }
                    catch(Throwable throwable0) {
                        break alab1;
                    }
                }
                case 1: {
                    goto label_34;
                }
                case 2: {
                    goto label_41;
                }
                case 3: {
                    goto label_47;
                }
                case 4: {
                    goto label_53;
                }
                case 5: {
                    goto label_59;
                }
                case 6: {
                    goto label_65;
                }
                case 7: {
                    goto label_71;
                }
                case 8: {
                    goto label_78;
                }
                case 9: {
                    goto label_83;
                }
                case 10: {
                    goto label_91;
                }
                case 11: {
                    goto label_96;
                }
                case 12: {
                    goto label_102;
                }
                case 13: {
                    goto label_110;
                }
                case 14: {
                    goto label_116;
                }
                case 15: {
                    goto label_122;
                }
                case 16: {
                    goto label_128;
                }
                case 17: {
                    goto label_134;
                }
                case 18: {
                    goto label_142;
                }
                case 19: {
                    goto label_146;
                }
                case 20: {
                    goto label_150;
                }
                case 21: {
                    goto label_154;
                }
                case 22: {
                    goto label_158;
                }
                case 23: {
                    goto label_162;
                }
                case 24: {
                    goto label_166;
                }
                case 25: {
                    goto label_170;
                }
                case 26: {
                    goto label_174;
                }
                case 27: {
                    goto label_178;
                }
                case 28: {
                    goto label_184;
                }
                case 29: {
                    goto label_187;
                }
                case 30: {
                    goto label_190;
                }
                case 0x1F: {
                    goto label_194;
                }
                case 0x20: {
                    goto label_197;
                }
                case 33: {
                    goto label_200;
                }
                case 34: {
                    goto label_203;
                }
                case 35: {
                    goto label_206;
                }
                case 36: {
                    goto label_209;
                }
                case 37: {
                    goto label_212;
                }
                case 38: {
                    goto label_215;
                }
                case 39: {
                    goto label_218;
                }
                case 40: {
                    goto label_221;
                }
                case 41: {
                    goto label_224;
                }
                case 42: {
                    goto label_227;
                }
                case 43: {
                    goto label_230;
                }
                case 44: {
                    goto label_233;
                }
                case 45: {
                    goto label_237;
                }
                case 46: {
                    goto label_240;
                }
                case 0x2F: {
                    goto label_243;
                }
                case 0x30: {
                    goto label_246;
                }
                case 49: {
                    v6 = v2;
                    t03 = this.o(v4);
                    try {
                    label_254:
                        this.L(object0, ((long)(v5 & 0xFFFFF)), k0, t03, v0);
                        k1 = k0;
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    }
                    catch(Q unused_ex) {
                    }
                    catch(Throwable throwable0) {
                        break alab1;
                    }
                    k2 = k0;
                    goto label_355;
                }
                case 50: {
                    try {
                        v6 = v2;
                        this.w(object0, this.n(v4), v4);
                        throw null;
                    }
                    catch(Q unused_ex) {
                        goto label_362;
                    }
                    catch(Throwable throwable0) {
                        break alab1;
                    }
                    try {
                    label_16:
                        if(w00 == null) {
                            x00.getClass();
                            w00 = x0.a(object0);
                        }
                        x00.getClass();
                        if(!x0.b(w00, k1)) {
                            goto label_21;
                        }
                        goto label_372;
                    }
                    catch(Q unused_ex) {
                        goto label_353;
                    }
                    catch(Throwable throwable0) {
                        goto label_391;
                    }
                label_21:
                    while(v2 < v1) {
                        this.l(object0, w00, arr_v[v2]);
                        ++v2;
                    }
                    if(w00 != null) {
                        ((G)object0).unknownFields = w00;
                        return;
                    }
                    return;
                }
                case 51: {
                    try {
                        v6 = v2;
                        k1.P(1);
                        E0.n(v5 & 0xFFFFF, object0, o0.l());
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_264:
                        v6 = v2;
                        k1.P(5);
                        E0.n(v5 & 0xFFFFF, object0, o0.p());
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_269:
                        v6 = v2;
                        k1.P(0);
                        E0.n(v5 & 0xFFFFF, object0, o0.r());
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_274:
                        v6 = v2;
                        k1.P(0);
                        E0.n(v5 & 0xFFFFF, object0, o0.B());
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_279:
                        v6 = v2;
                        k1.P(0);
                        E0.n(v5 & 0xFFFFF, object0, o0.q());
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_284:
                        v6 = v2;
                        k1.P(1);
                        E0.n(v5 & 0xFFFFF, object0, o0.o());
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_289:
                        v6 = v2;
                        k1.P(5);
                        E0.n(v5 & 0xFFFFF, object0, o0.n());
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_294:
                        v6 = v2;
                        k1.P(0);
                        E0.n(v5 & 0xFFFFF, object0, Boolean.valueOf(o0.j()));
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_299:
                        v6 = v2;
                        this.N(v5, k1, object0);
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_303:
                        v6 = v2;
                        h0 h02 = (h0)this.A(v3, v4, object0);
                        t0 t04 = this.o(v4);
                        k1.P(2);
                        k1.e(h02, t04, v0);
                        this.U(v3, v4, object0, h02);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_310:
                        v6 = v2;
                        E0.n(v5 & 0xFFFFF, object0, k1.i());
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_314:
                        v6 = v2;
                        k1.P(0);
                        E0.n(v5 & 0xFFFFF, object0, o0.A());
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_319:
                        v6 = v2;
                        k1.P(0);
                        int v8 = o0.m();
                        this.m(v4);
                        E0.n(v5 & 0xFFFFF, object0, v8);
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_326:
                        v6 = v2;
                        k1.P(5);
                        E0.n(v5 & 0xFFFFF, object0, o0.t());
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_331:
                        v6 = v2;
                        k1.P(1);
                        E0.n(v5 & 0xFFFFF, object0, o0.u());
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_336:
                        v6 = v2;
                        k1.P(0);
                        E0.n(v5 & 0xFFFFF, object0, o0.v());
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    label_341:
                        v6 = v2;
                        k1.P(0);
                        E0.n(v5 & 0xFFFFF, object0, o0.w());
                        this.R(v3, v4, object0);
                        k2 = k1;
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    }
                    catch(Q unused_ex) {
                        goto label_362;
                    }
                    catch(Throwable throwable0) {
                        break alab1;
                    }
                }
                case 52: {
                    goto label_264;
                }
                case 53: {
                    goto label_269;
                }
                case 54: {
                    goto label_274;
                }
                case 55: {
                    goto label_279;
                }
                case 56: {
                    goto label_284;
                }
                case 57: {
                    goto label_289;
                }
                case 58: {
                    goto label_294;
                }
                case 59: {
                    goto label_299;
                }
                case 60: {
                    goto label_303;
                }
                case 61: {
                    goto label_310;
                }
                case 62: {
                    goto label_314;
                }
                case 0x3F: {
                    goto label_319;
                }
                case 0x40: {
                    goto label_326;
                }
                case 65: {
                    goto label_331;
                }
                case 66: {
                    goto label_336;
                }
                case 67: {
                    goto label_341;
                }
                case 68: {
                    break;
                }
                default: {
                    goto label_16;
                }
            }
            try {
                h0 h03 = (h0)this.A(v3, v4, object0);
                t0 t05 = this.o(v4);
                k1.P(3);
                k1.c(h03, t05, v0);
                this.U(v3, v4, object0, h03);
                goto label_372;
            label_353:
                v6 = v2;
                k2 = k1;
            }
            catch(Q unused_ex) {
                goto label_353;
            }
            catch(Throwable throwable0) {
                goto label_391;
            }
            while(true) {
                try {
                label_355:
                    x00.getClass();
                    if(w00 == null) {
                        w00 = x0.a(object0);
                    }
                    if(x0.b(w00, k2)) {
                        k1 = k2;
                        v2 = v6;
                        goto label_5;
                    }
                    break;
                }
                catch(Throwable throwable0) {
                    try {
                        break alab1;
                    label_362:
                        k2 = k1;
                    }
                    catch(Q unused_ex) {
                        goto label_362;
                    }
                    catch(Throwable throwable0) {
                        break alab1;
                    }
                }
            }
            for(int v9 = v6; v9 < v1; ++v9) {
                this.l(object0, w00, arr_v[v9]);
            }
            if(w00 != null) {
                ((G)object0).unknownFields = w00;
                return;
            label_372:
                v6 = v2;
                k2 = k1;
                k1 = k2;
                v2 = v6;
                goto label_5;
            label_377:
                if(v3 == 0x7FFFFFFF) {
                    while(v2 < v1) {
                        this.l(object0, w00, arr_v[v2]);
                        ++v2;
                    }
                    if(w00 != null) {
                        x00.getClass();
                        ((G)object0).unknownFields = w00;
                        return;
                    }
                }
                else {
                    try {
                        x00.getClass();
                        if(w00 == null) {
                            w00 = x0.a(object0);
                        }
                        if(x0.b(w00, k1)) {
                            goto label_5;
                        }
                        goto label_401;
                    label_391:
                        v6 = v2;
                        break;
                    }
                    catch(Throwable throwable0) {
                        goto label_391;
                    }
                }
            }
            return;
        }
        for(int v10 = v6; v10 < v1; ++v10) {
            this.l(object0, w00, arr_v[v10]);
        }
        if(w00 != null) {
            x00.getClass();
            ((G)object0).unknownFields = w00;
        }
        throw throwable0;
    label_401:
        while(v2 < v1) {
            this.l(object0, w00, arr_v[v2]);
            ++v2;
        }
        if(w00 != null) {
            ((G)object0).unknownFields = w00;
        }
    }

    public final void w(Object object0, Object object1, int v) {
        int v1 = this.W(v);
        c0 c00 = E0.c.j(((long)(v1 & 0xFFFFF)), object0);
        d0 d00 = this.n;
        if(c00 == null) {
            d00.getClass();
            E0.n(v1 & 0xFFFFF, object0, c0.j.b());
        }
        else {
            d00.getClass();
            if(!c00.i) {
                c0 c01 = c0.j.b();
                d0.b(c01, c00);
                E0.n(v1 & 0xFFFFF, object0, c01);
            }
        }
        d00.getClass();
        X.k(object1);
        throw null;
    }

    public final void x(Object object0, Object object1, int v) {
        if(!this.r(v, object1)) {
            return;
        }
        int v1 = this.W(v);
        Unsafe unsafe0 = k0.p;
        Object object2 = unsafe0.getObject(object1, ((long)(v1 & 0xFFFFF)));
        if(object2 == null) {
            throw new IllegalStateException("Source subfield " + this.a[v] + " is present but null: " + object1);
        }
        t0 t00 = this.o(v);
        if(!this.r(v, object0)) {
            if(k0.s(object2)) {
                Object object3 = t00.newInstance();
                t00.b(object3, object2);
                unsafe0.putObject(object0, ((long)(v1 & 0xFFFFF)), object3);
            }
            else {
                unsafe0.putObject(object0, ((long)(v1 & 0xFFFFF)), object2);
            }
            this.Q(v, object0);
            return;
        }
        Object object4 = unsafe0.getObject(object0, ((long)(v1 & 0xFFFFF)));
        if(!k0.s(object4)) {
            Object object5 = t00.newInstance();
            t00.b(object5, object4);
            unsafe0.putObject(object0, ((long)(v1 & 0xFFFFF)), object5);
            object4 = object5;
        }
        t00.b(object4, object2);
    }

    public final void y(Object object0, Object object1, int v) {
        int[] arr_v = this.a;
        int v1 = arr_v[v];
        if(!this.t(v1, v, object1)) {
            return;
        }
        int v2 = this.W(v);
        Unsafe unsafe0 = k0.p;
        Object object2 = unsafe0.getObject(object1, ((long)(v2 & 0xFFFFF)));
        if(object2 == null) {
            throw new IllegalStateException("Source subfield " + arr_v[v] + " is present but null: " + object1);
        }
        t0 t00 = this.o(v);
        if(!this.t(v1, v, object0)) {
            if(k0.s(object2)) {
                Object object3 = t00.newInstance();
                t00.b(object3, object2);
                unsafe0.putObject(object0, ((long)(v2 & 0xFFFFF)), object3);
            }
            else {
                unsafe0.putObject(object0, ((long)(v2 & 0xFFFFF)), object2);
            }
            this.R(v1, v, object0);
            return;
        }
        Object object4 = unsafe0.getObject(object0, ((long)(v2 & 0xFFFFF)));
        if(!k0.s(object4)) {
            Object object5 = t00.newInstance();
            t00.b(object5, object4);
            unsafe0.putObject(object0, ((long)(v2 & 0xFFFFF)), object5);
            object4 = object5;
        }
        t00.b(object4, object2);
    }

    public final Object z(int v, Object object0) {
        t0 t00 = this.o(v);
        int v1 = this.W(v);
        if(!this.r(v, object0)) {
            return t00.newInstance();
        }
        Object object1 = k0.p.getObject(object0, ((long)(v1 & 0xFFFFF)));
        if(k0.s(object1)) {
            return object1;
        }
        Object object2 = t00.newInstance();
        if(object1 != null) {
            t00.b(object2, object1);
        }
        return object2;
    }
}

