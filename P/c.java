package p;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import n1.j;

public final class c extends j {
    public final Object a;
    public final ExecutorService b;

    public c() {
        this.a = new Object();
        this.b = Executors.newFixedThreadPool(4, new b(0));
    }
}

