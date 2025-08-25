package org.chromium.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.http.X509TrustManagerExtensions;
import android.os.Build.VERSION;
import android.util.Log;
import android.util.Pair;
import d2.b;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;
import m3.g;
import s3.h;

public class X509Util {
    interface Natives {
        void notifyKeyChainChanged();
    }

    static final class TrustStorageListener extends BroadcastReceiver {
        private TrustStorageListener() {
        }

        public TrustStorageListener(int v) {
        }

        @Override  // android.content.BroadcastReceiver
        public void onReceive(Context context0, Intent intent0) {
            boolean z = true;
            if(Build.VERSION.SDK_INT < 26) {
                z = "android.security.STORAGE_CHANGED".equals(intent0.getAction());
            }
            else if(!"android.security.action.KEYCHAIN_CHANGED".equals(intent0.getAction()) && !"android.security.action.TRUST_STORE_CHANGED".equals(intent0.getAction()) && (!"android.security.action.KEY_ACCESS_CHANGED".equals(intent0.getAction()) || intent0.getBooleanExtra("android.security.extra.KEY_ACCESSIBLE", false))) {
                z = false;
            }
            if(z) {
                try {
                    X509Util.reloadDefaultTrustManager();
                }
                catch(CertificateException certificateException0) {
                    Log.e("cr_X509Util", "Unable to reload the default TrustManager", certificateException0);
                }
                catch(KeyStoreException keyStoreException0) {
                    Log.e("cr_X509Util", "Unable to reload the default TrustManager", keyStoreException0);
                }
                catch(NoSuchAlgorithmException noSuchAlgorithmException0) {
                    Log.e("cr_X509Util", "Unable to reload the default TrustManager", noSuchAlgorithmException0);
                }
            }
        }
    }

    static final boolean $assertionsDisabled = false;
    private static final char[] HEX_DIGITS = null;
    private static final String OID_ANY_EKU = "2.5.29.37.0";
    private static final String OID_SERVER_GATED_MICROSOFT = "1.3.6.1.4.1.311.10.3.3";
    private static final String OID_SERVER_GATED_NETSCAPE = "2.16.840.1.113730.4.1";
    private static final String OID_TLS_SERVER_AUTH = "1.3.6.1.5.5.7.3.1";
    private static final String TAG = "X509Util";
    private static CertificateFactory sCertificateFactory;
    private static X509TrustManagerExtensions sDefaultTrustManager;
    private static boolean sLoadedSystemKeyStore;
    private static final Object sLock;
    private static File sSystemCertificateDirectory;
    private static KeyStore sSystemKeyStore;
    private static Set sSystemTrustAnchorCache;
    private static KeyStore sTestKeyStore;
    private static X509TrustManagerExtensions sTestTrustManager;
    private static TrustStorageListener sTrustStorageListener;

    static {
        X509Util.sLock = new Object();
        X509Util.HEX_DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    }

    public static void addTestRootCertificate(byte[] arr_b) {
        X509Certificate x509Certificate0 = X509Util.createCertificateFromBytes(arr_b);
        synchronized(X509Util.sLock) {
            X509Util.ensureTestInitializedLocked();
            X509Util.sTestKeyStore.setCertificateEntry("root_cert_" + Integer.toString(X509Util.sTestKeyStore.size()), x509Certificate0);
            X509Util.reloadTestTrustManager();
        }
    }

    private static List checkServerTrustedIgnoringRuntimeException(X509TrustManagerExtensions x509TrustManagerExtensions0, X509Certificate[] arr_x509Certificate, String s, String s1) {
        try {
            return x509TrustManagerExtensions0.checkServerTrusted(arr_x509Certificate, s, s1);
        }
        catch(RuntimeException runtimeException0) {
            Log.e("cr_X509Util", "checkServerTrusted() unexpectedly threw: %s", runtimeException0);
            throw new CertificateException(runtimeException0);
        }
    }

