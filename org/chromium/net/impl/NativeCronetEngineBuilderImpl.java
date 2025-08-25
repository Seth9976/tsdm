package org.chromium.net.impl;

import android.content.Context;
import java.util.Date;
import java.util.Set;
import org.chromium.net.CronetEngine.Builder.LibraryLoader;
import org.chromium.net.ExperimentalCronetEngine;
import org.chromium.net.ICronetEngineBuilder;

public class NativeCronetEngineBuilderImpl extends CronetEngineBuilderImpl {
    public NativeCronetEngineBuilderImpl(Context context0) {
        super(context0);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public ICronetEngineBuilder addPublicKeyPins(String s, Set set0, boolean z, Date date0) {
        return super.addPublicKeyPins(s, set0, z, date0);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public ICronetEngineBuilder addQuicHint(String s, int v, int v1) {
        return super.addQuicHint(s, v, v1);
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ExperimentalCronetEngine build() {
        if(this.getUserAgent() == null) {
            this.setUserAgent(this.getDefaultUserAgent());
        }
        ExperimentalCronetEngine experimentalCronetEngine0 = new CronetUrlRequestContext(this);
        this.mMockCertVerifier = 0L;
        return experimentalCronetEngine0;
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public ICronetEngineBuilder enableBrotli(boolean z) {
        return super.enableBrotli(z);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public ICronetEngineBuilder enableHttp2(boolean z) {
        return super.enableHttp2(z);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public ICronetEngineBuilder enableHttpCache(int v, long v1) {
        return super.enableHttpCache(v, v1);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public ICronetEngineBuilder enableNetworkQualityEstimator(boolean z) {
        return super.enableNetworkQualityEstimator(z);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public ICronetEngineBuilder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean z) {
        return super.enablePublicKeyPinningBypassForLocalTrustAnchors(z);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public ICronetEngineBuilder enableQuic(boolean z) {
        return super.enableQuic(z);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public ICronetEngineBuilder enableSdch(boolean z) {
        return super.enableSdch(z);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public ICronetEngineBuilder setExperimentalOptions(String s) {
        return super.setExperimentalOptions(s);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public ICronetEngineBuilder setLibraryLoader(LibraryLoader cronetEngine$Builder$LibraryLoader0) {
        return super.setLibraryLoader(cronetEngine$Builder$LibraryLoader0);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public ICronetEngineBuilder setStoragePath(String s) {
        return super.setStoragePath(s);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public ICronetEngineBuilder setThreadPriority(int v) {
        return super.setThreadPriority(v);
    }

    @Override  // org.chromium.net.impl.CronetEngineBuilderImpl
    public ICronetEngineBuilder setUserAgent(String s) {
        return super.setUserAgent(s);
    }
}

