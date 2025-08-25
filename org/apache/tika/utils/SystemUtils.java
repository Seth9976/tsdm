package org.apache.tika.utils;

public class SystemUtils {
    public static final boolean IS_OS_AIX = false;
    public static final boolean IS_OS_HP_UX = false;
    public static final boolean IS_OS_IRIX = false;
    public static final boolean IS_OS_LINUX = false;
    public static final boolean IS_OS_MAC = false;
    public static final boolean IS_OS_MAC_OSX = false;
    public static final boolean IS_OS_OS2 = false;
    public static final boolean IS_OS_SOLARIS = false;
    public static final boolean IS_OS_SUN_OS = false;
    public static final boolean IS_OS_UNIX = false;
    public static final boolean IS_OS_VERSION_WSL = false;
    public static final boolean IS_OS_WINDOWS = false;
    public static final String OS_NAME = null;
    private static final String OS_NAME_WINDOWS_PREFIX = "Windows";
    public static final String OS_VERSION = null;
    private static final String OS_VERSION_WSL = "WSL";

    // 去混淆评级： 低(24)
    static {
        SystemUtils.OS_NAME = "Linux";
        SystemUtils.OS_VERSION = "4.14.295-g84b42e6a786c-ab9578266";
        SystemUtils.IS_OS_AIX = false;
        SystemUtils.IS_OS_HP_UX = false;
        SystemUtils.IS_OS_IRIX = false;
        SystemUtils.IS_OS_LINUX = true;
        SystemUtils.IS_OS_MAC = false;
        SystemUtils.IS_OS_MAC_OSX = false;
        SystemUtils.IS_OS_OS2 = false;
        SystemUtils.IS_OS_SOLARIS = false;
        SystemUtils.IS_OS_SUN_OS = false;
        SystemUtils.IS_OS_UNIX = true;
        SystemUtils.IS_OS_WINDOWS = false;
        SystemUtils.IS_OS_VERSION_WSL = false;
    }

    public static boolean doesOSVersionContain(String s, String s1) {
        return s != null && s.contains(s1);
    }

    private static boolean getOSContainsVersion(String s) [...] // 潜在的解密器

    private static boolean getOSMatchesName(String s) [...] // 潜在的解密器

    private static String getSystemProperty(String s) {
        try {
            return System.getProperty(s);
        }
        catch(SecurityException unused_ex) {
            return null;
        }
    }

    public static boolean isOSNameMatch(String s, String s1) {
        return s != null && s.startsWith(s1);
    }
}

