package androidx.datastore.preferences.protobuf;

import E1.C;
import android.support.v4.media.session.a;
import java.util.Arrays;

public final class k0 extends a {
    public final int b;

    public k0(int v) {
        this.b = v;
        super();
    }

    @Override  // android.support.v4.media.session.a
    public final String r(byte[] arr_b, int v, int v1) {
        if(this.b != 0) {
            String s = new String(arr_b, v, v1, y.a);
            if(s.indexOf(0xFFFD) >= 0 && !Arrays.equals(s.getBytes(y.a), Arrays.copyOfRange(arr_b, v, v1 + v))) {
                throw A.a();
            }
            return s;
        }
        if((v | v1 | arr_b.length - v - v1) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", ((int)arr_b.length), v, v1));
        }
        int v2 = v + v1;
        char[] arr_c = new char[v1];
        int v3;
        for(v3 = 0; v < v2; ++v3) {
            int v4 = arr_b[v];
            if(v4 < 0) {
                break;
            }
            ++v;
            arr_c[v3] = (char)v4;
        }
        while(v < v2) {
            int v5 = v + 1;
            int v6 = arr_b[v];
            if(v6 >= 0) {
                int v7 = v3 + 1;
                arr_c[v3] = (char)v6;
                while(v5 < v2) {
                    int v8 = arr_b[v5];
                    if(v8 < 0) {
                        break;
                    }
                    ++v5;
                    arr_c[v7] = (char)v8;
                    ++v7;
                }
                v3 = v7;
                v = v5;
                continue;
            }
            if(v6 < 0xFFFFFFE0) {
                if(v5 < v2) {
                    v += 2;
                    int v9 = arr_b[v5];
                    if(v6 < -62 || C.S(((byte)v9))) {
                        throw A.a();
                    }
                    arr_c[v3] = (char)(v9 & 0x3F | (v6 & 0x1F) << 6);
                    ++v3;
                    continue;
                }
            }
            else if(v6 < -16) {
                if(v5 < v2 - 1) {
                    int v10 = v + 2;
                    int v11 = arr_b[v5];
                    v += 3;
                    int v12 = arr_b[v10];
                    if(C.S(((byte)v11)) || v6 == 0xFFFFFFE0 && v11 < 0xFFFFFFA0 || v6 == -19 && v11 >= 0xFFFFFFA0 || C.S(((byte)v12))) {
                        throw A.a();
                    }
                    arr_c[v3] = (char)((v11 & 0x3F) << 6 | (v6 & 15) << 12 | v12 & 0x3F);
                    ++v3;
                    continue;
                }
            }
            else if(v5 < v2 - 2) {
                int v13 = arr_b[v5];
                int v14 = v + 3;
                int v15 = arr_b[v + 2];
                v += 4;
                int v16 = arr_b[v14];
                if(C.S(((byte)v13)) || v13 + 0x70 + (v6 << 28) >> 30 != 0 || C.S(((byte)v15)) || C.S(((byte)v16))) {
                    throw A.a();
                }
                int v17 = (v13 & 0x3F) << 12 | (v6 & 7) << 18 | (v15 & 0x3F) << 6 | v16 & 0x3F;
                arr_c[v3] = (char)((v17 >>> 10) + 0xD7C0);
                arr_c[v3 + 1] = (char)((v17 & 0x3FF) + 0xDC00);
                v3 += 2;
                continue;
            }
            throw A.a();
        }
        return new String(arr_c, 0, v3);
    }

