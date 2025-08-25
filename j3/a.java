package j3;

import java.io.InputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.pipes.fetcher.RangeFetcher;

public abstract class a {
    public static InputStream a(RangeFetcher rangeFetcher0, String s, long v, long v1, Metadata metadata0) {
        return rangeFetcher0.fetch(s, v, v1, metadata0, new ParseContext());
    }
}

