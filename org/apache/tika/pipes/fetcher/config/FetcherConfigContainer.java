package org.apache.tika.pipes.fetcher.config;

public class FetcherConfigContainer {
    private String configClassName;
    private String json;

    public String getConfigClassName() {
        return this.configClassName;
    }

    public String getJson() {
        return this.json;
    }

    public FetcherConfigContainer setConfigClassName(String s) {
        this.configClassName = s;
        return this;
    }

    public FetcherConfigContainer setJson(String s) {
        this.json = s;
        return this;
    }
}

