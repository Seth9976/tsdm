package org.chromium.net;

import android.content.Context;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated
public abstract class ExperimentalCronetEngine extends CronetEngine {
    public static class Builder extends org.chromium.net.CronetEngine.Builder {
        @FunctionalInterface
        interface ExperimentalOptionsPatch {
            void applyTo(JSONObject arg1);
        }

        private final List mExperimentalOptionsPatches;
        private JSONObject mParsedExperimentalOptions;

        public Builder(Context context0) {
            super(context0);
            this.mExperimentalOptionsPatches = new ArrayList();
        }

        public Builder(ICronetEngineBuilder iCronetEngineBuilder0) {
            super(iCronetEngineBuilder0);
            this.mExperimentalOptionsPatches = new ArrayList();
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        public org.chromium.net.CronetEngine.Builder addPublicKeyPins(String s, Set set0, boolean z, Date date0) {
            return this.addPublicKeyPins(s, set0, z, date0);
        }

        public Builder addPublicKeyPins(String s, Set set0, boolean z, Date date0) {
            super.addPublicKeyPins(s, set0, z, date0);
            return this;
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        public org.chromium.net.CronetEngine.Builder addQuicHint(String s, int v, int v1) {
            return this.addQuicHint(s, v, v1);
        }

        public Builder addQuicHint(String s, int v, int v1) {
            super.addQuicHint(s, v, v1);
            return this;
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        public CronetEngine build() {
            return this.build();
        }

        public ExperimentalCronetEngine build() {
            if(this.mParsedExperimentalOptions == null && this.mExperimentalOptionsPatches.isEmpty()) {
                return this.mBuilderDelegate.build();
            }
            if(this.mParsedExperimentalOptions == null) {
                this.mParsedExperimentalOptions = new JSONObject();
            }
            for(Object object0: this.mExperimentalOptionsPatches) {
                ExperimentalOptionsPatch experimentalCronetEngine$Builder$ExperimentalOptionsPatch0 = (ExperimentalOptionsPatch)object0;
                try {
                    experimentalCronetEngine$Builder$ExperimentalOptionsPatch0.applyTo(this.mParsedExperimentalOptions);
                }
                catch(JSONException jSONException0) {
                    throw new IllegalStateException("Unable to apply JSON patch!", jSONException0);
                }
            }
            this.mBuilderDelegate.setExperimentalOptions(this.mParsedExperimentalOptions.toString());
            return this.mBuilderDelegate.build();
        }

        private static JSONObject createDefaultIfAbsent(JSONObject jSONObject0, String s) {
            JSONObject jSONObject1 = jSONObject0.optJSONObject(s);
            if(jSONObject1 == null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject0.put(s, jSONObject2);
                    return jSONObject2;
                }
                catch(JSONException jSONException0) {
                    throw new IllegalArgumentException("Failed adding a default object for key [" + s + "]", jSONException0);
                }
            }
            return jSONObject1;
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        public org.chromium.net.CronetEngine.Builder enableHttp2(boolean z) {
            return this.enableHttp2(z);
        }

        public Builder enableHttp2(boolean z) {
            super.enableHttp2(z);
            return this;
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        public org.chromium.net.CronetEngine.Builder enableHttpCache(int v, long v1) {
            return this.enableHttpCache(v, v1);
        }

        public Builder enableHttpCache(int v, long v1) {
            super.enableHttpCache(v, v1);
            return this;
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        public org.chromium.net.CronetEngine.Builder enableNetworkQualityEstimator(boolean z) {
            return this.enableNetworkQualityEstimator(z);
        }

        public Builder enableNetworkQualityEstimator(boolean z) {
            super.enableNetworkQualityEstimator(z);
            return this;
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        public org.chromium.net.CronetEngine.Builder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean z) {
            return this.enablePublicKeyPinningBypassForLocalTrustAnchors(z);
        }

        public Builder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean z) {
            super.enablePublicKeyPinningBypassForLocalTrustAnchors(z);
            return this;
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        public org.chromium.net.CronetEngine.Builder enableQuic(boolean z) {
            return this.enableQuic(z);
        }

        public Builder enableQuic(boolean z) {
            super.enableQuic(z);
            return this;
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        public org.chromium.net.CronetEngine.Builder enableSdch(boolean z) {
            return this;
        }

        public Builder enableSdch(boolean z) [...] // Inlined contents

        public ICronetEngineBuilder getBuilderDelegate() {
            return this.mBuilderDelegate;
        }

        private static void lambda$setConnectionMigrationOptions$2(ConnectionMigrationOptions connectionMigrationOptions0, JSONObject jSONObject0) {
            JSONObject jSONObject1 = Builder.createDefaultIfAbsent(jSONObject0, "QUIC");
            if(connectionMigrationOptions0.getEnableDefaultNetworkMigration() != null) {
                jSONObject1.put("migrate_sessions_on_network_change_v2", connectionMigrationOptions0.getEnableDefaultNetworkMigration());
            }
            if(connectionMigrationOptions0.getAllowServerMigration() != null) {
                jSONObject1.put("allow_server_migration", connectionMigrationOptions0.getAllowServerMigration());
            }
            if(connectionMigrationOptions0.getMigrateIdleConnections() != null) {
                jSONObject1.put("migrate_idle_sessions", connectionMigrationOptions0.getMigrateIdleConnections());
            }
            if(connectionMigrationOptions0.getIdleMigrationPeriodSeconds() != null) {
                jSONObject1.put("idle_session_migration_period_seconds", connectionMigrationOptions0.getIdleMigrationPeriodSeconds());
            }
            if(connectionMigrationOptions0.getRetryPreHandshakeErrorsOnAlternateNetwork() != null) {
                jSONObject1.put("retry_on_alternate_network_before_handshake", connectionMigrationOptions0.getRetryPreHandshakeErrorsOnAlternateNetwork());
            }
            if(connectionMigrationOptions0.getMaxTimeOnNonDefaultNetworkSeconds() != null) {
                jSONObject1.put("max_time_on_non_default_network_seconds", connectionMigrationOptions0.getMaxTimeOnNonDefaultNetworkSeconds());
            }
            if(connectionMigrationOptions0.getMaxPathDegradingEagerMigrationsCount() != null) {
                jSONObject1.put("max_migrations_to_non_default_network_on_path_degrading", connectionMigrationOptions0.getMaxPathDegradingEagerMigrationsCount());
            }
            if(connectionMigrationOptions0.getMaxWriteErrorEagerMigrationsCount() != null) {
                jSONObject1.put("max_migrations_to_non_default_network_on_write_error", connectionMigrationOptions0.getMaxWriteErrorEagerMigrationsCount());
            }
            if(connectionMigrationOptions0.getEnablePathDegradationMigration() != null) {
                boolean z = connectionMigrationOptions0.getEnablePathDegradationMigration().booleanValue();
                if(connectionMigrationOptions0.getAllowNonDefaultNetworkUsage() != null) {
                    boolean z1 = connectionMigrationOptions0.getAllowNonDefaultNetworkUsage().booleanValue();
                    if(!z && z1) {
                        throw new IllegalArgumentException("Unable to turn on non-default network usage without path degradation migration!");
                    }
                    if(z && z1) {
                        jSONObject1.put("migrate_sessions_early_v2", true);
                        return;
                    }
                    jSONObject1.put("migrate_sessions_early_v2", false);
                }
                jSONObject1.put("allow_port_migration", z);
            }
        }

        private static void lambda$setDnsOptions$1(DnsOptions dnsOptions0, JSONObject jSONObject0) {
            JSONObject jSONObject1 = Builder.createDefaultIfAbsent(jSONObject0, "AsyncDNS");
            if(dnsOptions0.getUseBuiltInDnsResolver() != null) {
                jSONObject1.put("enable", dnsOptions0.getUseBuiltInDnsResolver());
            }
            JSONObject jSONObject2 = Builder.createDefaultIfAbsent(jSONObject0, "StaleDNS");
            if(dnsOptions0.getEnableStaleDns() != null) {
                jSONObject2.put("enable", dnsOptions0.getEnableStaleDns());
            }
            if(dnsOptions0.getPersistHostCache() != null) {
                jSONObject2.put("persist_to_disk", dnsOptions0.getPersistHostCache());
            }
            if(dnsOptions0.getPersistHostCachePeriodMillis() != null) {
                jSONObject2.put("persist_delay_ms", dnsOptions0.getPersistHostCachePeriodMillis());
            }
            if(dnsOptions0.getStaleDnsOptions() != null) {
                StaleDnsOptions dnsOptions$StaleDnsOptions0 = dnsOptions0.getStaleDnsOptions();
                if(dnsOptions$StaleDnsOptions0.getAllowCrossNetworkUsage() != null) {
                    jSONObject2.put("allow_other_network", dnsOptions$StaleDnsOptions0.getAllowCrossNetworkUsage());
                }
                if(dnsOptions$StaleDnsOptions0.getFreshLookupTimeoutMillis() != null) {
                    jSONObject2.put("delay_ms", dnsOptions$StaleDnsOptions0.getFreshLookupTimeoutMillis());
                }
                if(dnsOptions$StaleDnsOptions0.getUseStaleOnNameNotResolved() != null) {
                    jSONObject2.put("use_stale_on_name_not_resolved", dnsOptions$StaleDnsOptions0.getUseStaleOnNameNotResolved());
                }
                if(dnsOptions$StaleDnsOptions0.getMaxExpiredDelayMillis() != null) {
                    jSONObject2.put("max_expired_time_ms", dnsOptions$StaleDnsOptions0.getMaxExpiredDelayMillis());
                }
            }
            JSONObject jSONObject3 = Builder.createDefaultIfAbsent(jSONObject0, "QUIC");
            if(dnsOptions0.getPreestablishConnectionsToStaleDnsResults() != null) {
                jSONObject3.put("race_stale_dns_on_connection", dnsOptions0.getPreestablishConnectionsToStaleDnsResults());
            }
        }

        private static void lambda$setQuicOptions$0(QuicOptions quicOptions0, JSONObject jSONObject0) {
            JSONObject jSONObject1 = Builder.createDefaultIfAbsent(jSONObject0, "QUIC");
            if(!quicOptions0.getQuicHostAllowlist().isEmpty()) {
                StringBuilder stringBuilder0 = new StringBuilder();
                Iterator iterator0 = quicOptions0.getQuicHostAllowlist().iterator();
                if(iterator0.hasNext()) {
                    while(true) {
                        Object object0 = iterator0.next();
                        stringBuilder0.append(((CharSequence)object0));
                        if(!iterator0.hasNext()) {
                            break;
                        }
                        stringBuilder0.append(",");
                    }
                }
                jSONObject1.put("host_whitelist", stringBuilder0.toString());
            }
            if(!quicOptions0.getEnabledQuicVersions().isEmpty()) {
                StringBuilder stringBuilder1 = new StringBuilder();
                Iterator iterator1 = quicOptions0.getEnabledQuicVersions().iterator();
                if(iterator1.hasNext()) {
                    while(true) {
                        Object object1 = iterator1.next();
                        stringBuilder1.append(((CharSequence)object1));
                        if(!iterator1.hasNext()) {
                            break;
                        }
                        stringBuilder1.append(",");
                    }
                }
                jSONObject1.put("quic_version", stringBuilder1.toString());
            }
            if(!quicOptions0.getConnectionOptions().isEmpty()) {
                StringBuilder stringBuilder2 = new StringBuilder();
                Iterator iterator2 = quicOptions0.getConnectionOptions().iterator();
                if(iterator2.hasNext()) {
                    while(true) {
                        Object object2 = iterator2.next();
                        stringBuilder2.append(((CharSequence)object2));
                        if(!iterator2.hasNext()) {
                            break;
                        }
                        stringBuilder2.append(",");
                    }
                }
                jSONObject1.put("connection_options", stringBuilder2.toString());
            }
            if(!quicOptions0.getClientConnectionOptions().isEmpty()) {
                StringBuilder stringBuilder3 = new StringBuilder();
                Iterator iterator3 = quicOptions0.getClientConnectionOptions().iterator();
                if(iterator3.hasNext()) {
                    while(true) {
                        Object object3 = iterator3.next();
                        stringBuilder3.append(((CharSequence)object3));
                        if(!iterator3.hasNext()) {
                            break;
                        }
                        stringBuilder3.append(",");
                    }
                }
                jSONObject1.put("client_connection_options", stringBuilder3.toString());
            }
            if(!quicOptions0.getExtraQuicheFlags().isEmpty()) {
                StringBuilder stringBuilder4 = new StringBuilder();
                Iterator iterator4 = quicOptions0.getExtraQuicheFlags().iterator();
                if(iterator4.hasNext()) {
                    while(true) {
                        Object object4 = iterator4.next();
                        stringBuilder4.append(((CharSequence)object4));
                        if(!iterator4.hasNext()) {
                            break;
                        }
                        stringBuilder4.append(",");
                    }
                }
                jSONObject1.put("set_quic_flags", stringBuilder4.toString());
            }
            if(quicOptions0.getInMemoryServerConfigsCacheSize() != null) {
                jSONObject1.put("max_server_configs_stored_in_properties", quicOptions0.getInMemoryServerConfigsCacheSize());
            }
            if(quicOptions0.getHandshakeUserAgent() != null) {
                jSONObject1.put("user_agent_id", quicOptions0.getHandshakeUserAgent());
            }
            if(quicOptions0.getRetryWithoutAltSvcOnQuicErrors() != null) {
                jSONObject1.put("retry_without_alt_svc_on_quic_errors", quicOptions0.getRetryWithoutAltSvcOnQuicErrors());
            }
            if(quicOptions0.getEnableTlsZeroRtt() != null) {
                jSONObject1.put("disable_tls_zero_rtt", !quicOptions0.getEnableTlsZeroRtt().booleanValue());
            }
            if(quicOptions0.getPreCryptoHandshakeIdleTimeoutSeconds() != null) {
                jSONObject1.put("max_idle_time_before_crypto_handshake_seconds", quicOptions0.getPreCryptoHandshakeIdleTimeoutSeconds());
            }
            if(quicOptions0.getCryptoHandshakeTimeoutSeconds() != null) {
                jSONObject1.put("max_time_before_crypto_handshake_seconds", quicOptions0.getCryptoHandshakeTimeoutSeconds());
            }
            if(quicOptions0.getIdleConnectionTimeoutSeconds() != null) {
                jSONObject1.put("idle_connection_timeout_seconds", quicOptions0.getIdleConnectionTimeoutSeconds());
            }
            if(quicOptions0.getRetransmittableOnWireTimeoutMillis() != null) {
                jSONObject1.put("retransmittable_on_wire_timeout_milliseconds", quicOptions0.getRetransmittableOnWireTimeoutMillis());
            }
            if(quicOptions0.getCloseSessionsOnIpChange() != null) {
                jSONObject1.put("close_sessions_on_ip_change", quicOptions0.getCloseSessionsOnIpChange());
            }
            if(quicOptions0.getGoawaySessionsOnIpChange() != null) {
                jSONObject1.put("goaway_sessions_on_ip_change", quicOptions0.getGoawaySessionsOnIpChange());
            }
            if(quicOptions0.getInitialBrokenServicePeriodSeconds() != null) {
                jSONObject1.put("initial_delay_for_broken_alternative_service_seconds", quicOptions0.getInitialBrokenServicePeriodSeconds());
            }
            if(quicOptions0.getIncreaseBrokenServicePeriodExponentially() != null) {
                jSONObject1.put("exponential_backoff_on_initial_delay", quicOptions0.getIncreaseBrokenServicePeriodExponentially());
            }
            if(quicOptions0.getDelayJobsWithAvailableSpdySession() != null) {
                jSONObject1.put("delay_main_job_with_available_spdy_session", quicOptions0.getDelayJobsWithAvailableSpdySession());
            }
        }

        private static JSONObject parseExperimentalOptions(String s) {
            try {
                return new JSONObject(s);
            }
            catch(JSONException jSONException0) {
                throw new IllegalArgumentException("Experimental options parsing failed", jSONException0);
            }
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        @Experimental
        public org.chromium.net.CronetEngine.Builder setConnectionMigrationOptions(ConnectionMigrationOptions connectionMigrationOptions0) {
            return this.setConnectionMigrationOptions(connectionMigrationOptions0);
        }

        @Experimental
        public Builder setConnectionMigrationOptions(ConnectionMigrationOptions connectionMigrationOptions0) {
            if(this.mBuilderDelegate.getSupportedConfigOptions().contains(1)) {
                return this;
            }
            a a0 = new a(connectionMigrationOptions0, 2);
            this.mExperimentalOptionsPatches.add(a0);
            return this;
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        @org.chromium.net.DnsOptions.Experimental
        public org.chromium.net.CronetEngine.Builder setDnsOptions(DnsOptions dnsOptions0) {
            return this.setDnsOptions(dnsOptions0);
        }

        @org.chromium.net.DnsOptions.Experimental
        public Builder setDnsOptions(DnsOptions dnsOptions0) {
            if(this.mBuilderDelegate.getSupportedConfigOptions().contains(2)) {
                return this;
            }
            a a0 = new a(dnsOptions0, 1);
            this.mExperimentalOptionsPatches.add(a0);
            return this;
        }

        public Builder setExperimentalOptions(String s) {
            if(s != null && !s.isEmpty()) {
                this.mParsedExperimentalOptions = Builder.parseExperimentalOptions(s);
                return this;
            }
            this.mParsedExperimentalOptions = null;
            return this;
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        public org.chromium.net.CronetEngine.Builder setLibraryLoader(LibraryLoader cronetEngine$Builder$LibraryLoader0) {
            return this.setLibraryLoader(cronetEngine$Builder$LibraryLoader0);
        }

        public Builder setLibraryLoader(LibraryLoader cronetEngine$Builder$LibraryLoader0) {
            super.setLibraryLoader(cronetEngine$Builder$LibraryLoader0);
            return this;
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        @org.chromium.net.QuicOptions.Experimental
        public org.chromium.net.CronetEngine.Builder setQuicOptions(QuicOptions quicOptions0) {
            return this.setQuicOptions(quicOptions0);
        }

        @org.chromium.net.QuicOptions.Experimental
        public Builder setQuicOptions(QuicOptions quicOptions0) {
            if(this.mBuilderDelegate.getSupportedConfigOptions().contains(3)) {
                return this;
            }
            a a0 = new a(quicOptions0, 0);
            this.mExperimentalOptionsPatches.add(a0);
            return this;
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        public org.chromium.net.CronetEngine.Builder setStoragePath(String s) {
            return this.setStoragePath(s);
        }

        public Builder setStoragePath(String s) {
            super.setStoragePath(s);
            return this;
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        public org.chromium.net.CronetEngine.Builder setThreadPriority(int v) {
            return this.setThreadPriority(v);
        }

        public Builder setThreadPriority(int v) {
            super.setThreadPriority(v);
            return this;
        }

        @Override  // org.chromium.net.CronetEngine$Builder
        public org.chromium.net.CronetEngine.Builder setUserAgent(String s) {
            return this.setUserAgent(s);
        }

        public Builder setUserAgent(String s) {
            super.setUserAgent(s);
            return this;
        }
    }

    public static final int CONNECTION_METRIC_UNKNOWN = -1;
    public static final int EFFECTIVE_CONNECTION_TYPE_2G = 3;
    public static final int EFFECTIVE_CONNECTION_TYPE_3G = 4;
    public static final int EFFECTIVE_CONNECTION_TYPE_4G = 5;
    public static final int EFFECTIVE_CONNECTION_TYPE_OFFLINE = 1;
    public static final int EFFECTIVE_CONNECTION_TYPE_SLOW_2G = 2;
    public static final int EFFECTIVE_CONNECTION_TYPE_UNKNOWN = 0;
    public static final long UNBIND_NETWORK_HANDLE = -1L;

    public void bindToNetwork(long v) {
    }

    public abstract org.chromium.net.ExperimentalBidirectionalStream.Builder newBidirectionalStreamBuilder(String arg1, Callback arg2, Executor arg3);

    public abstract org.chromium.net.ExperimentalUrlRequest.Builder newUrlRequestBuilder(String arg1, org.chromium.net.UrlRequest.Callback arg2, Executor arg3);

    @Override  // org.chromium.net.CronetEngine
    public org.chromium.net.UrlRequest.Builder newUrlRequestBuilder(String s, org.chromium.net.UrlRequest.Callback urlRequest$Callback0, Executor executor0) {
        return this.newUrlRequestBuilder(s, urlRequest$Callback0, executor0);
    }

    public URLConnection openConnection(URL uRL0, Proxy proxy0) {
        return uRL0.openConnection(proxy0);
    }
}

