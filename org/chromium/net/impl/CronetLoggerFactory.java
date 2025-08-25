package org.chromium.net.impl;

import android.content.Context;
import android.os.Build.VERSION;
import android.util.Log;

public final class CronetLoggerFactory {
    public static class SwapLoggerForTesting implements AutoCloseable {
        public SwapLoggerForTesting(CronetLogger cronetLogger0) {
            CronetLoggerFactory.setLoggerForTesting(cronetLogger0);
        }

        @Override
        public void close() {
            CronetLoggerFactory.setLoggerForTesting(null);
        }
    }

    private static final String CRONET_LOGGER_IMPL_CLASS = "com.google.net.cronet.telemetry.CronetLoggerImpl";
    private static final int SAMPLE_RATE_PER_SECOND = 1;
    private static final String TAG = "CronetLoggerFactory";
    private static final CronetLogger sDefaultLogger;
    private static CronetLogger sTestingLogger;

    static {
        CronetLoggerFactory.sDefaultLogger = new NoOpLogger();
    }

    public static CronetLogger createLogger(Context context0, CronetSource cronetLogger$CronetSource0) {
        CronetLogger cronetLogger0 = CronetLoggerFactory.sTestingLogger;
        if(cronetLogger0 != null) {
            return cronetLogger0;
        }
        if(CronetManifest.isAppOptedInForTelemetry(context0, cronetLogger$CronetSource0) && Build.VERSION.SDK_INT >= 30) {
            Class class0 = CronetLoggerFactory.fetchLoggerImplClass();
            if(class0 == null) {
                return CronetLoggerFactory.sDefaultLogger;
            }
            try {
                return (CronetLogger)class0.getConstructor(Integer.TYPE).newInstance(1);
            }
            catch(Exception exception0) {
                Log.e("CronetLoggerFactory", "Exception creating an instance of CronetLoggerImpl", exception0);
                return CronetLoggerFactory.sDefaultLogger;
            }
        }
        return CronetLoggerFactory.sDefaultLogger;
    }

    public static CronetLogger createNoOpLogger() {
        return CronetLoggerFactory.sDefaultLogger;
    }

    private static Class fetchLoggerImplClass() {
        try {
            return CronetLoggerFactory.class.getClassLoader().loadClass("com.google.net.cronet.telemetry.CronetLoggerImpl").asSubclass(CronetLogger.class);
        }
        catch(Exception exception0) {
            Log.e("CronetLoggerFactory", "Exception fetching LoggerImpl class", exception0);
            return null;
        }
    }

    private static void setLoggerForTesting(CronetLogger cronetLogger0) {
        CronetLoggerFactory.sTestingLogger = cronetLogger0;
    }
}