    public static void clearTestRootCertificates() {
        synchronized(X509Util.sLock) {
            X509Util.ensureTestInitializedLocked();
            try {
                X509Util.sTestKeyStore.load(null);
                X509Util.reloadTestTrustManager();
            }
            catch(IOException unused_ex) {
            }
        }
    }

    public static X509Certificate createCertificateFromBytes(byte[] arr_b) {
        X509Util.ensureInitialized();
        return (X509Certificate)X509Util.sCertificateFactory.generateCertificate(new ByteArrayInputStream(arr_b));
    }

    private static X509TrustManagerExtensions createTrustManager(KeyStore keyStore0) {
        TrustManager[] arr_trustManager;
        TrustManagerFactory trustManagerFactory0 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory0.init(keyStore0);
        try {
            arr_trustManager = trustManagerFactory0.getTrustManagers();
        }
        catch(RuntimeException runtimeException0) {
            Log.e("cr_X509Util", "TrustManagerFactory.getTrustManagers() unexpectedly threw: %s", runtimeException0);
            throw new KeyStoreException(runtimeException0);
        }
        for(int v = 0; v < arr_trustManager.length; ++v) {
            TrustManager trustManager0 = arr_trustManager[v];
            if(trustManager0 instanceof X509TrustManager) {
                try {
                    return new X509TrustManagerExtensions(((X509TrustManager)trustManager0));
                }
                catch(IllegalArgumentException illegalArgumentException0) {
                    Log.e("cr_X509Util", "Error creating trust manager (" + trustManager0.getClass().getName() + "): " + illegalArgumentException0);
                }
            }
        }
        Log.e("cr_X509Util", "Could not find suitable trust manager");
        return null;
    }

    private static void ensureInitialized() {
        synchronized(X509Util.sLock) {
            X509Util.ensureInitializedLocked();
        }
    }

    private static void ensureInitializedLocked() {
        if(X509Util.sCertificateFactory == null) {
            X509Util.sCertificateFactory = CertificateFactory.getInstance("X.509");
        }
        if(X509Util.sDefaultTrustManager == null) {
            X509Util.sDefaultTrustManager = X509Util.createTrustManager(null);
        }
        if(!X509Util.sLoadedSystemKeyStore) {
            try {
                KeyStore keyStore0 = KeyStore.getInstance("AndroidCAStore");
                X509Util.sSystemKeyStore = keyStore0;
                try {
                    keyStore0.load(null);
                }
                catch(IOException unused_ex) {
                }
                X509Util.sSystemCertificateDirectory = new File(System.getenv("ANDROID_ROOT") + "/etc/security/cacerts");
            }
            catch(KeyStoreException unused_ex) {
            }
            X509Util.sLoadedSystemKeyStore = true;
        }
        if(X509Util.sSystemTrustAnchorCache == null) {
            X509Util.sSystemTrustAnchorCache = new HashSet();
        }
        if(X509Util.sTrustStorageListener == null) {
            X509Util.sTrustStorageListener = new TrustStorageListener(0);
            IntentFilter intentFilter0 = new IntentFilter();
            if(Build.VERSION.SDK_INT >= 26) {
                intentFilter0.addAction("android.security.action.KEYCHAIN_CHANGED");
                intentFilter0.addAction("android.security.action.KEY_ACCESS_CHANGED");
                intentFilter0.addAction("android.security.action.TRUST_STORE_CHANGED");
            }
            else {
                intentFilter0.addAction("android.security.STORAGE_CHANGED");
            }
            h.C(h.g, X509Util.sTrustStorageListener, intentFilter0);
        }
    }

    private static void ensureTestInitializedLocked() {
        if(X509Util.sTestKeyStore == null) {
            KeyStore keyStore0 = KeyStore.getInstance("pkcs12");
            X509Util.sTestKeyStore = keyStore0;
            try {
                keyStore0.load(null);
            }
            catch(IOException unused_ex) {
            }
        }
        if(X509Util.sTestTrustManager == null) {
            X509Util.sTestTrustManager = X509Util.createTrustManager(X509Util.sTestKeyStore);
        }
    }

