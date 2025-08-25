package C2;

import P.i;
import com.google.protobuf.r;

public abstract class X {
    public static int a(String s) {
        String s1;
        int[] arr_v = i.c(2);
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            switch(v1) {
                case 1: {
                    s1 = "Brightness.light";
                    break;
                }
                case 2: {
                    s1 = "Brightness.dark";
                    break;
                }
                default: {
                    throw null;
                }
            }
            if(s1.equals(s)) {
                return v1;
            }
        }
        throw new NoSuchFieldException("No such Brightness: " + s);
    }

    public static int b(String s) {
        int[] arr_v = i.c(5);
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            String s1 = null;
            switch(v1) {
                case 1: {
                    break;
                }
                case 2: {
                    s1 = "HapticFeedbackType.lightImpact";
                    break;
                }
                case 3: {
                    s1 = "HapticFeedbackType.mediumImpact";
                    break;
                }
                case 4: {
                    s1 = "HapticFeedbackType.heavyImpact";
                    break;
                }
                case 5: {
                    s1 = "HapticFeedbackType.selectionClick";
                    break;
                }
                default: {
                    throw null;
                }
            }
            if(s1 == null && s == null || s1 != null && s1.equals(s)) {
                return v1;
            }
        }
        throw new NoSuchFieldException("No such HapticFeedbackType: " + s);
    }

    public static int c(String s) {
        String s1;
        int[] arr_v = i.c(2);
        for(int v = 0; v < arr_v.length; ++v) {
            int v1 = arr_v[v];
            switch(v1) {
                case 1: {
                    s1 = "SystemSoundType.click";
                    break;
                }
                case 2: {
                    s1 = "SystemSoundType.alert";
                    break;
                }
                default: {
                    throw null;
                }
            }
            if(s1.equals(s)) {
                return v1;
            }
        }
        throw new NoSuchFieldException("No such SoundType: " + s);
    }

    public static final boolean d(int v) {
        return v == 4 || v == 6;
    }

    public static boolean e(int v) {
        switch(v) {
            case 1: 
            case 2: {
                return false;
            }
            case 3: {
                return true;
            }
            case 4: {
                return true;
            }
            default: {
                throw null;
            }
        }
    }

    public static int f(int v, int v1, int v2) {
        return r.x0(v) + v1 + v2;
    }

    public static int g(int v, int v1, int v2, int v3) {
        return r.z0(v) + v1 + v2 + v3;
    }

    public static String h(String s, int v, String s1) [...] // Inlined contents

    public static String i(String s, int v, String s1, int v1) [...] // Inlined contents

    public static StringBuilder j(String s, int v, String s1) {
        StringBuilder stringBuilder0 = new StringBuilder(s);
        stringBuilder0.append(v);
        stringBuilder0.append(s1);
        return stringBuilder0;
    }

    public static void k(Object object0) {
        if(object0 != null) {
            throw new ClassCastException();
        }
    }

    public static boolean l(Object object0) {
        return object0 != null;
    }

    public static String m(int v) {
        switch(v) {
            case 1: {
                return "INVARIANT";
            }
            case 2: {
                return "IN_VARIANCE";
            }
            case 3: {
                return "OUT_VARIANCE";
            }
            default: {
                return "null";
            }
        }
    }

    public static String n(int v) [...] // 潜在的解密器

    public static String o(int v) {
        switch(v) {
            case 1: {
                return "DECLARATION";
            }
            case 2: {
                return "FAKE_OVERRIDE";
            }
            case 3: {
                return "DELEGATION";
            }
            case 4: {
                return "SYNTHESIZED";
            }
            default: {
                return "null";
            }
        }
    }
}