    @Override  // android.support.v4.media.session.a
    public final int w(String s, byte[] arr_b, int v, int v1) {
        long v8;
        if(this.b != 0) {
            long v2 = (long)v;
            long v3 = ((long)v1) + v2;
            int v4 = s.length();
            if(v4 > v1 || arr_b.length - v1 < v) {
                throw new ArrayIndexOutOfBoundsException("Failed writing " + s.charAt(v4 - 1) + " at index " + (v + v1));
            }
            int v5 = 0;
            while(v5 < v4) {
                int v6 = s.charAt(v5);
                if(v6 >= 0x80) {
                    break;
                }
                j0.j(arr_b, v2, ((byte)v6));
                ++v5;
                ++v2;
            }
            if(v5 != v4) {
                while(v5 < v4) {
                    int v7 = s.charAt(v5);
                    if(v7 < 0x80 && v2 < v3) {
                        j0.j(arr_b, v2, ((byte)v7));
                        v8 = v3;
                        ++v2;
                    }
                    else if(v7 < 0x800 && v2 <= v3 - 2L) {
                        long v9 = v2 + 1L;
                        j0.j(arr_b, v2, ((byte)(v7 >>> 6 | 960)));
                        v2 += 2L;
                        j0.j(arr_b, v9, ((byte)(v7 & 0x3F | 0x80)));
                        v8 = v3;
                    }
                    else if(v7 >= 0xD800 && 0xDFFF >= v7 || v2 > v3 - 3L) {
                        v8 = v3;
                        if(v2 > v8 - 4L) {
                            goto label_54;
                        }
                        if(v5 + 1 == v4) {
                            throw new l0(v5 - 1, v4);
                        }
                        int v11 = s.charAt(v5 + 1);
                        if(!Character.isSurrogatePair(((char)v7), ((char)v11))) {
                            goto label_52;
                        }
                        int v12 = Character.toCodePoint(((char)v7), ((char)v11));
                        j0.j(arr_b, v2, ((byte)(v12 >>> 18 | 0xF0)));
                        j0.j(arr_b, v2 + 1L, ((byte)(v12 >>> 12 & 0x3F | 0x80)));
                        long v13 = v2 + 3L;
                        j0.j(arr_b, v2 + 2L, ((byte)(v12 >>> 6 & 0x3F | 0x80)));
                        v2 += 4L;
                        j0.j(arr_b, v13, ((byte)(v12 & 0x3F | 0x80)));
                        ++v5;
                    }
                    else {
                        j0.j(arr_b, v2, ((byte)(v7 >>> 12 | 480)));
                        v8 = v3;
                        long v10 = v2 + 2L;
                        j0.j(arr_b, v2 + 1L, ((byte)(v7 >>> 6 & 0x3F | 0x80)));
                        v2 += 3L;
                        j0.j(arr_b, v10, ((byte)(v7 & 0x3F | 0x80)));
                    }
                    ++v5;
                    v3 = v8;
                    continue;
                label_52:
                    ++v5;
                    throw new l0(v5 - 1, v4);
                label_54:
                    if(0xD800 <= v7 && v7 <= 0xDFFF && (v5 + 1 == v4 || !Character.isSurrogatePair(((char)v7), s.charAt(v5 + 1)))) {
                        throw new l0(v5, v4);
                    }
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char)v7) + " at index " + v2);
                }
            }
            return (int)v2;
        }
        int v14 = s.length();
        int v15 = v1 + v;
        int v16;
        for(v16 = 0; v16 < v14; ++v16) {
            int v17 = v16 + v;
            if(v17 >= v15) {
                break;
            }
            int v18 = s.charAt(v16);
            if(v18 >= 0x80) {
                break;
            }
            arr_b[v17] = (byte)v18;
        }
        if(v16 == v14) {
            return v + v14;
        }
        int v19 = v + v16;
        while(v16 < v14) {
            int v20 = s.charAt(v16);
            if(v20 < 0x80 && v19 < v15) {
                arr_b[v19] = (byte)v20;
                ++v19;
            }
            else if(v20 < 0x800 && v19 <= v15 - 2) {
                int v21 = v19 + 1;
                arr_b[v19] = (byte)(v20 >>> 6 | 960);
                v19 += 2;
                arr_b[v21] = (byte)(v20 & 0x3F | 0x80);
            }
            else if(v20 >= 0xD800 && 0xDFFF >= v20 || v19 > v15 - 3) {
                if(v19 > v15 - 4) {
                    goto label_108;
                }
                if(v16 + 1 == s.length()) {
                    throw new l0(v16 - 1, v14);
                }
                int v23 = s.charAt(v16 + 1);
                if(!Character.isSurrogatePair(((char)v20), ((char)v23))) {
                    goto label_106;
                }
                int v24 = Character.toCodePoint(((char)v20), ((char)v23));
                arr_b[v19] = (byte)(v24 >>> 18 | 0xF0);
                arr_b[v19 + 1] = (byte)(v24 >>> 12 & 0x3F | 0x80);
                int v25 = v19 + 3;
                arr_b[v19 + 2] = (byte)(v24 >>> 6 & 0x3F | 0x80);
                v19 += 4;
                arr_b[v25] = (byte)(v24 & 0x3F | 0x80);
                ++v16;
            }
            else {
                arr_b[v19] = (byte)(v20 >>> 12 | 480);
                int v22 = v19 + 2;
                arr_b[v19 + 1] = (byte)(v20 >>> 6 & 0x3F | 0x80);
                v19 += 3;
                arr_b[v22] = (byte)(v20 & 0x3F | 0x80);
            }
            ++v16;
            continue;
        label_106:
            ++v16;
            throw new l0(v16 - 1, v14);
        label_108:
            if(0xD800 <= v20 && v20 <= 0xDFFF && (v16 + 1 == s.length() || !Character.isSurrogatePair(((char)v20), s.charAt(v16 + 1)))) {
                throw new l0(v16, v14);
            }
            throw new ArrayIndexOutOfBoundsException("Failed writing " + ((char)v20) + " at index " + v19);
        }
        return v19;
    }
}

