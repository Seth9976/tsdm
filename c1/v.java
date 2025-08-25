package c1;

import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;

public class v implements l {
    public static final v a;
    public static final boolean b;
    public static final Charset c;

    static {
        v.a = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
        v.b = ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN;
        v.c = Charset.forName("UTF8");
    }

    @Override  // c1.l
    public final Object a(ByteBuffer byteBuffer0) {
        if(byteBuffer0 == null) {
            return null;
        }
        byteBuffer0.order(ByteOrder.nativeOrder());
        Object object0 = this.e(byteBuffer0);
        if(byteBuffer0.hasRemaining()) {
            throw new IllegalArgumentException("Message corrupted");
        }
        return object0;
    }

    @Override  // c1.l
    public final ByteBuffer b(Object object0) {
        if(object0 == null) {
            return null;
        }
        u u0 = new u();  // 初始化器: Ljava/io/ByteArrayOutputStream;-><init>()V
        this.k(u0, object0);
        ByteBuffer byteBuffer0 = ByteBuffer.allocateDirect(u0.size());
        byteBuffer0.put(u0.a(), 0, u0.size());
        return byteBuffer0;
    }

    public static final void c(ByteBuffer byteBuffer0, int v) {
        int v1 = byteBuffer0.position() % v;
        if(v1 != 0) {
            byteBuffer0.position(byteBuffer0.position() + v - v1);
        }
    }

    public static final int d(ByteBuffer byteBuffer0) {
        if(!byteBuffer0.hasRemaining()) {
            throw new IllegalArgumentException("Message corrupted");
        }
        int v = byteBuffer0.get();
        if((v & 0xFF) < 0xFE) {
            return v & 0xFF;
        }
        return (v & 0xFF) == 0xFE ? byteBuffer0.getChar() : byteBuffer0.getInt();
    }

    public final Object e(ByteBuffer byteBuffer0) {
        if(!byteBuffer0.hasRemaining()) {
            throw new IllegalArgumentException("Message corrupted");
        }
        return this.f(byteBuffer0.get(), byteBuffer0);
    }

    public Object f(byte b, ByteBuffer byteBuffer0) {
        Charset charset0 = v.c;
        int v = 0;
        switch(b) {
            case 0: {
                return null;
            }
            case 1: {
                return true;
            }
            case 2: {
                return false;
            }
            case 3: {
                return byteBuffer0.getInt();
            }
            case 4: {
                return byteBuffer0.getLong();
            }
            case 5: {
                byte[] arr_b = new byte[v.d(byteBuffer0)];
                byteBuffer0.get(arr_b);
                return new BigInteger(new String(arr_b, charset0), 16);
            }
            case 6: {
                v.c(byteBuffer0, 8);
                return byteBuffer0.getDouble();
            }
            case 7: {
                byte[] arr_b1 = new byte[v.d(byteBuffer0)];
                byteBuffer0.get(arr_b1);
                return new String(arr_b1, charset0);
            }
            case 8: {
                byte[] arr_b2 = new byte[v.d(byteBuffer0)];
                byteBuffer0.get(arr_b2);
                return arr_b2;
            }
            case 9: {
                int v1 = v.d(byteBuffer0);
                int[] arr_v = new int[v1];
                v.c(byteBuffer0, 4);
                byteBuffer0.asIntBuffer().get(arr_v);
                byteBuffer0.position(v1 * 4 + byteBuffer0.position());
                return arr_v;
            }
            case 10: {
                int v2 = v.d(byteBuffer0);
                long[] arr_v1 = new long[v2];
                v.c(byteBuffer0, 8);
                byteBuffer0.asLongBuffer().get(arr_v1);
                byteBuffer0.position(v2 * 8 + byteBuffer0.position());
                return arr_v1;
            }
            case 11: {
                int v3 = v.d(byteBuffer0);
                double[] arr_f = new double[v3];
                v.c(byteBuffer0, 8);
                byteBuffer0.asDoubleBuffer().get(arr_f);
                byteBuffer0.position(v3 * 8 + byteBuffer0.position());
                return arr_f;
            }
            case 12: {
                int v4 = v.d(byteBuffer0);
                ArrayList arrayList0 = new ArrayList(v4);
                while(v < v4) {
                    arrayList0.add(this.e(byteBuffer0));
                    ++v;
                }
                return arrayList0;
            }
            case 13: {
                int v5 = v.d(byteBuffer0);
                HashMap hashMap0 = new HashMap();
                while(v < v5) {
                    hashMap0.put(this.e(byteBuffer0), this.e(byteBuffer0));
                    ++v;
                }
                return hashMap0;
            }
            case 14: {
                int v6 = v.d(byteBuffer0);
                float[] arr_f1 = new float[v6];
                v.c(byteBuffer0, 4);
                byteBuffer0.asFloatBuffer().get(arr_f1);
                byteBuffer0.position(v6 * 4 + byteBuffer0.position());
                return arr_f1;
            }
            default: {
                throw new IllegalArgumentException("Message corrupted");
            }
        }
    }

    public static final void g(u u0, int v) {
        int v1 = u0.size() % v;
        if(v1 != 0) {
            for(int v2 = 0; v2 < v - v1; ++v2) {
                u0.write(0);
            }
        }
    }

    public static final void h(u u0, int v) {
        if(v.b) {
            u0.write(v);
            u0.write(v >>> 8);
            u0.write(v >>> 16);
            u0.write(v >>> 24);
            return;
        }
        u0.write(v >>> 24);
        u0.write(v >>> 16);
        u0.write(v >>> 8);
        u0.write(v);
    }

