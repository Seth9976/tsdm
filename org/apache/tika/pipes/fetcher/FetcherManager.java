package org.apache.tika.pipes.fetcher;

import d2.b;
import j..util.concurrent.ConcurrentHashMap;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.tika.config.ConfigBase;
import org.apache.tika.exception.TikaConfigException;

public class FetcherManager extends ConfigBase {
    private final Map fetcherMap;

    public FetcherManager(List list0) {
        this.fetcherMap = new ConcurrentHashMap();
        Iterator iterator0 = list0.iterator();
    label_3:
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            Fetcher fetcher0 = (Fetcher)object0;
            String s = fetcher0.getName();
            if(s != null) {
                int v = s.length();
                int v1 = 0;
                while(v1 < v) {
                    int v2 = s.codePointAt(v1);
                    if(Character.isWhitespace(v2)) {
                        v1 += Character.charCount(v2);
                        continue;
                    }
                    String s1 = fetcher0.getName();
                    if(this.fetcherMap.containsKey(s1)) {
                        throw new TikaConfigException(b.j("Multiple fetchers cannot support the same prefix: ", fetcher0.getName()));
                    }
                    String s2 = fetcher0.getName();
                    this.fetcherMap.put(s2, fetcher0);
                    continue label_3;
                }
            }
            throw new TikaConfigException("fetcher name must not be blank");
        }
    }

    public Fetcher getFetcher() {
        if(this.fetcherMap.size() == 0) {
            throw new IllegalArgumentException("fetchers size must == 1 for the no arg call");
        }
        if(this.fetcherMap.size() > 1) {
            throw new IllegalArgumentException("need to specify \'fetcherName\' if > 1 fetchers are available");
        }
        Iterator iterator0 = this.fetcherMap.values().iterator();
        if(!iterator0.hasNext()) {
            throw new IllegalArgumentException("fetchers size must == 0");
        }
        return iterator0.next();
    }

    public Fetcher getFetcher(String s) {
        Fetcher fetcher0 = (Fetcher)this.fetcherMap.get(s);
        if(fetcher0 == null) {
            throw new IllegalArgumentException("Can\'t find fetcher for fetcherName: " + s + ". I\'ve loaded: " + this.fetcherMap.keySet());
        }
        return fetcher0;
    }

    public Set getSupported() {
        return this.fetcherMap.keySet();
    }

    public static FetcherManager load(Path path0) {
        try(InputStream inputStream0 = Files.newInputStream(path0, new OpenOption[0])) {
            return (FetcherManager)ConfigBase.buildComposite("fetchers", FetcherManager.class, "fetcher", Fetcher.class, inputStream0);
        }
    }
}

