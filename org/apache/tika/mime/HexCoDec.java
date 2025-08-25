package org.apache.tika.mime;

public class HexCoDec {
    private static final char[] HEX_CHARS;

    static {
        HexCoDec.HEX_CHARS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public static byte[] decode(String s) {
        return HexCoDec.decode(s.toCharArray());
    }

    public static byte[] decode(char[] arr_c) {
        return HexCoDec.decode(arr_c, 0, arr_c.length);
    }

    public static byte[] decode(char[] arr_c, int v, int v1) {
        if((v1 & 1) != 0) {
            throw new IllegalArgumentException("Length must be even");
        }
        byte[] arr_b = new byte[v1 / 2];
        for(int v2 = 0; v2 < v1 / 2; ++v2) {
            int v3 = v + 1;
            int v4 = HexCoDec.hexCharToNibble(arr_c[v]);
            v += 2;
            arr_b[v2] = (byte)(v4 * 16 + HexCoDec.hexCharToNibble(arr_c[v3]));
        }
        return arr_b;
    }

    public static char[] encode(byte[] arr_b) {
        return HexCoDec.encode(arr_b, 0, arr_b.length);
    }

    public static char[] encode(byte[] arr_b, int v, int v1) {
        char[] arr_c = new char[v1 * 2];
        int v2 = 0;
        int v3 = 0;
        while(v2 < v1) {
            int v4 = arr_b[v];
            int v5 = v3 + 1;
            arr_c[v3] = HexCoDec.HEX_CHARS[(v4 & 0xFF) >> 4];
            v3 += 2;
            arr_c[v5] = HexCoDec.HEX_CHARS[v4 & 15];
            ++v2;
            ++v;
        }
        return arr_c;
    }

    private static int hexCharToNibble(char c) {
        if(c >= 0x30 && c <= 57) {
            return c - 0x30;
        }
        if(c >= 97 && c <= 102) {
            return c - 87;
        }
        if(c < 65 || c > 70) {
            throw new IllegalArgumentException("Not a hex char - \'" + c + "\'");
        }
        return c - 55;
    }
}

