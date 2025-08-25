package org.apache.tika.pipes;

import java.io.Closeable;
import org.apache.tika.pipes.pipesiterator.TotalCountResult;

public abstract class PipesReporter implements Closeable {
    public static final PipesReporter NO_OP_REPORTER;

    static {
        PipesReporter.NO_OP_REPORTER = new PipesReporter() {
            @Override  // org.apache.tika.pipes.PipesReporter
            public void error(String s) {
            }

            @Override  // org.apache.tika.pipes.PipesReporter
            public void error(Throwable throwable0) {
            }

            @Override  // org.apache.tika.pipes.PipesReporter
            public void report(FetchEmitTuple fetchEmitTuple0, PipesResult pipesResult0, long v) {
            }
        };
    }

    @Override
    public void close() {
    }

    public abstract void error(String arg1);

    public abstract void error(Throwable arg1);

    public abstract void report(FetchEmitTuple arg1, PipesResult arg2, long arg3);

    public void report(TotalCountResult totalCountResult0) {
    }

    public boolean supportsTotalCount() {
        return false;
    }
}

