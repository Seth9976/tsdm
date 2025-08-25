package org.apache.tika.renderer;

import j..util.Objects;

public class PageRangeRequest implements RenderRequest {
    public static PageRangeRequest RENDER_ALL;
    private final int from;
    private final int to;

    static {
        PageRangeRequest.RENDER_ALL = new PageRangeRequest(1, -1);
    }

    public PageRangeRequest(int v, int v1) {
        this.from = v;
        this.to = v1;
    }

    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 != null && this.getClass() == object0.getClass() && this.from == ((PageRangeRequest)object0).from && this.to == ((PageRangeRequest)object0).to;
    }

    public int getFrom() {
        return this.from;
    }

    public int getTo() {
        return this.to;
    }

    @Override
    public int hashCode() {
        return Objects.hash(new Object[]{this.from, this.to});
    }
}

