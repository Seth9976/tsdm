package org.apache.tika.io;

import java.util.HashSet;
import java.util.Locale;
import java.util.regex.Pattern;

public class FilenameUtils {
    private static final Pattern ASCII_NUMERIC;
    private static final HashSet RESERVED;
    public static final char[] RESERVED_FILENAME_CHARACTERS;

    static {
        char[] arr_c = {'\u0000', '\u0001', '\u0002', '\u0003', '\u0004', '\u0005', '\u0006', '\u0007', '\b', '\t', '\n', '\u000B', '\f', '\r', '\u000E', '\u000F', '\u0010', '\u0011', '\u0012', '\u0013', '\u0014', '\u0015', '\u0016', '\u0017', '\u0018', '\u0019', '\u001A', '\u001B', '\u001C', '\u001D', '\u001E', '\u001F', '?', ':', '*', '<', '>', '|'};
        FilenameUtils.RESERVED_FILENAME_CHARACTERS = arr_c;
        FilenameUtils.RESERVED = new HashSet(38);
        for(int v = 0; v < 38; ++v) {
            FilenameUtils.RESERVED.add(Character.valueOf(arr_c[v]));
        }
        FilenameUtils.ASCII_NUMERIC = Pattern.compile("\\A\\.(?i)[a-z0-9]{1,5}\\Z");
    }

    public static String getName(String s) {
        if(s != null && !s.isEmpty()) {
            String s1 = s.substring(Math.max(s.lastIndexOf(":"), Math.max(s.lastIndexOf("/"), s.lastIndexOf("\\"))) + 1);
            return s1.equals("..") || s1.equals(".") ? "" : s1;
        }
        return "";
    }

    public static String getSuffixFromPath(String s) {
        String s1 = FilenameUtils.getName(s);
        int v = s1.lastIndexOf(".");
        if(v > -1 && s1.length() - v < 6) {
            String s2 = s1.substring(v);
            return FilenameUtils.ASCII_NUMERIC.matcher(s2).matches() ? s2 : "";
        }
        return "";
    }

    public static String normalize(String s) {
        if(s == null) {
            throw new IllegalArgumentException("name cannot be null");
        }
        StringBuilder stringBuilder0 = new StringBuilder();
        char[] arr_c = s.toCharArray();
        for(int v = 0; v < arr_c.length; ++v) {
            int v1 = arr_c[v];
            if(FilenameUtils.RESERVED.contains(Character.valueOf(((char)v1)))) {
                stringBuilder0.append('%');
                stringBuilder0.append((v1 >= 16 ? "" : "0"));
                stringBuilder0.append(Integer.toHexString(v1).toUpperCase(Locale.ROOT));
            }
            else {
                stringBuilder0.append(((char)v1));
            }
        }
        return stringBuilder0.toString();
    }
}

