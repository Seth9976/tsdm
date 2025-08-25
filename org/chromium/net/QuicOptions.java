package org.chromium.net;

import j..util.DesugarCollections;
import java.util.LinkedHashSet;
import java.util.Set;

public class QuicOptions {
    public static class Builder {
        private final Set mClientConnectionOptions;
        private Boolean mCloseSessionsOnIpChange;
        private final Set mConnectionOptions;
        private Long mCryptoHandshakeTimeoutSeconds;
        private Boolean mDelayJobsWithAvailableSpdySession;
        private Boolean mEnableTlsZeroRtt;
        private final Set mEnabledQuicVersions;
        private final Set mExtraQuicheFlags;
        private Boolean mGoawaySessionsOnIpChange;
        private String mHandshakeUserAgent;
        private Long mIdleConnectionTimeoutSeconds;
        private Integer mInMemoryServerConfigsCacheSize;
        private Boolean mIncreaseBrokenServicePeriodExponentially;
        private Long mInitialBrokenServicePeriodSeconds;
        private Long mPreCryptoHandshakeIdleTimeoutSeconds;
        private final Set mQuicHostAllowlist;
        private Long mRetransmittableOnWireTimeoutMillis;
        private Boolean mRetryWithoutAltSvcOnQuicErrors;

        public Builder() {
            this.mQuicHostAllowlist = new LinkedHashSet();
            this.mEnabledQuicVersions = new LinkedHashSet();
            this.mConnectionOptions = new LinkedHashSet();
            this.mClientConnectionOptions = new LinkedHashSet();
            this.mExtraQuicheFlags = new LinkedHashSet();
        }

        public Builder addAllowedQuicHost(String s) {
            this.mQuicHostAllowlist.add(s);
            return this;
        }

        @QuichePassthroughOption
        public Builder addClientConnectionOption(String s) {
            this.mClientConnectionOptions.add(s);
            return this;
        }

        @QuichePassthroughOption
        public Builder addConnectionOption(String s) {
            this.mConnectionOptions.add(s);
            return this;
        }

        @QuichePassthroughOption
        public Builder addEnabledQuicVersion(String s) {
            this.mEnabledQuicVersions.add(s);
            return this;
        }

        @QuichePassthroughOption
        public Builder addExtraQuicheFlag(String s) {
            this.mExtraQuicheFlags.add(s);
            return this;
        }

        public QuicOptions build() {
            return new QuicOptions(this);
        }

        @Experimental
        public Builder closeSessionsOnIpChange(boolean z) {
            this.mCloseSessionsOnIpChange = Boolean.valueOf(z);
            return this;
        }

        @Experimental
        public Builder delayJobsWithAvailableSpdySession(boolean z) {
            this.mDelayJobsWithAvailableSpdySession = Boolean.valueOf(z);
            return this;
        }

        @Experimental
        public Builder enableTlsZeroRtt(boolean z) {
            this.mEnableTlsZeroRtt = Boolean.valueOf(z);
            return this;
        }

        @Experimental
        public Builder goawaySessionsOnIpChange(boolean z) {
            this.mGoawaySessionsOnIpChange = Boolean.valueOf(z);
            return this;
        }

        @Experimental
        public Builder increaseBrokenServicePeriodExponentially(boolean z) {
            this.mIncreaseBrokenServicePeriodExponentially = Boolean.valueOf(z);
            return this;
        }

        @Experimental
        public Builder retryWithoutAltSvcOnQuicErrors(boolean z) {
            this.mRetryWithoutAltSvcOnQuicErrors = Boolean.valueOf(z);
            return this;
        }

        @Experimental
        public Builder setCryptoHandshakeTimeoutSeconds(long v) {
            this.mCryptoHandshakeTimeoutSeconds = v;
            return this;
        }

        public Builder setHandshakeUserAgent(String s) {
            this.mHandshakeUserAgent = s;
            return this;
        }

        public Builder setIdleConnectionTimeoutSeconds(long v) {
            this.mIdleConnectionTimeoutSeconds = v;
            return this;
        }

        public Builder setInMemoryServerConfigsCacheSize(int v) {
            this.mInMemoryServerConfigsCacheSize = v;
            return this;
        }

        @Experimental
        public Builder setInitialBrokenServicePeriodSeconds(long v) {
            this.mInitialBrokenServicePeriodSeconds = v;
            return this;
        }

        @Experimental
        public Builder setPreCryptoHandshakeIdleTimeoutSeconds(long v) {
            this.mPreCryptoHandshakeIdleTimeoutSeconds = v;
            return this;
        }

        @Experimental
        public Builder setRetransmittableOnWireTimeoutMillis(long v) {
            this.mRetransmittableOnWireTimeoutMillis = v;
            return this;
        }
    }

    public @interface Experimental {
    }

    public @interface QuichePassthroughOption {
    }

