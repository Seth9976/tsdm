package org.chromium.net;

import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.chromium.base.annotations.CalledByNative;

public class AndroidCertVerifyResult {
    private final List mCertificateChain;
    private final boolean mIsIssuedByKnownRoot;
    private final int mStatus;

    public AndroidCertVerifyResult(int v) {
        this.mStatus = v;
        this.mIsIssuedByKnownRoot = false;
        this.mCertificateChain = Collections.EMPTY_LIST;
    }

    public AndroidCertVerifyResult(int v, boolean z, List list0) {
        this.mStatus = v;
        this.mIsIssuedByKnownRoot = z;
        this.mCertificateChain = new ArrayList(list0);
    }

    @CalledByNative
    public byte[][] getCertificateChainEncoded() {
        byte[][] arr2_b = new byte[this.mCertificateChain.size()][];
        try {
            for(int v = 0; v < this.mCertificateChain.size(); ++v) {
                arr2_b[v] = ((X509Certificate)this.mCertificateChain.get(v)).getEncoded();
            }
            return arr2_b;
        }
        catch(CertificateEncodingException unused_ex) {
            return new byte[0][];
        }
    }

    @CalledByNative
    public int getStatus() {
        return this.mStatus;
    }

    @CalledByNative
    public boolean isIssuedByKnownRoot() {
        return this.mIsIssuedByKnownRoot;
    }
}

