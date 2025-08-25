package org.apache.tika.pipes.pipesiterator.fs;

public final class b implements Runnable {
    public final FileCountWorker i;

    public b(FileCountWorker fileSystemPipesIterator$FileCountWorker0) {
        this.i = fileSystemPipesIterator$FileCountWorker0;
    }

    @Override
    public final void run() {
        this.i.lambda$startTotalCount$0();
    }
}

