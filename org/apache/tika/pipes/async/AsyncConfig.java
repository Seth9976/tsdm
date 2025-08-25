package org.apache.tika.pipes.async;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import org.apache.tika.pipes.PipesConfigBase;
import org.apache.tika.pipes.PipesReporter;

public class AsyncConfig extends PipesConfigBase {
    private boolean emitIntermediateResults;
    private long emitMaxEstimatedBytes;
    private long emitWithinMillis;
    private int numEmitters;
    private PipesReporter pipesReporter;
    private int queueSize;

    public AsyncConfig() {
        this.emitWithinMillis = 10000L;
        this.emitMaxEstimatedBytes = 100000L;
        this.queueSize = 10000;
        this.numEmitters = 1;
        this.emitIntermediateResults = false;
        this.pipesReporter = PipesReporter.NO_OP_REPORTER;
    }

    public long getEmitMaxEstimatedBytes() {
        return this.emitMaxEstimatedBytes;
    }

    public long getEmitWithinMillis() {
        return this.emitWithinMillis;
    }

    public int getNumEmitters() {
        return this.numEmitters;
    }

    public PipesReporter getPipesReporter() {
        return this.pipesReporter;
    }

    public int getQueueSize() {
        return this.queueSize;
    }

    public boolean isEmitIntermediateResults() {
        return this.emitIntermediateResults;
    }

    public static AsyncConfig load(Path path0) {
        AsyncConfig asyncConfig0;
        asyncConfig0 = new AsyncConfig();
        try(InputStream inputStream0 = Files.newInputStream(path0, new OpenOption[0])) {
            asyncConfig0.configure("async", inputStream0);
        }
        if(asyncConfig0.getTikaConfig() == null) {
            asyncConfig0.setTikaConfig(path0);
        }
        return asyncConfig0;
    }

    public void setEmitIntermediateResults(boolean z) {
        this.emitIntermediateResults = z;
    }

    public void setEmitMaxEstimatedBytes(long v) {
        this.emitMaxEstimatedBytes = v;
    }

    public void setEmitWithinMillis(long v) {
        this.emitWithinMillis = v;
    }

    public void setNumEmitters(int v) {
        this.numEmitters = v;
    }

    public void setPipesReporter(PipesReporter pipesReporter0) {
        this.pipesReporter = pipesReporter0;
    }

    public void setQueueSize(int v) {
        this.queueSize = v;
    }
}

