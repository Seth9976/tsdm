package X2;

import N2.m;
import Y2.a;
import java.io.Serializable;
import java.util.Arrays;
import n1.j;
import s3.h;
import z1.i;

public class b implements Serializable, Comparable {
    public final byte[] i;
    public transient int j;
    public transient String k;
    public static final b l;

    static {
        b.l = new b(new byte[0]);
    }

    public b(byte[] arr_b) {
        i.e(arr_b, "data");
        super();
        this.i = arr_b;
    }

    public final int a(b b0) {
        i.e(b0, "other");
        int v = this.b();
        int v1 = b0.b();
        int v2 = Math.min(v, v1);
        int v3 = 0;
        while(v3 < v2) {
            int v4 = this.g(v3) & 0xFF;
            int v5 = b0.g(v3) & 0xFF;
            if(v4 == v5) {
                ++v3;
                continue;
            }
            return v4 >= v5 ? 1 : -1;
        }
        if(v == v1) {
            return 0;
        }
        return v >= v1 ? 1 : -1;
    }

    public int b() {
        return this.i.length;
    }

    public String c() {
        byte[] arr_b = this.i;
        char[] arr_c = new char[arr_b.length * 2];
        int v1 = 0;
        for(int v = 0; v < arr_b.length; ++v) {
            int v2 = arr_b[v];
            int v3 = v1 + 1;
            arr_c[v1] = a.a[v2 >> 4 & 15];
            v1 += 2;
            arr_c[v3] = a.a[v2 & 15];
        }
        return new String(arr_c);
    }

    @Override
    public final int compareTo(Object object0) {
        return this.a(((b)object0));
    }

    public int d(byte[] arr_b, int v) {
        i.e(arr_b, "other");
        byte[] arr_b1 = this.i;
        int v1 = arr_b1.length - arr_b.length;
        int v2 = Math.max(v, 0);
        if(v2 <= v1) {
            while(true) {
                if(h.b(v2, 0, arr_b.length, arr_b1, arr_b)) {
                    return v2;
                }
                if(v2 == v1) {
                    break;
                }
                ++v2;
            }
        }
        return -1;
    }

    public static int e(b b0, b b1) {
        b0.getClass();
        i.e(b1, "other");
        return b0.d(b1.i, 0);
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return object0 == this || object0 instanceof b && (((b)object0).b() == this.i.length && ((b)object0).j(0, 0, this.i.length, this.i));
    }

    public byte[] f() {
        return this.i;
    }

    public byte g(int v) {
        return this.i[v];
    }

    public int h(byte[] arr_b) {
        i.e(arr_b, "other");
        byte[] arr_b1 = this.i;
        for(int v = Math.min(this.b(), arr_b1.length - arr_b.length); -1 < v; --v) {
            if(h.b(v, 0, arr_b.length, arr_b1, arr_b)) {
                return v;
            }
        }
        return -1;
    }

    @Override
    public int hashCode() {
        int v = this.j;
        if(v != 0) {
            return v;
        }
        int v1 = Arrays.hashCode(this.i);
        this.j = v1;
        return v1;
    }

    public static int i(b b0, b b1) {
        b0.getClass();
        i.e(b1, "other");
        return b0.h(b1.i);
    }

    public boolean j(int v, int v1, int v2, byte[] arr_b) {
        i.e(arr_b, "other");
        return v >= 0 && (v <= this.i.length - v2 && v1 >= 0 && v1 <= arr_b.length - v2 && h.b(v, v1, v2, this.i, arr_b));
    }

    public boolean k(int v, b b0, int v1) {
        i.e(b0, "other");
        return b0.j(0, v, v1, this.i);
    }

