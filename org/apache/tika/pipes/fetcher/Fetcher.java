package org.apache.tika.pipes.fetcher;

import java.io.InputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;

public interface Fetcher {
    InputStream fetch(String arg1, Metadata arg2, ParseContext arg3);

    String getName();
}

