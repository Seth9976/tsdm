package o2;

public final class k {
    public final int a;
    public static final k b;

    static {
        k.b = new k(1, "SUCCESS");
    }

    public k(int v, String s) {
        if(v != 0) {
            super();
            this.a = v;
            return;
        }
        k.a(3);
        throw null;
    }

    public static void a(int v) {
        Object[] arr_object = new Object[(v == 1 || v == 2 || v == 3 || v == 4 ? 3 : 2)];
        switch(v) {
            case 3: {
                arr_object[0] = "success";
                break;
            }
            case 1: 
            case 2: 
            case 4: {
                arr_object[0] = "debugMessage";
                break;
            }
            default: {
                arr_object[0] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
            }
        }
        switch(v) {
            case 1: 
            case 2: 
            case 3: 
            case 4: {
                arr_object[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$OverrideCompatibilityInfo";
                break;
            }
            case 5: {
                arr_object[1] = "getResult";
                break;
            }
            case 6: {
                arr_object[1] = "getDebugMessage";
                break;
            }
            default: {
                arr_object[1] = "success";
            }
        }
        switch(v) {
            case 1: {
                arr_object[2] = "incompatible";
                break;
            }
            case 2: {
                arr_object[2] = "conflict";
                break;
            }
            case 3: 
            case 4: {
                arr_object[2] = "<init>";
            }
        }
        String s = String.format((v == 1 || v == 2 || v == 3 || v == 4 ? "Argument for @NotNull parameter \'%s\' of %s.%s must not be null" : "@NotNull method %s.%s must not return null"), arr_object);
        IllegalArgumentException illegalArgumentException0 = v == 1 || v == 2 || v == 3 || v == 4 ? new IllegalArgumentException(s) : new IllegalStateException(s);
        throw illegalArgumentException0;
    }

    public static k b(String s) {
        return new k(3, s);
    }

    public final int c() {
        int v = this.a;
        if(v != 0) {
            return v;
        }
        k.a(5);
        throw null;
    }

    public static k d(String s) {
        return new k(2, s);
    }
}

