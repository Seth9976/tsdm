package org.apache.tika.renderer;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.List;
import org.apache.tika.io.TemporaryResources;

public class RenderResults implements Closeable {
    private List results;
    private final TemporaryResources tmp;

    public RenderResults(TemporaryResources temporaryResources0) {
        this.results = new ArrayList();
        this.tmp = temporaryResources0;
    }

    public void add(RenderResult renderResult0) {
        this.tmp.addResource(renderResult0);
        this.results.add(renderResult0);
    }

    @Override
    public void close() {
        this.tmp.close();
    }

    public List getResults() {
        return this.results;
    }
}

