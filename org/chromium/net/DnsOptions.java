package org.chromium.net;

import j..time.Duration;

public final class DnsOptions {
    public static final class Builder {
        private Boolean mEnableStaleDns;
        private Boolean mPersistHostCache;
        private Long mPersistHostCachePeriodMillis;
        private Boolean mPreestablishConnectionsToStaleDnsResults;
        private StaleDnsOptions mStaleDnsOptions;
        private Boolean mUseBuiltInDnsResolver;

        public DnsOptions build() {
            return new DnsOptions(this);
        }

        public Builder enableStaleDns(boolean z) {
            this.mEnableStaleDns = Boolean.valueOf(z);
            return this;
        }

        public Builder persistHostCache(boolean z) {
            this.mPersistHostCache = Boolean.valueOf(z);
            return this;
        }

        @Experimental
        public Builder preestablishConnectionsToStaleDnsResults(boolean z) {
            this.mPreestablishConnectionsToStaleDnsResults = Boolean.valueOf(z);
            return this;
        }

        public Builder setPersistDelay(Duration duration0) {
            return this.setPersistHostCachePeriodMillis(duration0.toMillis());
        }

        public Builder setPersistHostCachePeriodMillis(long v) {
            this.mPersistHostCachePeriodMillis = v;
            return this;
        }

        @Experimental
        public Builder setStaleDnsOptions(org.chromium.net.DnsOptions.StaleDnsOptions.Builder dnsOptions$StaleDnsOptions$Builder0) {
            return this.setStaleDnsOptions(dnsOptions$StaleDnsOptions$Builder0.build());
        }

        public Builder setStaleDnsOptions(StaleDnsOptions dnsOptions$StaleDnsOptions0) {
            this.mStaleDnsOptions = dnsOptions$StaleDnsOptions0;
            return this;
        }

        public Builder useBuiltInDnsResolver(boolean z) {
            this.mUseBuiltInDnsResolver = Boolean.valueOf(z);
            return this;
        }
    }

    public @interface Experimental {
    }

    public static class StaleDnsOptions {
        public static final class org.chromium.net.DnsOptions.StaleDnsOptions.Builder {
            private Boolean mAllowCrossNetworkUsage;
            private Long mFreshLookupTimeoutMillis;
            private Long mMaxExpiredDelayMillis;
            private Boolean mUseStaleOnNameNotResolved;

            public org.chromium.net.DnsOptions.StaleDnsOptions.Builder allowCrossNetworkUsage(boolean z) {
                this.mAllowCrossNetworkUsage = Boolean.valueOf(z);
                return this;
            }

            public StaleDnsOptions build() {
                return new StaleDnsOptions(this);
            }

            public org.chromium.net.DnsOptions.StaleDnsOptions.Builder setFreshLookupTimeout(Duration duration0) {
                return this.setFreshLookupTimeoutMillis(duration0.toMillis());
            }

            public org.chromium.net.DnsOptions.StaleDnsOptions.Builder setFreshLookupTimeoutMillis(long v) {
                this.mFreshLookupTimeoutMillis = v;
                return this;
            }

            public org.chromium.net.DnsOptions.StaleDnsOptions.Builder setMaxExpiredDelayMillis(long v) {
                this.mMaxExpiredDelayMillis = v;
                return this;
            }

            public org.chromium.net.DnsOptions.StaleDnsOptions.Builder setMaxExpiredDelayMillis(Duration duration0) {
                return this.setMaxExpiredDelayMillis(duration0.toMillis());
            }

            public org.chromium.net.DnsOptions.StaleDnsOptions.Builder useStaleOnNameNotResolved(boolean z) {
                this.mUseStaleOnNameNotResolved = Boolean.valueOf(z);
                return this;
            }
        }

        private final Boolean mAllowCrossNetworkUsage;
        private final Long mFreshLookupTimeoutMillis;
        private final Long mMaxExpiredDelayMillis;
        private final Boolean mUseStaleOnNameNotResolved;

        public StaleDnsOptions(org.chromium.net.DnsOptions.StaleDnsOptions.Builder dnsOptions$StaleDnsOptions$Builder0) {
            this.mFreshLookupTimeoutMillis = dnsOptions$StaleDnsOptions$Builder0.mFreshLookupTimeoutMillis;
            this.mMaxExpiredDelayMillis = dnsOptions$StaleDnsOptions$Builder0.mMaxExpiredDelayMillis;
            this.mAllowCrossNetworkUsage = dnsOptions$StaleDnsOptions$Builder0.mAllowCrossNetworkUsage;
            this.mUseStaleOnNameNotResolved = dnsOptions$StaleDnsOptions$Builder0.mUseStaleOnNameNotResolved;
        }

        public static org.chromium.net.DnsOptions.StaleDnsOptions.Builder builder() {
            return new org.chromium.net.DnsOptions.StaleDnsOptions.Builder();
        }

        public Boolean getAllowCrossNetworkUsage() {
            return this.mAllowCrossNetworkUsage;
        }

        public Long getFreshLookupTimeoutMillis() {
            return this.mFreshLookupTimeoutMillis;
        }

        public Long getMaxExpiredDelayMillis() {
            return this.mMaxExpiredDelayMillis;
        }

        public Boolean getUseStaleOnNameNotResolved() {
            return this.mUseStaleOnNameNotResolved;
        }
    }

    private final Boolean mEnableStaleDns;
    private final Boolean mPersistHostCache;
    private final Long mPersistHostCachePeriodMillis;
    private final Boolean mPreestablishConnectionsToStaleDnsResults;
    private final StaleDnsOptions mStaleDnsOptions;
    private final Boolean mUseBuiltInDnsResolver;

    public DnsOptions(Builder dnsOptions$Builder0) {
        this.mEnableStaleDns = dnsOptions$Builder0.mEnableStaleDns;
        this.mStaleDnsOptions = dnsOptions$Builder0.mStaleDnsOptions;
        this.mPersistHostCachePeriodMillis = dnsOptions$Builder0.mPersistHostCachePeriodMillis;
        this.mPreestablishConnectionsToStaleDnsResults = dnsOptions$Builder0.mPreestablishConnectionsToStaleDnsResults;
        this.mUseBuiltInDnsResolver = dnsOptions$Builder0.mUseBuiltInDnsResolver;
        this.mPersistHostCache = dnsOptions$Builder0.mPersistHostCache;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Boolean getEnableStaleDns() {
        return this.mEnableStaleDns;
    }

    public Boolean getPersistHostCache() {
        return this.mPersistHostCache;
    }

    public Long getPersistHostCachePeriodMillis() {
        return this.mPersistHostCachePeriodMillis;
    }

    public Boolean getPreestablishConnectionsToStaleDnsResults() {
        return this.mPreestablishConnectionsToStaleDnsResults;
    }

    public StaleDnsOptions getStaleDnsOptions() {
        return this.mStaleDnsOptions;
    }

    public Boolean getUseBuiltInDnsResolver() {
        return this.mUseBuiltInDnsResolver;
    }
}

