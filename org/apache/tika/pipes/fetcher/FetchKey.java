package org.apache.tika.pipes.fetcher;

import j..util.Objects;
import java.io.Serializable;

public class FetchKey implements Serializable {
    private String fetchKey;
    private String fetcherName;
    private long rangeEnd;
    private long rangeStart;
    private static final long serialVersionUID = 0xCA68986646276CECL;

    public FetchKey() {
        this.rangeStart = -1L;
        this.rangeEnd = -1L;
    }

    public FetchKey(String s, String s1) {
        this(s, s1, -1L, -1L);
    }

    public FetchKey(String s, String s1, long v, long v1) {
        this.fetcherName = s;
        this.fetchKey = s1;
        this.rangeStart = v;
        this.rangeEnd = v1;
    }

    // 去混淆评级： 低(30)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 != null && this.getClass() == object0.getClass() && this.rangeStart == ((FetchKey)object0).rangeStart && this.rangeEnd == ((FetchKey)object0).rangeEnd && Objects.equals(this.fetcherName, ((FetchKey)object0).fetcherName) && Objects.equals(this.fetchKey, ((FetchKey)object0).fetchKey);
    }

    public String getFetchKey() {
        return this.fetchKey;
    }

    public String getFetcherName() {
        return this.fetcherName;
    }

    public long getRangeEnd() {
        return this.rangeEnd;
    }

    public long getRangeStart() {
        return this.rangeStart;
    }

    public boolean hasRange() {
        return this.rangeStart > -1L && this.rangeEnd > -1L;
    }

    @Override
    public int hashCode() {
        return Objects.hash(new Object[]{this.fetcherName, this.fetchKey, this.rangeStart, this.rangeEnd});
    }

    @Override
    public String toString() {
        return "FetchKey{fetcherName=\'" + this.fetcherName + "\', fetchKey=\'" + this.fetchKey + "\', rangeStart=" + this.rangeStart + ", rangeEnd=" + this.rangeEnd + "}";
    }
}

