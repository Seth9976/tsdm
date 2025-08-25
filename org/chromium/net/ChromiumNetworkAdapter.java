package org.chromium.net;

import java.io.InputStream;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;

public final class ChromiumNetworkAdapter {
    public static URLConnection openConnection(URL uRL0, Proxy proxy0, NetworkTrafficAnnotationTag networkTrafficAnnotationTag0) {
        return uRL0.openConnection(proxy0);
    }

    public static URLConnection openConnection(URL uRL0, NetworkTrafficAnnotationTag networkTrafficAnnotationTag0) {
        return uRL0.openConnection();
    }

    public static InputStream openStream(URL uRL0, NetworkTrafficAnnotationTag networkTrafficAnnotationTag0) {
        return uRL0.openStream();
    }
}

