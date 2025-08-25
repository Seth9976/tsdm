package com.google.protobuf;

import E1.C;
import java.nio.ByteBuffer;

public final class j {
    public String a(byte[] arr_b, int v, int v1) {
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
        int v5 = v3;
        while(v < v2) {
            int v6 = v + 1;
            int v7 = arr_b[v];
            if(v7 >= 0) {
                int v8 = v5 + 1;
                arr_c[v5] = (char)v7;
                while(v6 < v2) {
                    int v9 = arr_b[v6];
                    if(v9 < 0) {
                        break;
                    }
                    ++v6;
                    arr_c[v8] = (char)v9;
                    ++v8;
                }
                v5 = v8;
                v = v6;
                continue;
            }
            if(v7 < 0xFFFFFFE0) {
                if(v6 < v2) {
                    v += 2;
                    C.c(((byte)v7), arr_b[v6], arr_c, v5);
                    ++v5;
                    continue;
                }
            }
            else if(v7 >= -16) {
                if(v6 < v2 - 2) {
                    int v11 = arr_b[v6];
                    int v12 = v + 3;
                    int v13 = arr_b[v + 2];
                    v += 4;
                    C.b(((byte)v7), ((byte)v11), ((byte)v13), arr_b[v12], arr_c, v5);
                    v5 += 2;
                    continue;
                }
            }
            else if(v6 < v2 - 1) {
                int v10 = v + 2;
                v += 3;
                C.e(((byte)v7), arr_b[v6], arr_b[v10], arr_c, v5);
                ++v5;
                continue;
            }
            throw S.b();
        }
        return new String(arr_c, 0, v5);
    }

    public static String b(int v, ByteBuffer byteBuffer0, int v1) {
        if((v | v1 | byteBuffer0.limit() - v - v1) < 0) {
            throw new ArrayIndexOutOfBoundsException(String.format("buffer limit=%d, index=%d, limit=%d", byteBuffer0.limit(), v, v1));
        }
        int v2 = v + v1;
        char[] arr_c = new char[v1];
        int v3;
        for(v3 = 0; v < v2; ++v3) {
            int v4 = byteBuffer0.get(v);
            if(v4 < 0) {
                break;
            }
            ++v;
            arr_c[v3] = (char)v4;
        }
        int v5 = v3;
        while(v < v2) {
            int v6 = v + 1;
            int v7 = byteBuffer0.get(v);
            if(v7 >= 0) {
                int v8 = v5 + 1;
                arr_c[v5] = (char)v7;
                while(v6 < v2) {
                    int v9 = byteBuffer0.get(v6);
                    if(v9 < 0) {
                        break;
                    }
                    ++v6;
                    arr_c[v8] = (char)v9;
                    ++v8;
                }
                v5 = v8;
                v = v6;
                continue;
            }
            if(v7 < 0xFFFFFFE0) {
                if(v6 < v2) {
                    v += 2;
                    C.c(((byte)v7), byteBuffer0.get(v6), arr_c, v5);
                    ++v5;
                    continue;
                }
            }
            else if(v7 >= -16) {
                if(v6 < v2 - 2) {
                    int v11 = byteBuffer0.get(v6);
                    int v12 = v + 3;
                    int v13 = byteBuffer0.get(v + 2);
                    v += 4;
                    C.b(((byte)v7), ((byte)v11), ((byte)v13), byteBuffer0.get(v12), arr_c, v5);
                    v5 += 2;
                    continue;
                }
            }
            else if(v6 < v2 - 1) {
                int v10 = v + 2;
                v += 3;
                C.e(((byte)v7), byteBuffer0.get(v6), byteBuffer0.get(v10), arr_c, v5);
                ++v5;
                continue;
            }
            throw S.b();
        }
        return new String(arr_c, 0, v5);
    }

    public boolean c(byte[] arr_b, int v, int v1) {
        while(v < v1 && arr_b[v] >= 0) {
            ++v;
        }
        if(v < v1) {
            while(v < v1) {
                int v2 = v + 1;
                int v3 = arr_b[v];
                if(v3 < 0) {
                    if(v3 < 0xFFFFFFE0) {
                        if(v2 >= v1) {
                            return v3 == 0;
                        }
                        if(v3 >= -62) {
                            v += 2;
                            if(arr_b[v2] <= -65) {
                                continue;
                            }
                            return false;
                        }
                    }
                    else if(v3 < -16) {
                        if(v2 >= v1 - 1) {
                            return G0.a(arr_b, v2, v1) == 0;
                        }
                        int v4 = v + 2;
                        int v5 = arr_b[v2];
                        if(v5 <= -65 && (v3 != 0xFFFFFFE0 || v5 >= 0xFFFFFFA0) && (v3 != -19 || v5 < 0xFFFFFFA0)) {
                            v += 3;
                            if(arr_b[v4] <= -65) {
                                continue;
                            }
                            return false;
                        }
                    }
                    else {
                        if(v2 >= v1 - 2) {
                            return G0.a(arr_b, v2, v1) == 0;
                        }
                        int v6 = arr_b[v2];
                        if(v6 <= -65 && v6 + 0x70 + (v3 << 28) >> 30 == 0) {
                            int v7 = v + 3;
                            if(arr_b[v + 2] <= -65) {
                                v += 4;
                                if(arr_b[v7] > -65) {
                                    return false;
                                }
                                continue;
                            }
                        }
                    }
                    return false;
                }
                v = v2;
            }
        }
        return true;
    }
}