    public static byte[][] getUserAddedRoots() {
        String s;
        KeyStore keyStore0;
        ArrayList arrayList0 = new ArrayList();
        synchronized(X509Util.sLock) {
            try {
                X509Util.ensureInitialized();
                keyStore0 = X509Util.sSystemKeyStore;
            }
            catch(NoSuchAlgorithmException | KeyStoreException | CertificateException unused_ex) {
                return new byte[0][];
            }
        }
        if(keyStore0 == null) {
            return new byte[0][];
        }
        try {
            Enumeration enumeration0 = keyStore0.aliases();
            while(true) {
            label_15:
                if(!enumeration0.hasMoreElements()) {
                    return (byte[][])arrayList0.toArray(new byte[0][]);
                }
                s = (String)enumeration0.nextElement();
                if(s.startsWith("user:")) {
                    break;
                }
            }
        }
        catch(KeyStoreException keyStoreException0) {
            Log.e("cr_X509Util", "Error reading cert aliases: %s", keyStoreException0);
            return new byte[0][];
        }
        try {
            Certificate certificate0 = X509Util.sSystemKeyStore.getCertificate(s);
            if(!(certificate0 instanceof X509Certificate)) {
                Log.w("cr_X509Util", "alias: " + s + " is not a X509 Cert, skipping");
                goto label_15;
            }
            arrayList0.add(((X509Certificate)certificate0).getEncoded());
            goto label_15;
        }
        catch(KeyStoreException keyStoreException1) {
        }
        catch(CertificateEncodingException certificateEncodingException0) {
            goto label_29;
        }
        try {
            g.b("X509Util", "Error reading cert with alias %s, error: %s", s, keyStoreException1);
            goto label_15;
        label_29:
            g.b("X509Util", "Error encoding cert with alias %s, error: %s", s, certificateEncodingException0);
            goto label_15;
        }
        catch(KeyStoreException keyStoreException0) {
        }
        Log.e("cr_X509Util", "Error reading cert aliases: %s", keyStoreException0);
        return new byte[0][];
    }

    private static String hashPrincipal(X500Principal x500Principal0) {
        byte[] arr_b = MessageDigest.getInstance("MD5").digest(x500Principal0.getEncoded());
        char[] arr_c = new char[8];
        for(int v = 0; v < 4; ++v) {
            int v1 = arr_b[3 - v];
            arr_c[v * 2] = X509Util.HEX_DIGITS[v1 >> 4 & 15];
            arr_c[v * 2 + 1] = X509Util.HEX_DIGITS[v1 & 15];
        }
        return new String(arr_c);
    }

    private static boolean isKnownRoot(X509Certificate x509Certificate0) {
        if(X509Util.sSystemKeyStore == null) {
            return false;
        }
        Pair pair0 = new Pair(x509Certificate0.getSubjectX500Principal(), x509Certificate0.getPublicKey());
        if(X509Util.sSystemTrustAnchorCache.contains(pair0)) {
            return true;
        }
        String s = X509Util.hashPrincipal(x509Certificate0.getSubjectX500Principal());
        for(int v = 0; true; ++v) {
            String s1 = s + "." + v;
            if(!new File(X509Util.sSystemCertificateDirectory, s1).exists()) {
                return false;
            }
            Certificate certificate0 = X509Util.sSystemKeyStore.getCertificate("system:" + s1);
            if(certificate0 != null) {
                if(!(certificate0 instanceof X509Certificate)) {
                    Log.e("cr_X509Util", "Anchor " + s1 + " not an X509Certificate: " + certificate0.getClass().getName());
                }
                else if(x509Certificate0.getSubjectX500Principal().equals(((X509Certificate)certificate0).getSubjectX500Principal()) && x509Certificate0.getPublicKey().equals(((X509Certificate)certificate0).getPublicKey())) {
                    X509Util.sSystemTrustAnchorCache.add(pair0);
                    return true;
                }
            }
        }
    }

    private static void reloadDefaultTrustManager() {
        synchronized(X509Util.sLock) {
            X509Util.sDefaultTrustManager = null;
            X509Util.sSystemTrustAnchorCache = null;
            X509Util.ensureInitializedLocked();
        }
        X509UtilJni.get().notifyKeyChainChanged();
    }

