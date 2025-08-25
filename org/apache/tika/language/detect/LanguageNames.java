package org.apache.tika.language.detect;

import java.util.Locale.Builder;
import java.util.Locale;

public class LanguageNames {
    public static boolean equals(String s, String s1) {
        return Locale.forLanguageTag(s).equals(Locale.forLanguageTag(s1));
    }

    public static String getMacroLanguage(String s) {
        return s;
    }

    public static boolean hasMacroLanguage(String s) {
        return false;
    }

    public static boolean isMacroLanguage(String s) {
        return false;
    }

    public static String makeName(String s, String s1, String s2) {
        return new Locale.Builder().setLanguage(s).setScript(s1).setRegion(s2).build().toLanguageTag();
    }

    public static String normalizeName(String s) {
        return Locale.forLanguageTag(s).toLanguageTag();
    }
}

