package s3;

import P.i;
import java.io.PrintStream;

public abstract class d {
    public static final int a;
    public static final int b;

    static {
        int v = 1;
        String s = System.getProperty("slf4j.internal.report.stream");
        int v1 = 2;
        if(s != null && !s.isEmpty()) {
            for(int v2 = 0; v2 < 3; ++v2) {
                if(new String[]{"System.out", "stdout", "sysout"}[v2].equalsIgnoreCase(s)) {
                    v = 2;
                    break;
                }
            }
        }
        d.a = v;
        String s1 = System.getProperty("slf4j.internal.verbosity");
        if(s1 != null && !s1.isEmpty()) {
            if(s1.equalsIgnoreCase("DEBUG")) {
                v1 = 1;
            }
            else if(s1.equalsIgnoreCase("ERROR")) {
                v1 = 4;
            }
            else if(s1.equalsIgnoreCase("WARN")) {
                v1 = 3;
            }
        }
        d.b = v1;
    }

    public static final void a(String s, Throwable throwable0) {
        d.b().println("SLF4J(E): " + s);
        d.b().println("SLF4J(E): Reported exception:");
        throwable0.printStackTrace(d.b());
    }

    public static PrintStream b() {
        return i.b(d.a) == 1 ? System.out : System.err;
    }

    public static final void c(String s) {
        if(i.b(3) >= i.b(d.b)) {
            d.b().println("SLF4J(W): " + s);
        }
    }
}

