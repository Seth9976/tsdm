package org.apache.tika.fork;

import java.io.IOException;
import java.lang.ref.WeakReference;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

class MemoryURLStreamHandler extends URLStreamHandler {
    private static final AtomicInteger counter;
    private static final List records;

    static {
        MemoryURLStreamHandler.counter = new AtomicInteger();
        MemoryURLStreamHandler.records = new LinkedList();
    }

    public static URL createURL(byte[] arr_b) {
        try {
            URL uRL0 = new URI("tika-in-memory", "localhost", "/" + MemoryURLStreamHandler.counter.incrementAndGet()).toURL();
            MemoryURLStreamRecord memoryURLStreamRecord0 = new MemoryURLStreamRecord();
            memoryURLStreamRecord0.url = new WeakReference(uRL0);
            memoryURLStreamRecord0.data = arr_b;
            MemoryURLStreamHandler.records.add(memoryURLStreamRecord0);
            return uRL0;
        }
        catch(MalformedURLException | URISyntaxException exception0) {
            throw new RuntimeException(exception0);
        }
    }

    @Override
    public URLConnection openConnection(URL uRL0) {
        Iterator iterator0 = MemoryURLStreamHandler.records.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            MemoryURLStreamRecord memoryURLStreamRecord0 = (MemoryURLStreamRecord)object0;
            URL uRL1 = (URL)memoryURLStreamRecord0.url.get();
            if(uRL1 == null) {
                iterator0.remove();
            }
            else {
                if(uRL1 == uRL0) {
                    return new MemoryURLConnection(uRL0, memoryURLStreamRecord0.data);
                }
                if(false) {
                    break;
                }
            }
        }
        throw new IOException("Unknown URL: " + uRL0);
    }
}

