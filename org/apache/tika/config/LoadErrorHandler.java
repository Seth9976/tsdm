package org.apache.tika.config;

import q3.d;

public interface LoadErrorHandler {
    public static final LoadErrorHandler IGNORE;
    public static final LoadErrorHandler THROW;
    public static final LoadErrorHandler WARN;

    static {
        LoadErrorHandler.IGNORE = new LoadErrorHandler() {
            @Override  // org.apache.tika.config.LoadErrorHandler
            public void handleLoadError(String s, Throwable throwable0) {
            }

            @Override
            public String toString() {
                return "IGNORE";
            }
        };
        LoadErrorHandler.WARN = new LoadErrorHandler() {
            @Override  // org.apache.tika.config.LoadErrorHandler
            public void handleLoadError(String s, Throwable throwable0) {
                d.c(s).z(s, throwable0, "Unable to load {}");
            }

            @Override
            public String toString() {
                return "WARN";
            }
        };
        LoadErrorHandler.THROW = new LoadErrorHandler() {
            @Override  // org.apache.tika.config.LoadErrorHandler
            public void handleLoadError(String s, Throwable throwable0) {
                throw new RuntimeException("Unable to load " + s, throwable0);
            }

            @Override
            public String toString() {
                return "THROW";
            }
        };
    }

    void handleLoadError(String arg1, Throwable arg2);
}

