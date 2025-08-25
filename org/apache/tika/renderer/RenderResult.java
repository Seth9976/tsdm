package org.apache.tika.renderer;

import java.io.Closeable;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.pipes.pipesiterator.fs.a;

public class RenderResult implements Closeable {
    public static enum STATUS {
        SUCCESS,
        EXCEPTION,
        TIMEOUT;

    }

    private final int id;
    private final Metadata metadata;
    private final Object result;
    private final STATUS status;
    TemporaryResources tmp;

    public RenderResult(STATUS renderResult$STATUS0, int v, Object object0, Metadata metadata0) {
        this.tmp = new TemporaryResources();
        this.status = renderResult$STATUS0;
        this.id = v;
        this.result = object0;
        this.metadata = metadata0;
        if(a.g(object0)) {
            this.tmp.addResource(new Closeable() {
                @Override
                public void close() {
                    Files.delete(((Path)object0));
                }
            });
            return;
        }
        if(object0 instanceof Closeable) {
            this.tmp.addResource(((Closeable)object0));
        }
    }

    @Override
    public void close() {
        this.tmp.close();
    }

    public int getId() {
        return this.id;
    }

    public InputStream getInputStream() {
        if(a.g(this.result)) {
            return TikaInputStream.get(((Path)this.result), this.metadata);
        }
        InputStream inputStream0 = TikaInputStream.get(new byte[0]);
        ((TikaInputStream)inputStream0).setOpenContainer(this.result);
        return inputStream0;
    }

    public Metadata getMetadata() {
        return this.metadata;
    }

    public STATUS getStatus() {
        return this.status;
    }
}

