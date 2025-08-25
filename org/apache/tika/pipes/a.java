package org.apache.tika.pipes;

import java.util.concurrent.Callable;

public final class a implements Callable {
    public final PipesClient i;
    public final FetchEmitTuple j;
    public final long k;
    public final PipesResult[] l;

    public a(PipesClient pipesClient0, FetchEmitTuple fetchEmitTuple0, long v, PipesResult[] arr_pipesResult) {
        this.i = pipesClient0;
        this.j = fetchEmitTuple0;
        this.k = v;
        this.l = arr_pipesResult;
    }

    @Override
    public final Object call() {
        return this.i.lambda$actuallyProcess$0(this.j, this.k, this.l);
    }
}

