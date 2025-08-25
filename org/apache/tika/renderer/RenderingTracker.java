package org.apache.tika.renderer;

public class RenderingTracker {
    private int id;

    public RenderingTracker() {
        this.id = 0;
    }

    public int getNextId() {
        int v;
        synchronized(this) {
            v = this.id + 1;
            this.id = v;
        }
        return v;
    }
}

