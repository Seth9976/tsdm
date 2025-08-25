package org.apache.tika.pipes.fetcher;

import java.io.InputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;

public class EmptyFetcher implements Fetcher {
    @Override  // org.apache.tika.pipes.fetcher.Fetcher
    public InputStream fetch(String s, Metadata metadata0, ParseContext parseContext0) {
        return null;
    }

    @Override  // org.apache.tika.pipes.fetcher.Fetcher
    public String getName() {
        return "empty";
    }
}

