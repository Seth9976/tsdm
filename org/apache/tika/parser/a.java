package org.apache.tika.parser;

import java.util.concurrent.Executor;
import org.apache.tika.metadata.Metadata;

public final class a implements Executor {
    public final Metadata i;

    public a(Metadata metadata0) {
        this.i = metadata0;
    }

    @Override
    public final void execute(Runnable runnable0) {
        ParsingReader.lambda$new$0(this.i, runnable0);
    }
}

