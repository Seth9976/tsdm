package s;

import java.util.Arrays;
import t.a;
import z1.i;

public final class g implements Cloneable {
    public boolean i;
    public long[] j;
    public Object[] k;
    public int l;

    public g() {
        int v1;
        for(int v = 4; true; ++v) {
            v1 = 80;
            if(v >= 0x20) {
                break;
            }
            int v2 = (1 << v) - 12;
            if(80 <= v2) {
                v1 = v2;
                break;
            }
        }
        this.j = new long[v1 / 8];
        this.k = new Object[v1 / 8];
    }

    public final void a(long v, Long long0) {
        int v1 = this.l;
        if(v1 != 0 && v <= this.j[v1 - 1]) {
            this.d(v, long0);
            return;
        }
        if(this.i) {
            long[] arr_v = this.j;
            if(v1 >= arr_v.length) {
                Object[] arr_object = this.k;
                int v3 = 0;
                for(int v2 = 0; v2 < v1; ++v2) {
                    Object object0 = arr_object[v2];
                    if(object0 != h.a) {
                        if(v2 != v3) {
                            arr_v[v3] = arr_v[v2];
                            arr_object[v3] = object0;
                            arr_object[v2] = null;
                        }
                        ++v3;
                    }
                }
                this.i = false;
                this.l = v3;
            }
        }
        int v4 = this.l;
        if(v4 >= this.j.length) {
            int v5 = (v4 + 1) * 8;
            for(int v6 = 4; v6 < 0x20; ++v6) {
                int v7 = (1 << v6) - 12;
                if(v5 <= v7) {
                    v5 = v7;
                    break;
                }
            }
            long[] arr_v1 = Arrays.copyOf(this.j, v5 / 8);
            i.d(arr_v1, "copyOf(this, newSize)");
            this.j = arr_v1;
            Object[] arr_object1 = Arrays.copyOf(this.k, v5 / 8);
            i.d(arr_object1, "copyOf(this, newSize)");
            this.k = arr_object1;
        }
        this.j[v4] = v;
        this.k[v4] = long0;
        this.l = v4 + 1;
    }

    public final g b() {
        Object object0 = super.clone();
        i.c(object0, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        ((g)object0).j = (long[])this.j.clone();
        ((g)object0).k = (Object[])this.k.clone();
        return (g)object0;
    }

    public final Object c(long v) {
        int v1 = a.b(this.j, this.l, v);
        if(v1 >= 0) {
            Object object0 = this.k[v1];
            if(object0 != h.a) {
                return object0;
            }
        }
        return -1L;
    }

    @Override
    public final Object clone() {
        return this.b();
    }

    public final void d(long v, Object object0) {
        int v1 = a.b(this.j, this.l, v);
        if(v1 >= 0) {
            this.k[v1] = object0;
            return;
        }
        int v2 = ~v1;
        int v3 = this.l;
        Object object1 = h.a;
        if(v2 < v3) {
            Object[] arr_object = this.k;
            if(arr_object[v2] == object1) {
                this.j[v2] = v;
                arr_object[v2] = object0;
                return;
            }
        }
        if(this.i) {
            long[] arr_v = this.j;
            if(v3 >= arr_v.length) {
                Object[] arr_object1 = this.k;
                int v5 = 0;
                for(int v4 = 0; v4 < v3; ++v4) {
                    Object object2 = arr_object1[v4];
                    if(object2 != object1) {
                        if(v4 != v5) {
                            arr_v[v5] = arr_v[v4];
                            arr_object1[v5] = object2;
                            arr_object1[v4] = null;
                        }
                        ++v5;
                    }
                }
                this.i = false;
                this.l = v5;
                v2 = ~a.b(this.j, v5, v);
            }
        }
        int v6 = this.l;
        if(v6 >= this.j.length) {
            int v7 = (v6 + 1) * 8;
            for(int v8 = 4; v8 < 0x20; ++v8) {
                int v9 = (1 << v8) - 12;
                if(v7 <= v9) {
                    v7 = v9;
                    break;
                }
            }
            long[] arr_v1 = Arrays.copyOf(this.j, v7 / 8);
            i.d(arr_v1, "copyOf(this, newSize)");
            this.j = arr_v1;
            Object[] arr_object2 = Arrays.copyOf(this.k, v7 / 8);
            i.d(arr_object2, "copyOf(this, newSize)");
            this.k = arr_object2;
        }
        int v10 = this.l - v2;
        if(v10 != 0) {
            long[] arr_v2 = this.j;
            i.e(arr_v2, "<this>");
            System.arraycopy(arr_v2, v2, arr_v2, v2 + 1, v10);
            n1.i.C(this.k, this.k, v2 + 1, v2, this.l);
        }
        this.j[v2] = v;
        this.k[v2] = object0;
        ++this.l;
    }

    @Override
    public final String toString() {
        Object object0 = h.a;
        if(this.i) {
            int v = this.l;
            long[] arr_v = this.j;
            Object[] arr_object = this.k;
            int v2 = 0;
            for(int v1 = 0; v1 < v; ++v1) {
                Object object1 = arr_object[v1];
                if(object1 != object0) {
                    if(v1 != v2) {
                        arr_v[v2] = arr_v[v1];
                        arr_object[v2] = object1;
                        arr_object[v1] = null;
                    }
                    ++v2;
                }
            }
            this.i = false;
            this.l = v2;
        }
        int v3 = this.l;
        if(v3 <= 0) {
            return "{}";
        }
        StringBuilder stringBuilder0 = new StringBuilder(v3 * 28);
        stringBuilder0.append('{');
        int v4 = this.l;
        for(int v5 = 0; v5 < v4; ++v5) {
            if(v5 > 0) {
                stringBuilder0.append(", ");
            }
            if(v5 < 0) {
                throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + v5).toString());
            }
            int v6 = this.l;
            if(v5 >= v6) {
                throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + v5).toString());
            }
            if(this.i) {
                long[] arr_v1 = this.j;
                Object[] arr_object1 = this.k;
                int v8 = 0;
                for(int v7 = 0; v7 < v6; ++v7) {
                    Object object2 = arr_object1[v7];
                    if(object2 != object0) {
                        if(v7 != v8) {
                            arr_v1[v8] = arr_v1[v7];
                            arr_object1[v8] = object2;
                            arr_object1[v7] = null;
                        }
                        ++v8;
                    }
                }
                this.i = false;
                this.l = v8;
            }
            stringBuilder0.append(this.j[v5]);
            stringBuilder0.append('=');
            if(v5 < 0) {
                throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + v5).toString());
            }
            int v9 = this.l;
            if(v5 >= v9) {
                throw new IllegalArgumentException(("Expected index to be within 0..size()-1, but was " + v5).toString());
            }
            if(this.i) {
                long[] arr_v2 = this.j;
                Object[] arr_object2 = this.k;
                int v11 = 0;
                for(int v10 = 0; v10 < v9; ++v10) {
                    Object object3 = arr_object2[v10];
                    if(object3 != object0) {
                        if(v10 != v11) {
                            arr_v2[v11] = arr_v2[v10];
                            arr_object2[v11] = object3;
                            arr_object2[v10] = null;
                        }
                        ++v11;
                    }
                }
                this.i = false;
                this.l = v11;
            }
            Object object4 = this.k[v5];
            if(object4 == stringBuilder0) {
                stringBuilder0.append("(this Map)");
            }
            else {
                stringBuilder0.append(object4);
            }
        }
        stringBuilder0.append('}');
        String s = stringBuilder0.toString();
        i.d(s, "StringBuilder(capacity).…builderAction).toString()");
        return s;
    }
}

