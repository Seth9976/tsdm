package com.google.protobuf;

import P.i;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class y extends Enum {
    public final int i;
    public static final enum y j;
    public static final enum y k;
    public static final y[] l;
    public static final y[] m;

    static {
        y y0 = new y("DOUBLE", 0, 0, 1, T.n);
        y y1 = new y("FLOAT", 1, 1, 1, T.m);
        y y2 = new y("INT64", 2, 2, 1, T.l);
        y y3 = new y("UINT64", 3, 3, 1, T.l);
        y y4 = new y("INT32", 4, 4, 1, T.k);
        y y5 = new y("FIXED64", 5, 5, 1, T.l);
        y y6 = new y("FIXED32", 6, 6, 1, T.k);
        y y7 = new y("BOOL", 7, 7, 1, T.o);
        y y8 = new y("STRING", 8, 8, 1, T.p);
        y y9 = new y("MESSAGE", 9, 9, 1, T.s);
        y y10 = new y("BYTES", 10, 10, 1, T.q);
        y y11 = new y("UINT32", 11, 11, 1, T.k);
        y y12 = new y("ENUM", 12, 12, 1, T.r);
        y y13 = new y("SFIXED32", 13, 13, 1, T.k);
        y y14 = new y("SFIXED64", 14, 14, 1, T.l);
        y y15 = new y("SINT32", 15, 15, 1, T.k);
        y y16 = new y("SINT64", 16, 16, 1, T.l);
        y y17 = new y("GROUP", 17, 17, 1, T.s);
        y y18 = new y("DOUBLE_LIST", 18, 18, 2, T.n);
        y y19 = new y("FLOAT_LIST", 19, 19, 2, T.m);
        y y20 = new y("INT64_LIST", 20, 20, 2, T.l);
        y y21 = new y("UINT64_LIST", 21, 21, 2, T.l);
        y y22 = new y("INT32_LIST", 22, 22, 2, T.k);
        y y23 = new y("FIXED64_LIST", 23, 23, 2, T.l);
        y y24 = new y("FIXED32_LIST", 24, 24, 2, T.k);
        y y25 = new y("BOOL_LIST", 25, 25, 2, T.o);
        y y26 = new y("STRING_LIST", 26, 26, 2, T.p);
        y y27 = new y("MESSAGE_LIST", 27, 27, 2, T.s);
        y y28 = new y("BYTES_LIST", 28, 28, 2, T.q);
        y y29 = new y("UINT32_LIST", 29, 29, 2, T.k);
        y y30 = new y("ENUM_LIST", 30, 30, 2, T.r);
        y y31 = new y("SFIXED32_LIST", 0x1F, 0x1F, 2, T.k);
        y y32 = new y("SFIXED64_LIST", 0x20, 0x20, 2, T.l);
        y y33 = new y("SINT32_LIST", 33, 33, 2, T.k);
        y y34 = new y("SINT64_LIST", 34, 34, 2, T.l);
        y.j = new y("DOUBLE_LIST_PACKED", 35, 35, 3, T.n);
        y y35 = new y("FLOAT_LIST_PACKED", 36, 36, 3, T.m);
        y y36 = new y("INT64_LIST_PACKED", 37, 37, 3, T.l);
        y y37 = new y("UINT64_LIST_PACKED", 38, 38, 3, T.l);
        y y38 = new y("INT32_LIST_PACKED", 39, 39, 3, T.k);
        y y39 = new y("FIXED64_LIST_PACKED", 40, 40, 3, T.l);
        y y40 = new y("FIXED32_LIST_PACKED", 41, 41, 3, T.k);
        y y41 = new y("BOOL_LIST_PACKED", 42, 42, 3, T.o);
        y y42 = new y("UINT32_LIST_PACKED", 43, 43, 3, T.k);
        y y43 = new y("ENUM_LIST_PACKED", 44, 44, 3, T.r);
        y y44 = new y("SFIXED32_LIST_PACKED", 45, 45, 3, T.k);
        y y45 = new y("SFIXED64_LIST_PACKED", 46, 46, 3, T.l);
        y y46 = new y("SINT32_LIST_PACKED", 0x2F, 0x2F, 3, T.k);
        y.k = new y("SINT64_LIST_PACKED", 0x30, 0x30, 3, T.l);
        y.m = new y[]{y0, y1, y2, y3, y4, y5, y6, y7, y8, y9, y10, y11, y12, y13, y14, y15, y16, y17, y18, y19, y20, y21, y22, y23, y24, y25, y26, y27, y28, y29, y30, y31, y32, y33, y34, y.j, y35, y36, y37, y38, y39, y40, y41, y42, y43, y44, y45, y46, y.k, new y("GROUP_LIST", 49, 49, 2, T.s), new y("MAP", 50, 50, 4, T.j)};
        y[] arr_y = (y[])y.m.clone();
        y.l = new y[arr_y.length];
        for(int v = 0; v < arr_y.length; ++v) {
            y y47 = arr_y[v];
            y.l[y47.i] = y47;
        }
    }

    public y(String s, int v, int v1, int v2, T t0) {
        super(s, v);
        this.i = v1;
        switch(i.b(v2)) {
            case 1: {
                t0.getClass();
                break;
            }
            case 3: {
                t0.getClass();
            }
        }
        if(v2 == 1) {
            t0.ordinal();
        }
    }

    public static y valueOf(String s) {
        return (y)Enum.valueOf(y.class, s);
    }

    public static y[] values() [...] // Inlined contents
}

