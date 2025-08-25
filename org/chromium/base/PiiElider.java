package org.chromium.base;

import android.text.TextUtils;
import android.util.Log;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.base.annotations.CalledByNative;
import s3.h;

public class PiiElider {
    public static final Pattern a;
    public static final Pattern b;
    public static final String[] c;
    public static final String[] d;

    static {
        PiiElider.a = Pattern.compile("(\\b|^)(((((http|https|Http|Https|rtsp|Rtsp)://(([a-zA-Z0-9$_.+!*\'(),;?&=-]|(%[a-fA-F0-9]{2})){1,64}(:([a-zA-Z0-9$_.+!*\'(),;?&=-]|(%[a-fA-F0-9]{2})){1,25})?@)?)?(([a-zA-Z0-9\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF]([a-zA-Z0-9\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF-]{0,61}[a-zA-Z0-9\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF]){0,1}\\.)+[a-zA-Z\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF]{2,63}|((25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9])\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[1-9]|0)\\.(25[0-5]|2[0-4][0-9]|[0-1][0-9]{2}|[1-9][0-9]|[0-9])))(:\\d{1,5})?)|([a-zA-Z][a-zA-Z0-9+.-]+://((([a-zA-Z0-9\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF;/?:@&=#~.+!*\'(),_-])|(%[a-fA-F0-9]{2}))+))))(/(([a-zA-Z0-9\u00A0-\uD7FF\uF900-\uFDCF\uFDF0-\uFFEF;/?:@&=#~.+!*\'(),_-])|(%[a-fA-F0-9]{2}))*)?(\\b|$)");
        PiiElider.b = Pattern.compile("\\sat\\s(org\\.chromium|com\\.google|java|android|com\\.android)\\.[^ ]+.|\\(chromium-[^\\.]+\\.aab[^:]+:\\d+\\)|Caused by: java\\.lang\\.(ClassNotFoundException|NoClassDefFoundError):");
        Pattern.compile("([0-9a-fA-F]{2}[-:]+){5}[0-9a-fA-F]{2}");
        Pattern.compile("\\[\\w*:CONSOLE.*\\].*");
        PiiElider.c = new String[]{"org.chromium.", "com.google.", "com.chrome."};
        PiiElider.d = new String[]{"android.", "com.android.", "dalvik.", "java.", "javax.", "org.apache.", "org.json.", "org.w3c.dom.", "org.xml.", "org.xmlpull.", "System."};
    }

    public static String a(String s) {
        if(PiiElider.b.matcher(s).find()) {
            return s;
        }
        StringBuilder stringBuilder0 = new StringBuilder(s);
        Pattern pattern0 = PiiElider.a;
        Matcher matcher0 = pattern0.matcher(stringBuilder0);
        int v = 0;
        while(matcher0.find(v)) {
            int v1 = matcher0.start();
            int v2 = matcher0.end();
            String s1 = stringBuilder0.substring(v1, v2);
            String[] arr_s = PiiElider.c;
            int v3 = 0;
            while(v3 < arr_s.length) {
                if(s1.startsWith(arr_s[v3])) {
                    goto label_32;
                }
                ++v3;
            }
            String[] arr_s1 = PiiElider.d;
            int v4 = 0;
            while(v4 < arr_s1.length) {
                if(s1.startsWith(arr_s1[v4])) {
                    goto label_32;
                }
                ++v4;
            }
            try {
                Class.forName(s1, false, h.g.getClassLoader());
            }
            catch(Throwable unused_ex) {
                int v5 = s1.lastIndexOf(".");
                if(v5 != -1) {
                    try {
                        Class.forName(s1.substring(0, v5), false, h.g.getClassLoader());
                        goto label_32;
                    }
                    catch(Throwable unused_ex) {
                    }
                }
                stringBuilder0.replace(v1, v2, "HTTP://WEBADDRESS.ELIDED");
                v = v1 + 24;
                matcher0 = pattern0.matcher(stringBuilder0);
                continue;
            }
        label_32:
            v = v2;
        }
        return stringBuilder0.toString();
    }

    @CalledByNative
    public static String getSanitizedStacktrace(Throwable throwable0) {
        String s = Log.getStackTraceString(throwable0);
        if(TextUtils.isEmpty(s)) {
            return "";
        }
        String[] arr_s = s.split("\\n");
        arr_s[0] = PiiElider.a(arr_s[0]);
        for(int v = 1; v < arr_s.length; ++v) {
            if(arr_s[v].startsWith("Caused by:")) {
                arr_s[v] = PiiElider.a(arr_s[v]);
            }
        }
        return TextUtils.join("\n", arr_s);
    }
}

