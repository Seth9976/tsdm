package org.apache.tika.pipes.async;

import java.util.concurrent.Callable;

public final class b implements Callable {
    public final AsyncProcessor i;

    public b(AsyncProcessor asyncProcessor0) {
        this.i = asyncProcessor0;
    }

    @Override
    public final Object call() {
        return this.i.lambda$new$0();
    }
}

