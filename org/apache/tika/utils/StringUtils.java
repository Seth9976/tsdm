package org.apache.tika.utils;

import java.util.List;

public class StringUtils {
    public static final String EMPTY = "";
    static int PAD_LIMIT = 10000;
    public static final String SPACE = " ";

    public static boolean isBlank(String s) [...] // 潜在的解密器

    public static boolean isEmpty(CharSequence charSequence0) {
        return charSequence0 == null || charSequence0.length() == 0;
    }

    public static String joinWith(String s, List list0) {
        if(list0.size() == 0) {
            return "";
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        int v = 0;
        for(Object object0: list0) {
            if(v > 0) {
                stringBuilder0.append(s);
            }
            stringBuilder0.append(((String)object0));
            ++v;
        }
        return stringBuilder0.toString();
    }

    public static String leftPad(String s, int v, char c) {
        if(s == null) {
            return null;
        }
        int v1 = v - s.length();
        if(v1 <= 0) {
            return s;
        }
        return v1 <= StringUtils.PAD_LIMIT ? StringUtils.repeat(c, v1) + s : StringUtils.leftPad(s, v, String.valueOf(c));
    }

    public static String leftPad(String s, int v, String s1) {
        if(s == null) {
            return null;
        }
        if(StringUtils.isEmpty(s1)) {
            s1 = " ";
        }
        int v2 = s1.length();
        int v3 = v - s.length();
        if(v3 <= 0) {
            return s;
        }
        if(v2 == 1 && v3 <= StringUtils.PAD_LIMIT) {
            return StringUtils.leftPad(s, v, s1.charAt(0));
        }
        if(v3 == v2) {
            return s1 + s;
        }
        if(v3 < v2) {
            return s1.substring(0, v3) + s;
        }
        char[] arr_c = new char[v3];
        char[] arr_c1 = s1.toCharArray();
        for(int v1 = 0; v1 < v3; ++v1) {
            arr_c[v1] = arr_c1[v1 % v2];
        }
        return new String(arr_c) + s;
    }

    public static String repeat(char c, int v) {
        if(v <= 0) {
            return "";
        }
        char[] arr_c = new char[v];
        for(int v1 = v - 1; v1 >= 0; --v1) {
            arr_c[v1] = c;
        }
        return new String(arr_c);
    }

    public static String repeat(String s, int v) {
        if(s == null) {
            return null;
        }
        if(v <= 0) {
            return "";
        }
        int v2 = s.length();
        if(v != 1 && v2 != 0) {
            if(v2 == 1 && v <= StringUtils.PAD_LIMIT) {
                return StringUtils.repeat(s.charAt(0), v);
            }
            int v3 = v2 * v;
            switch(v2) {
                case 1: {
                    return StringUtils.repeat(s.charAt(0), v);
                }
                case 2: {
                    char c = s.charAt(0);
                    char c1 = s.charAt(1);
                    char[] arr_c = new char[v3];
                    for(int v4 = v * 2 - 2; v4 >= 0; v4 -= 2) {
                        arr_c[v4] = c;
                        arr_c[v4 + 1] = c1;
                    }
                    return new String(arr_c);
                }
                default: {
                    StringBuilder stringBuilder0 = new StringBuilder(v3);
                    for(int v1 = 0; v1 < v; ++v1) {
                        stringBuilder0.append(s);
                    }
                    return stringBuilder0.toString();
                }
            }
        }
        return s;
    }
}

