package org.chromium.net.urlconnection;

import java.net.URLStreamHandler;
import java.net.URLStreamHandlerFactory;
import org.chromium.net.ExperimentalCronetEngine;

public class CronetURLStreamHandlerFactory implements URLStreamHandlerFactory {
    private final ExperimentalCronetEngine mCronetEngine;

    public CronetURLStreamHandlerFactory(ExperimentalCronetEngine experimentalCronetEngine0) {
        if(experimentalCronetEngine0 == null) {
            throw new NullPointerException("CronetEngine is null.");
        }
        this.mCronetEngine = experimentalCronetEngine0;
    }

    @Override
    public URLStreamHandler createURLStreamHandler(String s) {
        return !"http".equals(s) && !"https".equals(s) ? null : new CronetHttpURLStreamHandler(this.mCronetEngine);
    }
}

