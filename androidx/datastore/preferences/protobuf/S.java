package androidx.datastore.preferences.protobuf;

import P.i;

// 部分失败：枚举糖化
// 枚举按原样呈现，而不是糖化为Java 5枚举。
public final class s extends Enum {
    public final int i;
    public static final enum s j;
    public static final enum s k;
    public static final s[] l;
    public static final s[] m;

    static {
        s s0 = new s("DOUBLE", 0, 0, 1, B.n);
        s s1 = new s("FLOAT", 1, 1, 1, B.m);
        s s2 = new s("INT64", 2, 2, 1, B.l);
        s s3 = new s("UINT64", 3, 3, 1, B.l);
        s s4 = new s("INT32", 4, 4, 1, B.k);
        s s5 = new s("FIXED64", 5, 5, 1, B.l);
        s s6 = new s("FIXED32", 6, 6, 1, B.k);
        s s7 = new s("BOOL", 7, 7, 1, B.o);
        s s8 = new s("STRING", 8, 8, 1, B.p);
        s s9 = new s("MESSAGE", 9, 9, 1, B.s);
        s s10 = new s("BYTES", 10, 10, 1, B.q);
        s s11 = new s("UINT32", 11, 11, 1, B.k);
        s s12 = new s("ENUM", 12, 12, 1, B.r);
        s s13 = new s("SFIXED32", 13, 13, 1, B.k);
        s s14 = new s("SFIXED64", 14, 14, 1, B.l);
        s s15 = new s("SINT32", 15, 15, 1, B.k);
        s s16 = new s("SINT64", 16, 16, 1, B.l);
        s s17 = new s("GROUP", 17, 17, 1, B.s);
        s s18 = new s("DOUBLE_LIST", 18, 18, 2, B.n);
        s s19 = new s("FLOAT_LIST", 19, 19, 2, B.m);
        s s20 = new s("INT64_LIST", 20, 20, 2, B.l);
        s s21 = new s("UINT64_LIST", 21, 21, 2, B.l);
        s s22 = new s("INT32_LIST", 22, 22, 2, B.k);
        s s23 = new s("FIXED64_LIST", 23, 23, 2, B.l);
        s s24 = new s("FIXED32_LIST", 24, 24, 2, B.k);
        s s25 = new s("BOOL_LIST", 25, 25, 2, B.o);
        s s26 = new s("STRING_LIST", 26, 26, 2, B.p);
        s s27 = new s("MESSAGE_LIST", 27, 27, 2, B.s);
        s s28 = new s("BYTES_LIST", 28, 28, 2, B.q);
        s s29 = new s("UINT32_LIST", 29, 29, 2, B.k);
        s s30 = new s("ENUM_LIST", 30, 30, 2, B.r);
        s s31 = new s("SFIXED32_LIST", 0x1F, 0x1F, 2, B.k);
        s s32 = new s("SFIXED64_LIST", 0x20, 0x20, 2, B.l);
        s s33 = new s("SINT32_LIST", 33, 33, 2, B.k);
        s s34 = new s("SINT64_LIST", 34, 34, 2, B.l);
        s.j = new s("DOUBLE_LIST_PACKED", 35, 35, 3, B.n);
        s s35 = new s("FLOAT_LIST_PACKED", 36, 36, 3, B.m);
        s s36 = new s("INT64_LIST_PACKED", 37, 37, 3, B.l);
        s s37 = new s("UINT64_LIST_PACKED", 38, 38, 3, B.l);
        s s38 = new s("INT32_LIST_PACKED", 39, 39, 3, B.k);
        s s39 = new s("FIXED64_LIST_PACKED", 40, 40, 3, B.l);
        s s40 = new s("FIXED32_LIST_PACKED", 41, 41, 3, B.k);
        s s41 = new s("BOOL_LIST_PACKED", 42, 42, 3, B.o);
        s s42 = new s("UINT32_LIST_PACKED", 43, 43, 3, B.k);
        s s43 = new s("ENUM_LIST_PACKED", 44, 44, 3, B.r);
        s s44 = new s("SFIXED32_LIST_PACKED", 45, 45, 3, B.k);
        s s45 = new s("SFIXED64_LIST_PACKED", 46, 46, 3, B.l);
        s s46 = new s("SINT32_LIST_PACKED", 0x2F, 0x2F, 3, B.k);
        s.k = new s("SINT64_LIST_PACKED", 0x30, 0x30, 3, B.l);
        s.m = new s[]{s0, s1, s2, s3, s4, s5, s6, s7, s8, s9, s10, s11, s12, s13, s14, s15, s16, s17, s18, s19, s20, s21, s22, s23, s24, s25, s26, s27, s28, s29, s30, s31, s32, s33, s34, s.j, s35, s36, s37, s38, s39, s40, s41, s42, s43, s44, s45, s46, s.k, new s("GROUP_LIST", 49, 49, 2, B.s), new s("MAP", 50, 50, 4, B.j)};
        s[] arr_s = (s[])s.m.clone();
        s.l = new s[arr_s.length];
        for(int v = 0; v < arr_s.length; ++v) {
            s s47 = arr_s[v];
            s.l[s47.i] = s47;
        }
    }

    public s(String s, int v, int v1, int v2, B b0) {
        super(s, v);
        this.i = v1;
        switch(i.b(v2)) {
            case 1: {
                b0.getClass();
                break;
            }
            case 3: {
                b0.getClass();
            }
        }
        if(v2 == 1) {
            b0.ordinal();
        }
    }

    public static s valueOf(String s) {
        return (s)Enum.valueOf(s.class, s);
    }

    public static s[] values() [...] // Inlined contents
}