    public b l(int v, int v1) {
        if(v1 == 0xB669FD2E) {
            v1 = this.b();
        }
        if(v < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] arr_b = this.i;
        if(v1 > arr_b.length) {
            throw new IllegalArgumentException(("endIndex > length(" + arr_b.length + ')').toString());
        }
        if(v1 - v < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if(v == 0 && v1 == arr_b.length) {
            return this;
        }
        j.d(v1, arr_b.length);
        byte[] arr_b1 = Arrays.copyOfRange(arr_b, v, v1);
        i.d(arr_b1, "copyOfRange(...)");
        return new b(arr_b1);
    }

    public static b m(b b0, int v, int v1, int v2) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = 0xB669FD2E;
        }
        return b0.l(v, v1);
    }

    public final String n() {
        String s = this.k;
        if(s == null) {
            byte[] arr_b = this.f();
            i.e(arr_b, "<this>");
            String s1 = new String(arr_b, N2.a.a);
            this.k = s1;
            return s1;
        }
        return s;
    }

    public void o(X2.a a0, int v) {
        i.e(a0, "buffer");
        a0.n(this.i, 0, v);
    }

    @Override
    public String toString() {
        b b0;
        byte[] arr_b = this.i;
        if(arr_b.length == 0) {
            return "[size=0]";
        }
        int v = 0;
        int v1 = 0;
        int v2 = 0;
    label_6:
        while(v < arr_b.length) {
            int v3 = arr_b[v];
            if(v3 >= 0) {
                int v4 = v2 + 1;
                if(v2 == 0x40) {
                    break;
                }
                if((v3 == 10 || v3 == 13 || (v3 < 0 || v3 >= 0x20) && (0x7F > v3 || v3 >= 0xA0)) && v3 != 0xFFFD) {
                    v1 += (v3 >= 0x10000 ? 2 : 1);
                    ++v;
                    while(true) {
                        v2 = v4;
                        if(v >= arr_b.length) {
                            continue label_6;
                        }
                        int v5 = arr_b[v];
                        if(v5 < 0) {
                            continue label_6;
                        }
                        ++v;
                        v4 = v2 + 1;
                        if(v2 == 0x40) {
                            break label_6;
                        }
                        if(v5 != 10 && v5 != 13 && (v5 >= 0 && v5 < 0x20 || 0x7F <= v5 && v5 < 0xA0) || v5 == 0xFFFD) {
                            break;
                        }
                        v1 += (v5 >= 0x10000 ? 2 : 1);
                    }
                }
                v1 = -1;
                break;
            }
            if(v3 >> 5 != -2) {
                if(v3 >> 4 != -2) {
                    if(v3 >> 3 != -2) {
                        if(v2 != 0x40) {
                            v1 = -1;
                        }
                    }
                    else if(arr_b.length > v + 3) {
                        int v11 = arr_b[v + 1];
                        if((v11 & 0xC0) == 0x80) {
                            int v12 = arr_b[v + 2];
                            if((v12 & 0xC0) == 0x80) {
                                int v13 = arr_b[v + 3];
                                if((v13 & 0xC0) == 0x80) {
                                    int v14 = v13 ^ 0x381F80 ^ v12 << 6 ^ v11 << 12 ^ v3 << 18;
                                    if(v14 <= 0x10FFFF) {
                                        if(0xD800 > v14 || v14 >= 0xE000) {
                                            if(v14 >= 0x10000) {
                                                if(v2 != 0x40) {
                                                    if(v14 != 10 && v14 != 13 && (v14 >= 0 && v14 < 0x20 || 0x7F <= v14 && v14 < 0xA0) || v14 == 0xFFFD) {
                                                        v1 = -1;
                                                    }
                                                    else {
                                                        v1 += 2;
                                                        v += 4;
                                                        ++v2;
                                                        continue;
                                                    }
                                                }
                                            }
                                            else if(v2 != 0x40) {
                                                v1 = -1;
                                            }
                                        }
                                        else if(v2 != 0x40) {
                                            v1 = -1;
                                        }
                                    }
                                    else if(v2 != 0x40) {
                                        v1 = -1;
                                    }
                                }
                                else if(v2 != 0x40) {
                                    v1 = -1;
                                }
                            }
                            else if(v2 != 0x40) {
                                v1 = -1;
                            }
                        }
                        else if(v2 != 0x40) {
                            v1 = -1;
                        }
                    }
                    else if(v2 != 0x40) {
                        v1 = -1;
                    }
                }
                else if(arr_b.length > v + 2) {
                    int v8 = arr_b[v + 1];
                    if((v8 & 0xC0) == 0x80) {
                        int v9 = arr_b[v + 2];
                        if((v9 & 0xC0) == 0x80) {
                            int v10 = v9 ^ 0xFFFE1F80 ^ v8 << 6 ^ v3 << 12;
                            if(v10 >= 0x800) {
                                if(0xD800 > v10 || v10 >= 0xE000) {
                                    if(v2 != 0x40) {
                                        if(v10 != 10 && v10 != 13 && (v10 >= 0 && v10 < 0x20 || 0x7F <= v10 && v10 < 0xA0) || v10 == 0xFFFD) {
                                            v1 = -1;
                                        }
                                        else {
                                            v1 += (v10 >= 0x10000 ? 2 : 1);
                                            v += 3;
                                            ++v2;
                                            continue;
                                        }
                                    }
                                }
                                else if(v2 != 0x40) {
                                    v1 = -1;
                                }
                            }
                            else if(v2 != 0x40) {
                                v1 = -1;
                            }
                        }
                        else if(v2 != 0x40) {
                            v1 = -1;
                        }
                    }
                    else if(v2 != 0x40) {
                        v1 = -1;
                    }
                }
                else if(v2 != 0x40) {
                    v1 = -1;
                }
            }
            else if(arr_b.length > v + 1) {
                int v6 = arr_b[v + 1];
                if((v6 & 0xC0) == 0x80) {
                    int v7 = v6 ^ 0xF80 ^ v3 << 6;
                    if(v7 >= 0x80) {
                        if(v2 != 0x40) {
                            if(v7 != 10 && v7 != 13 && (v7 >= 0 && v7 < 0x20 || 0x7F <= v7 && v7 < 0xA0) || v7 == 0xFFFD) {
                                v1 = -1;
                            }
                            else {
                                v1 += (v7 >= 0x10000 ? 2 : 1);
                                v += 2;
                                ++v2;
                                continue;
                            }
                        }
                    }
                    else if(v2 != 0x40) {
                        v1 = -1;
                    }
                }
                else if(v2 != 0x40) {
                    v1 = -1;
                }
            }
            else if(v2 != 0x40) {
                v1 = -1;
            }
            break;
        }
        if(v1 == -1) {
            if(arr_b.length <= 0x40) {
                return "[hex=" + this.c() + ']';
            }
            StringBuilder stringBuilder0 = new StringBuilder("[size=");
            stringBuilder0.append(arr_b.length);
            stringBuilder0.append(" hex=");
            if(0x40 > arr_b.length) {
                throw new IllegalArgumentException(("endIndex > length(" + arr_b.length + ')').toString());
            }
            if(0x40 == arr_b.length) {
                b0 = this;
            }
            else {
                j.d(0x40, arr_b.length);
                byte[] arr_b1 = Arrays.copyOfRange(arr_b, 0, 0x40);
                i.d(arr_b1, "copyOfRange(...)");
                b0 = new b(arr_b1);
            }
            stringBuilder0.append(b0.c());
            stringBuilder0.append("…]");
            return stringBuilder0.toString();
        }
        String s = this.n();
        String s1 = s.substring(0, v1);
        i.d(s1, "this as java.lang.String…ing(startIndex, endIndex)");
        String s2 = m.a0(m.a0(m.a0(s1, "\\", "\\\\"), "\n", "\\n"), "\r", "\\r");
        return v1 >= s.length() ? "[text=" + s2 + ']' : "[size=" + arr_b.length + " text=" + s2 + "…]";
    }
}

