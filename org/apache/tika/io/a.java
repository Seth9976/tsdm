package org.apache.tika.io;

import java.io.Closeable;
import java.nio.file.Path;

public final class a implements Closeable {
    public final Path i;

    public a(Path path0) {
        this.i = path0;
    }

    @Override
    public final void close() {
        TemporaryResources.lambda$createTempFile$0(this.i);
    }
}

