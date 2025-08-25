package org.apache.tika.pipes;

import e3.c;
import java.util.concurrent.Callable;

public final class b implements Callable {
    public final PipesClient i;
    public final c j;

    public b(PipesClient pipesClient0, c c0) {
        this.i = pipesClient0;
        this.j = c0;
    }

    @Override
    public final Object call() {
        return this.i.lambda$restart$1(this.j);
    }
}

