package org.apache.tika.utils;

public class CompareUtils {
    public static int compareClassName(Object object0, Object object1) {
        String s = object0.getClass().getName();
        String s1 = object1.getClass().getName();
        boolean z = s.startsWith("org.apache.tika.");
        if(z == s1.startsWith("org.apache.tika.")) {
            return s.compareTo(s1);
        }
        return z ? 1 : -1;
    }
}

