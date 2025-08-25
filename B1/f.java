package b1;

public enum f {
    PLAIN_TEXT;

    public static f a(String s) {
        f[] arr_f = f.values();
        for(int v = 0; v < arr_f.length; ++v) {
            f f0 = arr_f[v];
            f0.getClass();
            if("text/plain".equals(s)) {
                return f0;
            }
        }
        throw new NoSuchFieldException("No such ClipboardContentFormat: " + s);
    }
}