    private static void reloadTestTrustManager() {
        X509Util.ensureTestInitializedLocked();
        X509Util.sTestTrustManager = X509Util.createTrustManager(X509Util.sTestKeyStore);
    }

    public static boolean verifyKeyUsage(X509Certificate x509Certificate0) {
        try {
            List list0 = x509Certificate0.getExtendedKeyUsage();
            if(list0 == null) {
                return true;
            }
        }
        catch(NullPointerException unused_ex) {
            return false;
        }
        for(Object object0: list0) {
            if(((String)object0).equals("1.3.6.1.5.5.7.3.1") || ((String)object0).equals("2.5.29.37.0") || ((String)object0).equals("2.16.840.1.113730.4.1") || ((String)object0).equals("1.3.6.1.4.1.311.10.3.3")) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public static AndroidCertVerifyResult verifyServerCertificates(byte[][] arr2_b, String s, String s1) {
        boolean z;
        List list0;
        if(arr2_b == null || arr2_b.length == 0 || arr2_b[0] == null) {
            throw new IllegalArgumentException(b.j("Expected non-null and non-empty certificate chain passed as |certChain|. |certChain|=", Arrays.deepToString(arr2_b)));
        }
        try {
            X509Util.ensureInitialized();
        }
        catch(CertificateException unused_ex) {
            return new AndroidCertVerifyResult(-1);
        }
        ArrayList arrayList0 = new ArrayList();
        try {
            arrayList0.add(X509Util.createCertificateFromBytes(arr2_b[0]));
        }
        catch(CertificateException unused_ex) {
            return new AndroidCertVerifyResult(-5);
        }
        for(int v = 1; v < arr2_b.length; ++v) {
            try {
                arrayList0.add(X509Util.createCertificateFromBytes(arr2_b[v]));
            }
            catch(CertificateException unused_ex) {
                Log.w("cr_X509Util", "intermediate " + v + " failed parsing");
            }
        }
        X509Certificate[] arr_x509Certificate = (X509Certificate[])arrayList0.toArray(new X509Certificate[arrayList0.size()]);
        try {
            arr_x509Certificate[0].checkValidity();
            if(!X509Util.verifyKeyUsage(arr_x509Certificate[0])) {
                return new AndroidCertVerifyResult(-6);
            }
        }
        catch(CertificateExpiredException unused_ex) {
            return new AndroidCertVerifyResult(-3);
        }
        catch(CertificateNotYetValidException unused_ex) {
            return new AndroidCertVerifyResult(-4);
        }
        catch(CertificateException unused_ex) {
            return new AndroidCertVerifyResult(-1);
        }
        synchronized(X509Util.sLock) {
            X509TrustManagerExtensions x509TrustManagerExtensions0 = X509Util.sDefaultTrustManager;
            if(x509TrustManagerExtensions0 == null) {
                return new AndroidCertVerifyResult(-1);
            }
            try {
                list0 = X509Util.checkServerTrustedIgnoringRuntimeException(x509TrustManagerExtensions0, arr_x509Certificate, s, s1);
            }
            catch(CertificateException certificateException0) {
                list0 = null;
                X509TrustManagerExtensions x509TrustManagerExtensions1 = X509Util.sTestTrustManager;
                if(x509TrustManagerExtensions1 != null) {
                    try {
                        list0 = X509Util.checkServerTrustedIgnoringRuntimeException(x509TrustManagerExtensions1, arr_x509Certificate, s, s1);
                    }
                    catch(CertificateException unused_ex) {
                    }
                }
                if(list0 == null) {
                    Log.i("cr_X509Util", "Failed to validate the certificate chain, error: " + certificateException0.getMessage());
                    return new AndroidCertVerifyResult(-2);
                }
            }
            z = list0.size() <= 0 ? false : X509Util.isKnownRoot(((X509Certificate)list0.get(list0.size() - 1)));
        }
        return new AndroidCertVerifyResult(0, z, list0);
    }
}

