package org.apache.tika.pipes.fetcher;

import org.apache.tika.config.Field;

public abstract class AbstractFetcher implements Fetcher {
    private String name;

    public AbstractFetcher() {
    }

    public AbstractFetcher(String s) {
        this.name = s;
    }

    @Override  // org.apache.tika.pipes.fetcher.Fetcher
    public String getName() {
        return this.name;
    }

    @Field
    public void setName(String s) {
        this.name = s;
    }
}

