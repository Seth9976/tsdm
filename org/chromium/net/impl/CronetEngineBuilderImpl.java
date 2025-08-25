package org.chromium.net.impl;

import android.content.Context;
import android.util.Base64;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.net.IDN;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import org.chromium.net.ICronetEngineBuilder;

public abstract class CronetEngineBuilderImpl extends ICronetEngineBuilder {
    static enum HttpCacheMode {
        DISABLED(0, false),
        DISK(1, true),
        DISK_NO_HTTP(1, false),
        MEMORY(2, true);

        private final boolean mContentCacheEnabled;
        private final int mType;

        private static HttpCacheMode[] $values() [...] // Inlined contents

        private HttpCacheMode(int v1, boolean z) {
            this.mContentCacheEnabled = z;
            this.mType = v1;
        }

        public static HttpCacheMode fromPublicBuilderCacheMode(int v) {
            switch(v) {
                case 0: {
                    return HttpCacheMode.DISABLED;
                }
                case 1: {
                    return HttpCacheMode.MEMORY;
                }
                case 2: {
                    return HttpCacheMode.DISK_NO_HTTP;
                }
                case 3: {
                    return HttpCacheMode.DISK;
                }
                default: {
                    throw new IllegalArgumentException("Unknown public builder cache mode");
                }
            }
        }

        public int getType() {
            return this.mType;
        }

        public boolean isContentCacheEnabled() {
            return this.mContentCacheEnabled;
        }

