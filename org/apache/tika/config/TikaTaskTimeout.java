package org.apache.tika.config;

import org.apache.tika.parser.ParseContext;

public class TikaTaskTimeout {
    private final long timeoutMillis;

    public TikaTaskTimeout(long v) {
        this.timeoutMillis = v;
    }

    public static long getTimeoutMillis(ParseContext parseContext0, long v) {
        TikaTaskTimeout tikaTaskTimeout0 = (TikaTaskTimeout)parseContext0.get(TikaTaskTimeout.class);
        return tikaTaskTimeout0 == null ? v : tikaTaskTimeout0.getTimeoutMillis();
    }

    public long getTimeoutMillis() {
        return this.timeoutMillis;
    }
}