    public static final void i(u u0, long v) {
        if(v.b) {
            u0.write(((int)(((byte)(((int)v))))));
            u0.write(((int)(((byte)(((int)(v >>> 8)))))));
            u0.write(((int)(((byte)(((int)(v >>> 16)))))));
            u0.write(((int)(((byte)(((int)(v >>> 24)))))));
            u0.write(((int)(((byte)(((int)(v >>> 0x20)))))));
            u0.write(((int)(((byte)(((int)(v >>> 40)))))));
            u0.write(((int)(((byte)(((int)(v >>> 0x30)))))));
            u0.write(((int)(((byte)(((int)(v >>> 56)))))));
            return;
        }
        u0.write(((int)(((byte)(((int)(v >>> 56)))))));
        u0.write(((int)(((byte)(((int)(v >>> 0x30)))))));
        u0.write(((int)(((byte)(((int)(v >>> 40)))))));
        u0.write(((int)(((byte)(((int)(v >>> 0x20)))))));
        u0.write(((int)(((byte)(((int)(v >>> 24)))))));
        u0.write(((int)(((byte)(((int)(v >>> 16)))))));
        u0.write(((int)(((byte)(((int)(v >>> 8)))))));
        u0.write(((int)(((byte)(((int)v))))));
    }

    public static final void j(u u0, int v) {
        if(v < 0xFE) {
            u0.write(v);
            return;
        }
        if(v <= 0xFFFF) {
            u0.write(0xFE);
            if(v.b) {
                u0.write(v);
                u0.write(v >>> 8);
                return;
            }
            u0.write(v >>> 8);
            u0.write(v);
            return;
        }
        u0.write(0xFF);
        v.h(u0, v);
    }

    public void k(u u0, Object object0) {
        int v = 0;
        if(object0 != null && !object0.equals(null)) {
            if(object0 instanceof Boolean) {
                u0.write((((Boolean)object0).booleanValue() ? 1 : 2));
                return;
            }
            Charset charset0 = v.c;
            if(object0 instanceof Number) {
                if(!(object0 instanceof Integer) && !(object0 instanceof Short) && !(object0 instanceof Byte)) {
                    if(object0 instanceof Long) {
                        u0.write(4);
                        v.i(u0, ((long)(((Long)object0))));
                        return;
                    }
                    if(!(object0 instanceof Float) && !(object0 instanceof Double)) {
                        if(!(object0 instanceof BigInteger)) {
                            throw new IllegalArgumentException("Unsupported Number type: " + object0.getClass());
                        }
                        u0.write(5);
                        byte[] arr_b = ((BigInteger)object0).toString(16).getBytes(charset0);
                        v.j(u0, arr_b.length);
                        u0.write(arr_b, 0, arr_b.length);
                        return;
                    }
                    u0.write(6);
                    v.g(u0, 8);
                    v.i(u0, Double.doubleToLongBits(((Number)object0).doubleValue()));
                    return;
                }
                u0.write(3);
                v.h(u0, ((Number)object0).intValue());
                return;
            }
            if(object0 instanceof CharSequence) {
                u0.write(7);
                byte[] arr_b1 = object0.toString().getBytes(charset0);
                v.j(u0, arr_b1.length);
                u0.write(arr_b1, 0, arr_b1.length);
                return;
            }
            if(object0 instanceof byte[]) {
                u0.write(8);
                v.j(u0, ((byte[])object0).length);
                u0.write(((byte[])object0), 0, ((byte[])object0).length);
                return;
            }
            if(object0 instanceof int[]) {
                u0.write(9);
                v.j(u0, ((int[])object0).length);
                v.g(u0, 4);
                while(v < ((int[])object0).length) {
                    v.h(u0, ((int[])object0)[v]);
                    ++v;
                }
                return;
            }
            if(object0 instanceof long[]) {
                u0.write(10);
                v.j(u0, ((long[])object0).length);
                v.g(u0, 8);
                while(v < ((long[])object0).length) {
                    v.i(u0, ((long[])object0)[v]);
                    ++v;
                }
                return;
            }
            if(object0 instanceof double[]) {
                u0.write(11);
                v.j(u0, ((double[])object0).length);
                v.g(u0, 8);
                while(v < ((double[])object0).length) {
                    v.i(u0, Double.doubleToLongBits(((double[])object0)[v]));
                    ++v;
                }
                return;
            }
            if(object0 instanceof List) {
                u0.write(12);
                v.j(u0, ((List)object0).size());
                for(Object object1: ((List)object0)) {
                    this.k(u0, object1);
                }
                return;
            }
            if(object0 instanceof Map) {
                u0.write(13);
                v.j(u0, ((Map)object0).size());
                for(Object object2: ((Map)object0).entrySet()) {
                    this.k(u0, ((Map.Entry)object2).getKey());
                    this.k(u0, ((Map.Entry)object2).getValue());
                }
                return;
            }
            if(!(object0 instanceof float[])) {
                throw new IllegalArgumentException("Unsupported value: \'" + object0 + "\' of type \'" + object0.getClass() + "\'");
            }
            u0.write(14);
            v.j(u0, ((float[])object0).length);
            v.g(u0, 4);
            while(v < ((float[])object0).length) {
                v.h(u0, Float.floatToIntBits(((float[])object0)[v]));
                ++v;
            }
            return;
        }
        u0.write(0);
    }
}