        public int toPublicBuilderCacheMode() {
            int v = 2;
            int v1 = org.chromium.net.impl.CronetEngineBuilderImpl.1.$SwitchMap$org$chromium$net$impl$CronetEngineBuilderImpl$HttpCacheMode[this.ordinal()];
            switch(v1) {
                case 1: {
                    return 0;
                label_5:
                    v = 3;
                    switch(v1) {
                        case 3: {
                            return v;
                        }
                        case 4: {
                            return 1;
                        }
                        default: {
                            throw new IllegalArgumentException("Unknown internal builder cache mode");
                        }
                    }
                }
                case 2: {
                    return v;
                }
                default: {
                    goto label_5;
                }
            }
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface HttpCacheSetting {
    }

    public static class Pkp {
        final Date mExpirationDate;
        final byte[][] mHashes;
        final String mHost;
        final boolean mIncludeSubdomains;

        public Pkp(String s, byte[][] arr2_b, boolean z, Date date0) {
            this.mHost = s;
            this.mHashes = arr2_b;
            this.mIncludeSubdomains = z;
            this.mExpirationDate = date0;
        }
    }

    public static class QuicHint {
        final int mAlternatePort;
        final String mHost;
        final int mPort;

        public QuicHint(String s, int v, int v1) {
            this.mHost = s;
            this.mPort = v;
            this.mAlternatePort = v1;
        }
    }

    private static final Pattern INVALID_PKP_HOST_NAME = null;
    private static final int INVALID_THREAD_PRIORITY = 20;
    private final Context mApplicationContext;
    private boolean mBrotiEnabled;
    private boolean mDisableCache;
    private String mExperimentalOptions;
    private boolean mHttp2Enabled;
    private long mHttpCacheMaxSize;
    private HttpCacheMode mHttpCacheMode;
    protected long mMockCertVerifier;
    private boolean mNetworkQualityEstimatorEnabled;
    private final List mPkps;
    private boolean mPublicKeyPinningBypassForLocalTrustAnchorsEnabled;
    private boolean mQuicEnabled;
    private final List mQuicHints;
    private String mStoragePath;
    private int mThreadPriority;
    private String mUserAgent;

    static {
        CronetEngineBuilderImpl.INVALID_PKP_HOST_NAME = Pattern.compile("^[0-9\\.]*$");
    }

    public CronetEngineBuilderImpl(Context context0) {
        this.mQuicHints = new LinkedList();
        this.mPkps = new LinkedList();
        this.mThreadPriority = 20;
        this.mApplicationContext = context0.getApplicationContext();
        this.enableQuic(true);
        this.enableHttp2(true);
        this.enableBrotli(false);
        this.enableHttpCache(0, 0L);
        this.enableNetworkQualityEstimator(false);
        this.enablePublicKeyPinningBypassForLocalTrustAnchors(true);
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder addPublicKeyPins(String s, Set set0, boolean z, Date date0) {
        return this.addPublicKeyPins(s, set0, z, date0);
    }

    public CronetEngineBuilderImpl addPublicKeyPins(String s, Set set0, boolean z, Date date0) {
        if(s == null) {
            throw new NullPointerException("The hostname cannot be null");
        }
        if(set0 == null) {
            throw new NullPointerException("The set of SHA256 pins cannot be null");
        }
        if(date0 == null) {
            throw new NullPointerException("The pin expiration date cannot be null");
        }
        String s1 = CronetEngineBuilderImpl.validateHostNameForPinningAndConvert(s);
        HashMap hashMap0 = new HashMap();
        for(Object object0: set0) {
            if(((byte[])object0) == null || ((byte[])object0).length != 0x20) {
                throw new IllegalArgumentException("Public key pin is invalid");
            }
            hashMap0.put(Base64.encodeToString(((byte[])object0), 0), ((byte[])object0));
        }
        Pkp cronetEngineBuilderImpl$Pkp0 = new Pkp(s1, ((byte[][])hashMap0.values().toArray(new byte[hashMap0.size()][])), z, date0);
        this.mPkps.add(cronetEngineBuilderImpl$Pkp0);
        return this;
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder addQuicHint(String s, int v, int v1) {
        return this.addQuicHint(s, v, v1);
    }

    public CronetEngineBuilderImpl addQuicHint(String s, int v, int v1) {
        if(s.contains("/")) {
            throw new IllegalArgumentException("Illegal QUIC Hint Host: " + s);
        }
        QuicHint cronetEngineBuilderImpl$QuicHint0 = new QuicHint(s, v, v1);
        this.mQuicHints.add(cronetEngineBuilderImpl$QuicHint0);
        return this;
    }

    public boolean brotliEnabled() {
        return this.mBrotiEnabled;
    }

    public boolean cacheDisabled() {
        return !this.mHttpCacheMode.isContentCacheEnabled();
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder enableBrotli(boolean z) {
        return this.enableBrotli(z);
    }

    public CronetEngineBuilderImpl enableBrotli(boolean z) {
        this.mBrotiEnabled = z;
        return this;
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder enableHttp2(boolean z) {
        return this.enableHttp2(z);
    }

    public CronetEngineBuilderImpl enableHttp2(boolean z) {
        this.mHttp2Enabled = z;
        return this;
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder enableHttpCache(int v, long v1) {
        return this.enableHttpCache(v, v1);
    }

    public CronetEngineBuilderImpl enableHttpCache(int v, long v1) {
        HttpCacheMode cronetEngineBuilderImpl$HttpCacheMode0 = HttpCacheMode.fromPublicBuilderCacheMode(v);
        if(cronetEngineBuilderImpl$HttpCacheMode0.getType() == 1 && this.storagePath() == null) {
            throw new IllegalArgumentException("Storage path must be set");
        }
        this.mHttpCacheMode = cronetEngineBuilderImpl$HttpCacheMode0;
        this.mHttpCacheMaxSize = v1;
        return this;
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder enableNetworkQualityEstimator(boolean z) {
        return this.enableNetworkQualityEstimator(z);
    }

    public CronetEngineBuilderImpl enableNetworkQualityEstimator(boolean z) {
        this.mNetworkQualityEstimatorEnabled = z;
        return this;
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean z) {
        return this.enablePublicKeyPinningBypassForLocalTrustAnchors(z);
    }

    public CronetEngineBuilderImpl enablePublicKeyPinningBypassForLocalTrustAnchors(boolean z) {
        this.mPublicKeyPinningBypassForLocalTrustAnchorsEnabled = z;
        return this;
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder enableQuic(boolean z) {
        return this.enableQuic(z);
    }

    public CronetEngineBuilderImpl enableQuic(boolean z) {
        this.mQuicEnabled = z;
        return this;
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder enableSdch(boolean z) {
        return this.enableSdch(z);
    }

    public CronetEngineBuilderImpl enableSdch(boolean z) {
        return this;
    }

    public String experimentalOptions() {
        return this.mExperimentalOptions;
    }

    public Context getContext() {
        return this.mApplicationContext;
    }

    // 去混淆评级： 低(20)
    public String getDefaultQuicUserAgentId() {
        return this.mQuicEnabled ? UserAgent.getQuicUserAgentIdFrom(this.mApplicationContext) : "";
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public String getDefaultUserAgent() {
        return UserAgent.from(this.mApplicationContext);
    }

    public String getUserAgent() {
        return this.mUserAgent;
    }

    public boolean http2Enabled() {
        return this.mHttp2Enabled;
    }

    public long httpCacheMaxSize() {
        return this.mHttpCacheMaxSize;
    }

    public int httpCacheMode() {
        return this.mHttpCacheMode.getType();
    }

    public LibraryLoader libraryLoader() {
        return null;
    }

    public long mockCertVerifier() {
        return this.mMockCertVerifier;
    }

    public boolean networkQualityEstimatorEnabled() {
        return this.mNetworkQualityEstimatorEnabled;
    }

    public int publicBuilderHttpCacheMode() {
        return this.mHttpCacheMode.toPublicBuilderCacheMode();
    }

    public boolean publicKeyPinningBypassForLocalTrustAnchorsEnabled() {
        return this.mPublicKeyPinningBypassForLocalTrustAnchorsEnabled;
    }

    public List publicKeyPins() {
        return this.mPkps;
    }

    public boolean quicEnabled() {
        return this.mQuicEnabled;
    }

    public List quicHints() {
        return this.mQuicHints;
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder setExperimentalOptions(String s) {
        return this.setExperimentalOptions(s);
    }

    public CronetEngineBuilderImpl setExperimentalOptions(String s) {
        this.mExperimentalOptions = s;
        return this;
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder setLibraryLoader(org.chromium.net.CronetEngine.Builder.LibraryLoader cronetEngine$Builder$LibraryLoader0) {
        return this.setLibraryLoader(cronetEngine$Builder$LibraryLoader0);
    }

    public CronetEngineBuilderImpl setLibraryLoader(org.chromium.net.CronetEngine.Builder.LibraryLoader cronetEngine$Builder$LibraryLoader0) {
        return this;
    }

    public CronetEngineBuilderImpl setMockCertVerifierForTesting(long v) {
        this.mMockCertVerifier = v;
        return this;
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder setStoragePath(String s) {
        return this.setStoragePath(s);
    }

    public CronetEngineBuilderImpl setStoragePath(String s) {
        if(!new File(s).isDirectory()) {
            throw new IllegalArgumentException("Storage path must be set to existing directory");
        }
        this.mStoragePath = s;
        return this;
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder setThreadPriority(int v) {
        return this.setThreadPriority(v);
    }

    public CronetEngineBuilderImpl setThreadPriority(int v) {
        if(v > 19 || v < -20) {
            throw new IllegalArgumentException("Thread priority invalid");
        }
        this.mThreadPriority = v;
        return this;
    }

    @Override  // org.chromium.net.ICronetEngineBuilder
    public ICronetEngineBuilder setUserAgent(String s) {
        return this.setUserAgent(s);
    }

    public CronetEngineBuilderImpl setUserAgent(String s) {
        this.mUserAgent = s;
        return this;
    }

    public String storagePath() {
        return this.mStoragePath;
    }

    public int threadPriority(int v) {
        return this.mThreadPriority == 20 ? v : this.mThreadPriority;
    }

    private static String validateHostNameForPinningAndConvert(String s) {
        if(CronetEngineBuilderImpl.INVALID_PKP_HOST_NAME.matcher(s).matches()) {
            throw new IllegalArgumentException("Hostname " + s + " is illegal. A hostname should not consist of digits and/or dots only.");
        }
        if(s.length() <= 0xFF) {
            try {
                return IDN.toASCII(s, 2);
            }
            catch(IllegalArgumentException unused_ex) {
                throw new IllegalArgumentException("Hostname " + s + " is illegal. The name of the host does not comply with RFC 1122 and RFC 1123.");
            }
        }
        throw new IllegalArgumentException("Hostname " + s + " is too long. The name of the host does not comply with RFC 1122 and RFC 1123.");
    }
}

