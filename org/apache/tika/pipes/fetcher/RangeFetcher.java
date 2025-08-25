package org.apache.tika.pipes.fetcher;

import java.io.InputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;

public interface RangeFetcher extends Fetcher {
    InputStream fetch(String arg1, long arg2, long arg3, Metadata arg4);

    InputStream fetch(String arg1, long arg2, long arg3, Metadata arg4, ParseContext arg5);
}

