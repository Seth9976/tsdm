package org.chromium.net;

import com.google.protobuf.B;
import com.google.protobuf.C;
import com.google.protobuf.F;
import com.google.protobuf.G;
import com.google.protobuf.k;
import com.google.protobuf.o0;
import com.google.protobuf.o;
import com.google.protobuf.v;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class RequestContextConfigOptions extends G implements RequestContextConfigOptionsOrBuilder {
    public static final class Builder extends B implements RequestContextConfigOptionsOrBuilder {
        private Builder() {
            super(RequestContextConfigOptions.DEFAULT_INSTANCE);
        }

        public Builder(int v) {
        }

        public Builder clearBrotliEnabled() {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).clearBrotliEnabled();
            return this;
        }

        public Builder clearBypassPublicKeyPinningForLocalTrustAnchors() {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).clearBypassPublicKeyPinningForLocalTrustAnchors();
            return this;
        }

        public Builder clearDisableCache() {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).clearDisableCache();
            return this;
        }

        public Builder clearEnableNetworkQualityEstimator() {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).clearEnableNetworkQualityEstimator();
            return this;
        }

        public Builder clearExperimentalOptions() {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).clearExperimentalOptions();
            return this;
        }

        public Builder clearHttp2Enabled() {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).clearHttp2Enabled();
            return this;
        }

        public Builder clearHttpCacheMaxSize() {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).clearHttpCacheMaxSize();
            return this;
        }

        public Builder clearHttpCacheMode() {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).clearHttpCacheMode();
            return this;
        }

        public Builder clearMockCertVerifier() {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).clearMockCertVerifier();
            return this;
        }

        public Builder clearNetworkThreadPriority() {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).clearNetworkThreadPriority();
            return this;
        }

        public Builder clearQuicDefaultUserAgentId() {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).clearQuicDefaultUserAgentId();
            return this;
        }

        public Builder clearQuicEnabled() {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).clearQuicEnabled();
            return this;
        }

        public Builder clearStoragePath() {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).clearStoragePath();
            return this;
        }

        public Builder clearUserAgent() {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).clearUserAgent();
            return this;
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean getBrotliEnabled() {
            return ((RequestContextConfigOptions)this.instance).getBrotliEnabled();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean getBypassPublicKeyPinningForLocalTrustAnchors() {
            return ((RequestContextConfigOptions)this.instance).getBypassPublicKeyPinningForLocalTrustAnchors();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean getDisableCache() {
            return ((RequestContextConfigOptions)this.instance).getDisableCache();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean getEnableNetworkQualityEstimator() {
            return ((RequestContextConfigOptions)this.instance).getEnableNetworkQualityEstimator();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public String getExperimentalOptions() {
            return ((RequestContextConfigOptions)this.instance).getExperimentalOptions();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public k getExperimentalOptionsBytes() {
            return ((RequestContextConfigOptions)this.instance).getExperimentalOptionsBytes();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean getHttp2Enabled() {
            return ((RequestContextConfigOptions)this.instance).getHttp2Enabled();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public long getHttpCacheMaxSize() {
            return ((RequestContextConfigOptions)this.instance).getHttpCacheMaxSize();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public int getHttpCacheMode() {
            return ((RequestContextConfigOptions)this.instance).getHttpCacheMode();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public long getMockCertVerifier() {
            return ((RequestContextConfigOptions)this.instance).getMockCertVerifier();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public int getNetworkThreadPriority() {
            return ((RequestContextConfigOptions)this.instance).getNetworkThreadPriority();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public String getQuicDefaultUserAgentId() {
            return ((RequestContextConfigOptions)this.instance).getQuicDefaultUserAgentId();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public k getQuicDefaultUserAgentIdBytes() {
            return ((RequestContextConfigOptions)this.instance).getQuicDefaultUserAgentIdBytes();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean getQuicEnabled() {
            return ((RequestContextConfigOptions)this.instance).getQuicEnabled();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public String getStoragePath() {
            return ((RequestContextConfigOptions)this.instance).getStoragePath();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public k getStoragePathBytes() {
            return ((RequestContextConfigOptions)this.instance).getStoragePathBytes();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public String getUserAgent() {
            return ((RequestContextConfigOptions)this.instance).getUserAgent();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public k getUserAgentBytes() {
            return ((RequestContextConfigOptions)this.instance).getUserAgentBytes();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean hasBrotliEnabled() {
            return ((RequestContextConfigOptions)this.instance).hasBrotliEnabled();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean hasBypassPublicKeyPinningForLocalTrustAnchors() {
            return ((RequestContextConfigOptions)this.instance).hasBypassPublicKeyPinningForLocalTrustAnchors();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean hasDisableCache() {
            return ((RequestContextConfigOptions)this.instance).hasDisableCache();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean hasEnableNetworkQualityEstimator() {
            return ((RequestContextConfigOptions)this.instance).hasEnableNetworkQualityEstimator();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean hasExperimentalOptions() {
            return ((RequestContextConfigOptions)this.instance).hasExperimentalOptions();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean hasHttp2Enabled() {
            return ((RequestContextConfigOptions)this.instance).hasHttp2Enabled();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean hasHttpCacheMaxSize() {
            return ((RequestContextConfigOptions)this.instance).hasHttpCacheMaxSize();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean hasHttpCacheMode() {
            return ((RequestContextConfigOptions)this.instance).hasHttpCacheMode();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean hasMockCertVerifier() {
            return ((RequestContextConfigOptions)this.instance).hasMockCertVerifier();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean hasNetworkThreadPriority() {
            return ((RequestContextConfigOptions)this.instance).hasNetworkThreadPriority();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean hasQuicDefaultUserAgentId() {
            return ((RequestContextConfigOptions)this.instance).hasQuicDefaultUserAgentId();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean hasQuicEnabled() {
            return ((RequestContextConfigOptions)this.instance).hasQuicEnabled();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean hasStoragePath() {
            return ((RequestContextConfigOptions)this.instance).hasStoragePath();
        }

        @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
        public boolean hasUserAgent() {
            return ((RequestContextConfigOptions)this.instance).hasUserAgent();
        }

        public Builder setBrotliEnabled(boolean z) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setBrotliEnabled(z);
            return this;
        }

        public Builder setBypassPublicKeyPinningForLocalTrustAnchors(boolean z) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setBypassPublicKeyPinningForLocalTrustAnchors(z);
            return this;
        }

        public Builder setDisableCache(boolean z) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setDisableCache(z);
            return this;
        }

        public Builder setEnableNetworkQualityEstimator(boolean z) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setEnableNetworkQualityEstimator(z);
            return this;
        }

        public Builder setExperimentalOptions(String s) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setExperimentalOptions(s);
            return this;
        }

        public Builder setExperimentalOptionsBytes(k k0) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setExperimentalOptionsBytes(k0);
            return this;
        }

        public Builder setHttp2Enabled(boolean z) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setHttp2Enabled(z);
            return this;
        }

        public Builder setHttpCacheMaxSize(long v) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setHttpCacheMaxSize(v);
            return this;
        }

        public Builder setHttpCacheMode(int v) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setHttpCacheMode(v);
            return this;
        }

        public Builder setMockCertVerifier(long v) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setMockCertVerifier(v);
            return this;
        }

        public Builder setNetworkThreadPriority(int v) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setNetworkThreadPriority(v);
            return this;
        }

        public Builder setQuicDefaultUserAgentId(String s) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setQuicDefaultUserAgentId(s);
            return this;
        }

        public Builder setQuicDefaultUserAgentIdBytes(k k0) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setQuicDefaultUserAgentIdBytes(k0);
            return this;
        }

        public Builder setQuicEnabled(boolean z) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setQuicEnabled(z);
            return this;
        }

        public Builder setStoragePath(String s) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setStoragePath(s);
            return this;
        }

        public Builder setStoragePathBytes(k k0) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setStoragePathBytes(k0);
            return this;
        }

        public Builder setUserAgent(String s) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setUserAgent(s);
            return this;
        }

        public Builder setUserAgentBytes(k k0) {
            this.copyOnWrite();
            ((RequestContextConfigOptions)this.instance).setUserAgentBytes(k0);
            return this;
        }
    }

    public static final int BROTLI_ENABLED_FIELD_NUMBER = 6;
    public static final int BYPASS_PUBLIC_KEY_PINNING_FOR_LOCAL_TRUST_ANCHORS_FIELD_NUMBER = 13;
    private static final RequestContextConfigOptions DEFAULT_INSTANCE = null;
    public static final int DISABLE_CACHE_FIELD_NUMBER = 7;
    public static final int ENABLE_NETWORK_QUALITY_ESTIMATOR_FIELD_NUMBER = 12;
    public static final int EXPERIMENTAL_OPTIONS_FIELD_NUMBER = 10;
    public static final int HTTP2_ENABLED_FIELD_NUMBER = 5;
    public static final int HTTP_CACHE_MAX_SIZE_FIELD_NUMBER = 9;
    public static final int HTTP_CACHE_MODE_FIELD_NUMBER = 8;
    public static final int MOCK_CERT_VERIFIER_FIELD_NUMBER = 11;
    public static final int NETWORK_THREAD_PRIORITY_FIELD_NUMBER = 14;
    private static volatile o0 PARSER = null;
    public static final int QUIC_DEFAULT_USER_AGENT_ID_FIELD_NUMBER = 4;
    public static final int QUIC_ENABLED_FIELD_NUMBER = 3;
    public static final int STORAGE_PATH_FIELD_NUMBER = 2;
    public static final int USER_AGENT_FIELD_NUMBER = 1;
    private int bitField0_;
    private boolean brotliEnabled_;
    private boolean bypassPublicKeyPinningForLocalTrustAnchors_;
    private boolean disableCache_;
    private boolean enableNetworkQualityEstimator_;
    private String experimentalOptions_;
    private boolean http2Enabled_;
    private long httpCacheMaxSize_;
    private int httpCacheMode_;
    private long mockCertVerifier_;
    private int networkThreadPriority_;
    private String quicDefaultUserAgentId_;
    private boolean quicEnabled_;
    private String storagePath_;
    private String userAgent_;

    static {
        RequestContextConfigOptions requestContextConfigOptions0 = new RequestContextConfigOptions();
        RequestContextConfigOptions.DEFAULT_INSTANCE = requestContextConfigOptions0;
        G.registerDefaultInstance(RequestContextConfigOptions.class, requestContextConfigOptions0);
    }

    private RequestContextConfigOptions() {
        this.userAgent_ = "";
        this.storagePath_ = "";
        this.quicDefaultUserAgentId_ = "";
        this.experimentalOptions_ = "";
    }

    private void clearBrotliEnabled() {
        this.bitField0_ &= -33;
        this.brotliEnabled_ = false;
    }

    private void clearBypassPublicKeyPinningForLocalTrustAnchors() {
        this.bitField0_ &= 0xFFFFEFFF;
        this.bypassPublicKeyPinningForLocalTrustAnchors_ = false;
    }

    private void clearDisableCache() {
        this.bitField0_ &= -65;
        this.disableCache_ = false;
    }

    private void clearEnableNetworkQualityEstimator() {
        this.bitField0_ &= 0xFFFFF7FF;
        this.enableNetworkQualityEstimator_ = false;
    }

    private void clearExperimentalOptions() {
        this.bitField0_ &= 0xFFFFFDFF;
        this.experimentalOptions_ = RequestContextConfigOptions.getDefaultInstance().getExperimentalOptions();
    }

    private void clearHttp2Enabled() {
        this.bitField0_ &= -17;
        this.http2Enabled_ = false;
    }

    private void clearHttpCacheMaxSize() {
        this.bitField0_ &= 0xFFFFFEFF;
        this.httpCacheMaxSize_ = 0L;
    }

    private void clearHttpCacheMode() {
        this.bitField0_ &= 0xFFFFFF7F;
        this.httpCacheMode_ = 0;
    }

    private void clearMockCertVerifier() {
        this.bitField0_ &= 0xFFFFFBFF;
        this.mockCertVerifier_ = 0L;
    }

    private void clearNetworkThreadPriority() {
        this.bitField0_ &= 0xFFFFDFFF;
        this.networkThreadPriority_ = 0;
    }

    private void clearQuicDefaultUserAgentId() {
        this.bitField0_ &= -9;
        this.quicDefaultUserAgentId_ = RequestContextConfigOptions.getDefaultInstance().getQuicDefaultUserAgentId();
    }

    private void clearQuicEnabled() {
        this.bitField0_ &= -5;
        this.quicEnabled_ = false;
    }

    private void clearStoragePath() {
        this.bitField0_ &= -3;
        this.storagePath_ = RequestContextConfigOptions.getDefaultInstance().getStoragePath();
    }

    private void clearUserAgent() {
        this.bitField0_ &= -2;
        this.userAgent_ = RequestContextConfigOptions.getDefaultInstance().getUserAgent();
    }

    @Override  // com.google.protobuf.G
    public final Object dynamicMethod(F f0, Object object0, Object object1) {
        switch(f0.ordinal()) {
            case 0: {
                return (byte)1;
            }
            case 1: {
                return null;
            }
            case 2: {
                return G.newMessageInfo(RequestContextConfigOptions.DEFAULT_INSTANCE, "\u0001\u000E\u0000\u0001\u0001\u000E\u000E\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဇ\u0002\u0004ဈ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006\bင\u0007\tဂ\b\nဈ\t\u000Bဂ\n\fဇ\u000B\rဇ\f\u000Eင\r", new Object[]{"bitField0_", "userAgent_", "storagePath_", "quicEnabled_", "quicDefaultUserAgentId_", "http2Enabled_", "brotliEnabled_", "disableCache_", "httpCacheMode_", "httpCacheMaxSize_", "experimentalOptions_", "mockCertVerifier_", "enableNetworkQualityEstimator_", "bypassPublicKeyPinningForLocalTrustAnchors_", "networkThreadPriority_"});
            }
            case 3: {
                return new RequestContextConfigOptions();
            }
            case 4: {
                return new Builder(0);
            }
            case 5: {
                return RequestContextConfigOptions.DEFAULT_INSTANCE;
            }
            case 6: {
                o0 o00 = RequestContextConfigOptions.PARSER;
                if(o00 == null) {
                    Class class0 = RequestContextConfigOptions.class;
                    synchronized(class0) {
                        o0 o01 = RequestContextConfigOptions.PARSER;
                        if(o01 == null) {
                            o01 = new C();  // 初始化器: Ljava/lang/Object;-><init>()V
                            RequestContextConfigOptions.PARSER = o01;
                        }
                        return o01;
                    }
                }
                return o00;
            }
            default: {
                throw new UnsupportedOperationException();
            }
        }
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean getBrotliEnabled() {
        return this.brotliEnabled_;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean getBypassPublicKeyPinningForLocalTrustAnchors() {
        return this.bypassPublicKeyPinningForLocalTrustAnchors_;
    }

    public static RequestContextConfigOptions getDefaultInstance() {
        return RequestContextConfigOptions.DEFAULT_INSTANCE;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean getDisableCache() {
        return this.disableCache_;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean getEnableNetworkQualityEstimator() {
        return this.enableNetworkQualityEstimator_;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public String getExperimentalOptions() {
        return this.experimentalOptions_;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public k getExperimentalOptionsBytes() {
        return k.m(this.experimentalOptions_);
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean getHttp2Enabled() {
        return this.http2Enabled_;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public long getHttpCacheMaxSize() {
        return this.httpCacheMaxSize_;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public int getHttpCacheMode() {
        return this.httpCacheMode_;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public long getMockCertVerifier() {
        return this.mockCertVerifier_;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public int getNetworkThreadPriority() {
        return this.networkThreadPriority_;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public String getQuicDefaultUserAgentId() {
        return this.quicDefaultUserAgentId_;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public k getQuicDefaultUserAgentIdBytes() {
        return k.m(this.quicDefaultUserAgentId_);
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean getQuicEnabled() {
        return this.quicEnabled_;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public String getStoragePath() {
        return this.storagePath_;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public k getStoragePathBytes() {
        return k.m(this.storagePath_);
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public String getUserAgent() {
        return this.userAgent_;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public k getUserAgentBytes() {
        return k.m(this.userAgent_);
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean hasBrotliEnabled() {
        return (this.bitField0_ & 0x20) != 0;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean hasBypassPublicKeyPinningForLocalTrustAnchors() {
        return (this.bitField0_ & 0x1000) != 0;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean hasDisableCache() {
        return (this.bitField0_ & 0x40) != 0;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean hasEnableNetworkQualityEstimator() {
        return (this.bitField0_ & 0x800) != 0;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean hasExperimentalOptions() {
        return (this.bitField0_ & 0x200) != 0;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean hasHttp2Enabled() {
        return (this.bitField0_ & 16) != 0;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean hasHttpCacheMaxSize() {
        return (this.bitField0_ & 0x100) != 0;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean hasHttpCacheMode() {
        return (this.bitField0_ & 0x80) != 0;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean hasMockCertVerifier() {
        return (this.bitField0_ & 0x400) != 0;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean hasNetworkThreadPriority() {
        return (this.bitField0_ & 0x2000) != 0;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean hasQuicDefaultUserAgentId() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean hasQuicEnabled() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean hasStoragePath() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override  // org.chromium.net.RequestContextConfigOptionsOrBuilder
    public boolean hasUserAgent() {
        return (this.bitField0_ & 1) != 0;
    }

    public static Builder newBuilder() {
        return (Builder)RequestContextConfigOptions.DEFAULT_INSTANCE.createBuilder();
    }

    public static Builder newBuilder(RequestContextConfigOptions requestContextConfigOptions0) {
        return (Builder)RequestContextConfigOptions.DEFAULT_INSTANCE.createBuilder(requestContextConfigOptions0);
    }

    public static RequestContextConfigOptions parseDelimitedFrom(InputStream inputStream0) {
        return (RequestContextConfigOptions)G.parseDelimitedFrom(RequestContextConfigOptions.DEFAULT_INSTANCE, inputStream0);
    }

    public static RequestContextConfigOptions parseDelimitedFrom(InputStream inputStream0, v v0) {
        return (RequestContextConfigOptions)G.parseDelimitedFrom(RequestContextConfigOptions.DEFAULT_INSTANCE, inputStream0, v0);
    }

    public static RequestContextConfigOptions parseFrom(k k0) {
        return (RequestContextConfigOptions)G.parseFrom(RequestContextConfigOptions.DEFAULT_INSTANCE, k0);
    }

    public static RequestContextConfigOptions parseFrom(k k0, v v0) {
        return (RequestContextConfigOptions)G.parseFrom(RequestContextConfigOptions.DEFAULT_INSTANCE, k0, v0);
    }

    public static RequestContextConfigOptions parseFrom(o o0) {
        return (RequestContextConfigOptions)G.parseFrom(RequestContextConfigOptions.DEFAULT_INSTANCE, o0);
    }

    public static RequestContextConfigOptions parseFrom(o o0, v v0) {
        return (RequestContextConfigOptions)G.parseFrom(RequestContextConfigOptions.DEFAULT_INSTANCE, o0, v0);
    }

    public static RequestContextConfigOptions parseFrom(InputStream inputStream0) {
        return (RequestContextConfigOptions)G.parseFrom(RequestContextConfigOptions.DEFAULT_INSTANCE, inputStream0);
    }

    public static RequestContextConfigOptions parseFrom(InputStream inputStream0, v v0) {
        return (RequestContextConfigOptions)G.parseFrom(RequestContextConfigOptions.DEFAULT_INSTANCE, inputStream0, v0);
    }

    public static RequestContextConfigOptions parseFrom(ByteBuffer byteBuffer0) {
        return (RequestContextConfigOptions)G.parseFrom(RequestContextConfigOptions.DEFAULT_INSTANCE, byteBuffer0);
    }

    public static RequestContextConfigOptions parseFrom(ByteBuffer byteBuffer0, v v0) {
        return (RequestContextConfigOptions)G.parseFrom(RequestContextConfigOptions.DEFAULT_INSTANCE, byteBuffer0, v0);
    }

    public static RequestContextConfigOptions parseFrom(byte[] arr_b) {
        return (RequestContextConfigOptions)G.parseFrom(RequestContextConfigOptions.DEFAULT_INSTANCE, arr_b);
    }

    public static RequestContextConfigOptions parseFrom(byte[] arr_b, v v0) {
        return (RequestContextConfigOptions)G.parseFrom(RequestContextConfigOptions.DEFAULT_INSTANCE, arr_b, v0);
    }

    public static o0 parser() {
        return RequestContextConfigOptions.DEFAULT_INSTANCE.getParserForType();
    }

    private void setBrotliEnabled(boolean z) {
        this.bitField0_ |= 0x20;
        this.brotliEnabled_ = z;
    }

    private void setBypassPublicKeyPinningForLocalTrustAnchors(boolean z) {
        this.bitField0_ |= 0x1000;
        this.bypassPublicKeyPinningForLocalTrustAnchors_ = z;
    }

    private void setDisableCache(boolean z) {
        this.bitField0_ |= 0x40;
        this.disableCache_ = z;
    }

    private void setEnableNetworkQualityEstimator(boolean z) {
        this.bitField0_ |= 0x800;
        this.enableNetworkQualityEstimator_ = z;
    }

    private void setExperimentalOptions(String s) {
        s.getClass();
        this.bitField0_ |= 0x200;
        this.experimentalOptions_ = s;
    }

    private void setExperimentalOptionsBytes(k k0) {
        this.experimentalOptions_ = k0.t();
        this.bitField0_ |= 0x200;
    }

    private void setHttp2Enabled(boolean z) {
        this.bitField0_ |= 16;
        this.http2Enabled_ = z;
    }

    private void setHttpCacheMaxSize(long v) {
        this.bitField0_ |= 0x100;
        this.httpCacheMaxSize_ = v;
    }

    private void setHttpCacheMode(int v) {
        this.bitField0_ |= 0x80;
        this.httpCacheMode_ = v;
    }

    private void setMockCertVerifier(long v) {
        this.bitField0_ |= 0x400;
        this.mockCertVerifier_ = v;
    }

    private void setNetworkThreadPriority(int v) {
        this.bitField0_ |= 0x2000;
        this.networkThreadPriority_ = v;
    }

    private void setQuicDefaultUserAgentId(String s) {
        s.getClass();
        this.bitField0_ |= 8;
        this.quicDefaultUserAgentId_ = s;
    }

    private void setQuicDefaultUserAgentIdBytes(k k0) {
        this.quicDefaultUserAgentId_ = k0.t();
        this.bitField0_ |= 8;
    }

    private void setQuicEnabled(boolean z) {
        this.bitField0_ |= 4;
        this.quicEnabled_ = z;
    }

    private void setStoragePath(String s) {
        s.getClass();
        this.bitField0_ |= 2;
        this.storagePath_ = s;
    }

    private void setStoragePathBytes(k k0) {
        this.storagePath_ = k0.t();
        this.bitField0_ |= 2;
    }

    private void setUserAgent(String s) {
        s.getClass();
        this.bitField0_ |= 1;
        this.userAgent_ = s;
    }

    private void setUserAgentBytes(k k0) {
        this.userAgent_ = k0.t();
        this.bitField0_ |= 1;
    }
}

