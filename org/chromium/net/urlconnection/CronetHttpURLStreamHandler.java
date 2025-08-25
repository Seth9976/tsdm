package org.chromium.net.urlconnection;

import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandler;
import org.chromium.net.ExperimentalCronetEngine;

class CronetHttpURLStreamHandler extends URLStreamHandler {
    private final ExperimentalCronetEngine mCronetEngine;

    public CronetHttpURLStreamHandler(ExperimentalCronetEngine experimentalCronetEngine0) {
        this.mCronetEngine = experimentalCronetEngine0;
    }

    @Override
    public URLConnection openConnection(URL uRL0) {
        return this.mCronetEngine.openConnection(uRL0);
    }

    @Override
    public URLConnection openConnection(URL uRL0, Proxy proxy0) {
        return this.mCronetEngine.openConnection(uRL0, proxy0);
    }
}