    private final Set mClientConnectionOptions;
    private final Boolean mCloseSessionsOnIpChange;
    private final Set mConnectionOptions;
    private final Long mCryptoHandshakeTimeoutSeconds;
    private final Boolean mDelayJobsWithAvailableSpdySession;
    private final Boolean mEnableTlsZeroRtt;
    private final Set mEnabledQuicVersions;
    private final Set mExtraQuicheFlags;
    private final Boolean mGoawaySessionsOnIpChange;
    private final String mHandshakeUserAgent;
    private final Long mIdleConnectionTimeoutSeconds;
    private final Integer mInMemoryServerConfigsCacheSize;
    private final Boolean mIncreaseBrokenServicePeriodExponentially;
    private final Long mInitialBrokenServicePeriodSeconds;
    private final Long mPreCryptoHandshakeIdleTimeoutSeconds;
    private final Set mQuicHostAllowlist;
    private final Long mRetransmittableOnWireTimeoutMillis;
    private final Boolean mRetryWithoutAltSvcOnQuicErrors;

    public QuicOptions(Builder quicOptions$Builder0) {
        this.mQuicHostAllowlist = DesugarCollections.unmodifiableSet(new LinkedHashSet(quicOptions$Builder0.mQuicHostAllowlist));
        this.mEnabledQuicVersions = DesugarCollections.unmodifiableSet(new LinkedHashSet(quicOptions$Builder0.mEnabledQuicVersions));
        this.mConnectionOptions = DesugarCollections.unmodifiableSet(new LinkedHashSet(quicOptions$Builder0.mConnectionOptions));
        this.mClientConnectionOptions = DesugarCollections.unmodifiableSet(new LinkedHashSet(quicOptions$Builder0.mClientConnectionOptions));
        this.mInMemoryServerConfigsCacheSize = quicOptions$Builder0.mInMemoryServerConfigsCacheSize;
        this.mHandshakeUserAgent = quicOptions$Builder0.mHandshakeUserAgent;
        this.mRetryWithoutAltSvcOnQuicErrors = quicOptions$Builder0.mRetryWithoutAltSvcOnQuicErrors;
        this.mEnableTlsZeroRtt = quicOptions$Builder0.mEnableTlsZeroRtt;
        this.mPreCryptoHandshakeIdleTimeoutSeconds = quicOptions$Builder0.mPreCryptoHandshakeIdleTimeoutSeconds;
        this.mCryptoHandshakeTimeoutSeconds = quicOptions$Builder0.mCryptoHandshakeTimeoutSeconds;
        this.mIdleConnectionTimeoutSeconds = quicOptions$Builder0.mIdleConnectionTimeoutSeconds;
        this.mRetransmittableOnWireTimeoutMillis = quicOptions$Builder0.mRetransmittableOnWireTimeoutMillis;
        this.mCloseSessionsOnIpChange = quicOptions$Builder0.mCloseSessionsOnIpChange;
        this.mGoawaySessionsOnIpChange = quicOptions$Builder0.mGoawaySessionsOnIpChange;
        this.mInitialBrokenServicePeriodSeconds = quicOptions$Builder0.mInitialBrokenServicePeriodSeconds;
        this.mIncreaseBrokenServicePeriodExponentially = quicOptions$Builder0.mIncreaseBrokenServicePeriodExponentially;
        this.mDelayJobsWithAvailableSpdySession = quicOptions$Builder0.mDelayJobsWithAvailableSpdySession;
        this.mExtraQuicheFlags = DesugarCollections.unmodifiableSet(new LinkedHashSet(quicOptions$Builder0.mExtraQuicheFlags));
    }

    public static Builder builder() {
        return new Builder();
    }

    public Set getClientConnectionOptions() {
        return this.mClientConnectionOptions;
    }

    public Boolean getCloseSessionsOnIpChange() {
        return this.mCloseSessionsOnIpChange;
    }

    public Set getConnectionOptions() {
        return this.mConnectionOptions;
    }

    public Long getCryptoHandshakeTimeoutSeconds() {
        return this.mCryptoHandshakeTimeoutSeconds;
    }

    public Boolean getDelayJobsWithAvailableSpdySession() {
        return this.mDelayJobsWithAvailableSpdySession;
    }

    public Boolean getEnableTlsZeroRtt() {
        return this.mEnableTlsZeroRtt;
    }

    public Set getEnabledQuicVersions() {
        return this.mEnabledQuicVersions;
    }

    public Set getExtraQuicheFlags() {
        return this.mExtraQuicheFlags;
    }

    public Boolean getGoawaySessionsOnIpChange() {
        return this.mGoawaySessionsOnIpChange;
    }

    public String getHandshakeUserAgent() {
        return this.mHandshakeUserAgent;
    }

    public Long getIdleConnectionTimeoutSeconds() {
        return this.mIdleConnectionTimeoutSeconds;
    }

    public Integer getInMemoryServerConfigsCacheSize() {
        return this.mInMemoryServerConfigsCacheSize;
    }

    public Boolean getIncreaseBrokenServicePeriodExponentially() {
        return this.mIncreaseBrokenServicePeriodExponentially;
    }

    public Long getInitialBrokenServicePeriodSeconds() {
        return this.mInitialBrokenServicePeriodSeconds;
    }

    public Long getPreCryptoHandshakeIdleTimeoutSeconds() {
        return this.mPreCryptoHandshakeIdleTimeoutSeconds;
    }

    public Set getQuicHostAllowlist() {
        return this.mQuicHostAllowlist;
    }

    public Long getRetransmittableOnWireTimeoutMillis() {
        return this.mRetransmittableOnWireTimeoutMillis;
    }

    public Boolean getRetryWithoutAltSvcOnQuicErrors() {
        return this.mRetryWithoutAltSvcOnQuicErrors;
    }
}

