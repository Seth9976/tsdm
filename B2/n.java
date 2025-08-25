package B2;

import N2.m;
import j..util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import z1.i;

public class n implements q {
    public final p a;
    public final b b;
    public final String c;
    public static final String d;
    public static final c e;

    static {
        String s1;
        String s = n.class.getCanonicalName();
        i.e(s, "<this>");
        int v = m.V(s, 6, ".");
        if(v == -1) {
            s1 = "";
        }
        else {
            s1 = s.substring(0, v);
            i.d(s1, "substring(...)");
        }
        n.d = s1;
        n.e = new c("NO_LOCKS", b.i);  // 初始化器: LB2/n;-><init>(Ljava/lang/String;LB2/p;)V
    }

    public n(String s) {
        this(s, new a(new ReentrantLock(), 0));
    }

    public n(String s, p p0) {
        this.a = p0;
        this.b = b.j;
        this.c = s;
    }

    public final j a(y1.a a0) {
        return new j(this, a0);  // 初始化器: LB2/i;-><init>(LB2/n;Ly1/a;)V
    }

    public final f b(y1.b b0) {
        return new f(this, new ConcurrentHashMap(3, 1.0f, 2), b0, 1);
    }

    public final k c(y1.b b0) {
        return new k(this, new ConcurrentHashMap(3, 1.0f, 2), b0);
    }

    public B2.m d(Object object0, String s) {
        AssertionError assertionError0 = new AssertionError("Recursion detected " + s + (object0 == null ? "" : "on input: " + object0) + " under " + this);
        n.e(assertionError0);
        throw assertionError0;
    }

    public static void e(AssertionError assertionError0) {
        StackTraceElement[] arr_stackTraceElement = assertionError0.getStackTrace();
        int v;
        for(v = 0; true; ++v) {
            if(v >= arr_stackTraceElement.length) {
                v = -1;
                break;
            }
            if(!arr_stackTraceElement[v].getClassName().startsWith(n.d)) {
                break;
            }
        }
        List list0 = Arrays.asList(arr_stackTraceElement).subList(v, arr_stackTraceElement.length);
        assertionError0.setStackTrace(((StackTraceElement[])list0.toArray(new StackTraceElement[list0.size()])));
    }

    @Override
    public final String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(this.getClass().getSimpleName());
        stringBuilder0.append("@");
        stringBuilder0.append(Integer.toHexString(this.hashCode()));
        stringBuilder0.append(" (");
        return d2.b.f(stringBuilder0, this.c, ")");
    }
}

