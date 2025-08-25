package org.apache.tika.utils;

import d2.b;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.charset.Charset;
import java.nio.charset.IllegalCharsetNameException;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CharsetUtils {
    private static final Pattern CHARSET_NAME_PATTERN;
    private static final Map COMMON_CHARSETS;
    private static final Pattern CP_NAME_PATTERN;
    private static final Pattern ISO_NAME_PATTERN;
    private static final Pattern WIN_NAME_PATTERN;
    private static Method getCharsetICU;
    private static Method isSupportedICU;

    static {
        Class class0 = String.class;
        CharsetUtils.CHARSET_NAME_PATTERN = Pattern.compile("[ \\\"]*([^ >,;\\\"]+).*");
        CharsetUtils.ISO_NAME_PATTERN = Pattern.compile(".*8859-(\\d+)");
        CharsetUtils.CP_NAME_PATTERN = Pattern.compile("cp-(\\d+)");
        CharsetUtils.WIN_NAME_PATTERN = Pattern.compile("win-?(\\d+)");
        HashMap hashMap0 = new HashMap();
        CharsetUtils.COMMON_CHARSETS = hashMap0;
        Class class1 = null;
        CharsetUtils.getCharsetICU = null;
        CharsetUtils.isSupportedICU = null;
        CharsetUtils.initCommonCharsets(new String[]{"Big5", "EUC-JP", "EUC-KR", "x-EUC-TW", "GB18030", "IBM855", "IBM866", "ISO-2022-CN", "ISO-2022-JP", "ISO-2022-KR", "ISO-8859-1", "ISO-8859-2", "ISO-8859-3", "ISO-8859-4", "ISO-8859-5", "ISO-8859-6", "ISO-8859-7", "ISO-8859-8", "ISO-8859-9", "ISO-8859-11", "ISO-8859-13", "ISO-8859-15", "KOI8-R", "x-MacCyrillic", "SHIFT_JIS", "UTF-8", "UTF-16BE", "UTF-16LE", "windows-1251", "windows-1252", "windows-1253", "windows-1255"});
        hashMap0.put("iso-8851-1", ((Charset)hashMap0.get("iso-8859-1")));
        hashMap0.put("windows", ((Charset)hashMap0.get("windows-1252")));
        hashMap0.put("koi8r", ((Charset)hashMap0.get("koi8-r")));
        try {
            class1 = CharsetUtils.class.getClassLoader().loadClass("com.ibm.icu.charset.CharsetICU");
        }
        catch(ClassNotFoundException unused_ex) {
        }
        if(class1 != null) {
            try {
                CharsetUtils.getCharsetICU = class1.getMethod("forNameICU", class0);
            }
            catch(Throwable throwable0) {
                throw new RuntimeException(throwable0);
            }
            try {
                CharsetUtils.isSupportedICU = class1.getMethod("isSupported", class0);
            }
            catch(Throwable unused_ex) {
            }
        }
    }

    public static String clean(String s) {
        try {
            return CharsetUtils.forName(s).name();
        }
        catch(IllegalArgumentException unused_ex) {
            return null;
        }
    }

    public static Charset forName(String s) {
        if(s == null) {
            throw new IllegalArgumentException();
        }
        Matcher matcher0 = CharsetUtils.CHARSET_NAME_PATTERN.matcher(s);
        if(!matcher0.matches()) {
            throw new IllegalCharsetNameException(s);
        }
        String s1 = matcher0.group(1);
        String s2 = s1.toLowerCase(Locale.ENGLISH);
        Map map0 = CharsetUtils.COMMON_CHARSETS;
        Charset charset0 = (Charset)map0.get(s2);
        if(charset0 != null) {
            return charset0;
        }
        if("none".equals(s2) || "no".equals(s2)) {
            throw new IllegalCharsetNameException(s1);
        }
        Matcher matcher1 = CharsetUtils.ISO_NAME_PATTERN.matcher(s2);
        Matcher matcher2 = CharsetUtils.CP_NAME_PATTERN.matcher(s2);
        Matcher matcher3 = CharsetUtils.WIN_NAME_PATTERN.matcher(s2);
        if(matcher1.matches()) {
            s1 = b.j("iso-8859-", matcher1.group(1));
            charset0 = (Charset)map0.get(s1);
        }
        else if(matcher2.matches()) {
            s1 = b.j("cp", matcher2.group(1));
            charset0 = (Charset)map0.get(s1);
        }
        else if(matcher3.matches()) {
            s1 = b.j("windows-", matcher3.group(1));
            charset0 = (Charset)map0.get(s1);
        }
        if(charset0 != null) {
            return charset0;
        }
        Method method0 = CharsetUtils.getCharsetICU;
        if(method0 != null) {
            try {
                Charset charset1 = (Charset)method0.invoke(null, s1);
                if(charset1 != null) {
                    return charset1;
                }
            }
            catch(IllegalArgumentException | IllegalAccessException | InvocationTargetException unused_ex) {
            }
        }
        return Charset.forName(s1);
    }

    private static Map initCommonCharsets(String[] arr_s) {
        Map map0 = new HashMap();
        for(int v = 0; v < arr_s.length; ++v) {
            String s = arr_s[v];
            try {
                Charset charset0 = Charset.forName(s);
                CharsetUtils.COMMON_CHARSETS.put(s.toLowerCase(Locale.ENGLISH), charset0);
                for(Object object0: charset0.aliases()) {
                    CharsetUtils.COMMON_CHARSETS.put(((String)object0).toLowerCase(Locale.ENGLISH), charset0);
                }
            }
            catch(IllegalArgumentException unused_ex) {
            }
        }
        return map0;
    }

    public static boolean isSupported(String s) {
        try {
            return CharsetUtils.isSupportedICU == null || !((Boolean)CharsetUtils.isSupportedICU.invoke(null, s)).booleanValue() ? Charset.isSupported(s) : true;
        }
        catch(IllegalCharsetNameException | IllegalArgumentException | Exception unused_ex) {
            return false;
        }
    }
}

