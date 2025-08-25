package org.apache.tika.pipes;

import q3.b;
import q3.d;

public class LoggingPipesReporter extends PipesReporter {
    b LOGGER;

    public LoggingPipesReporter() {
        this.LOGGER = d.b(LoggingPipesReporter.class);
    }

    @Override  // org.apache.tika.pipes.PipesReporter
    public void error(String s) {
        this.LOGGER.c("error {}", s);
    }

    @Override  // org.apache.tika.pipes.PipesReporter
    public void error(Throwable throwable0) {
        this.LOGGER.p("pipes error", throwable0);
    }

    @Override  // org.apache.tika.pipes.PipesReporter
    public void report(FetchEmitTuple fetchEmitTuple0, PipesResult pipesResult0, long v) {
        this.LOGGER.d("{} {} {}", new Object[]{fetchEmitTuple0, pipesResult0, v});
    }
}

