package org.chromium.net;

import java.util.concurrent.Executor;

@Deprecated
public abstract class ExperimentalUrlRequest extends UrlRequest {
    @Deprecated
    public static abstract class Builder extends org.chromium.net.UrlRequest.Builder {
        public static final int DEFAULT_IDEMPOTENCY = 0;
        public static final int IDEMPOTENT = 1;
        public static final int NOT_IDEMPOTENT = 2;

        public abstract Builder addHeader(String arg1, String arg2);

        @Override  // org.chromium.net.UrlRequest$Builder
        public org.chromium.net.UrlRequest.Builder addHeader(String s, String s1) {
            return this.addHeader(s, s1);
        }

        public Builder addRequestAnnotation(Object object0) {
            return this;
        }

        @Override  // org.chromium.net.UrlRequest$Builder
        public org.chromium.net.UrlRequest.Builder addRequestAnnotation(Object object0) {
            return this.addRequestAnnotation(object0);
        }

        public abstract Builder allowDirectExecutor();

        @Override  // org.chromium.net.UrlRequest$Builder
        public org.chromium.net.UrlRequest.Builder allowDirectExecutor() {
            return this.allowDirectExecutor();
        }

        public Builder bindToNetwork(long v) {
            return this;
        }

        public abstract ExperimentalUrlRequest build();

        @Override  // org.chromium.net.UrlRequest$Builder
        public UrlRequest build() {
            return this.build();
        }

        public abstract Builder disableCache();

        @Override  // org.chromium.net.UrlRequest$Builder
        public org.chromium.net.UrlRequest.Builder disableCache() {
            return this.disableCache();
        }

        public Builder disableConnectionMigration() {
            return this;
        }

        public abstract Builder setHttpMethod(String arg1);

        @Override  // org.chromium.net.UrlRequest$Builder
        public org.chromium.net.UrlRequest.Builder setHttpMethod(String s) {
            return this.setHttpMethod(s);
        }

        public Builder setIdempotency(int v) {
            return this;
        }

        public abstract Builder setPriority(int arg1);

        @Override  // org.chromium.net.UrlRequest$Builder
        public org.chromium.net.UrlRequest.Builder setPriority(int v) {
            return this.setPriority(v);
        }

        public Builder setRequestFinishedListener(Listener requestFinishedInfo$Listener0) {
            return this;
        }

        @Override  // org.chromium.net.UrlRequest$Builder
        public org.chromium.net.UrlRequest.Builder setRequestFinishedListener(Listener requestFinishedInfo$Listener0) {
            return this.setRequestFinishedListener(requestFinishedInfo$Listener0);
        }

        public Builder setTrafficStatsTag(int v) {
            return this;
        }

        @Override  // org.chromium.net.UrlRequest$Builder
        public org.chromium.net.UrlRequest.Builder setTrafficStatsTag(int v) {
            return this.setTrafficStatsTag(v);
        }

        public Builder setTrafficStatsUid(int v) {
            return this;
        }

        @Override  // org.chromium.net.UrlRequest$Builder
        public org.chromium.net.UrlRequest.Builder setTrafficStatsUid(int v) {
            return this.setTrafficStatsUid(v);
        }

        public abstract Builder setUploadDataProvider(UploadDataProvider arg1, Executor arg2);

        @Override  // org.chromium.net.UrlRequest$Builder
        public org.chromium.net.UrlRequest.Builder setUploadDataProvider(UploadDataProvider uploadDataProvider0, Executor executor0) {
            return this.setUploadDataProvider(uploadDataProvider0, executor0);
        }
    }

}

