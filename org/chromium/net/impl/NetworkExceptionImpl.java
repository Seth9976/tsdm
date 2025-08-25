package org.chromium.net.impl;

import org.chromium.net.NetworkException;

public class NetworkExceptionImpl extends NetworkException {
    static final boolean $assertionsDisabled;
    protected final int mCronetInternalErrorCode;
    protected final int mErrorCode;

    public NetworkExceptionImpl(String s, int v, int v1) {
        super(s, null);
        this.mErrorCode = v;
        this.mCronetInternalErrorCode = v1;
    }

    @Override  // org.chromium.net.NetworkException
    public int getCronetInternalErrorCode() {
        return this.mCronetInternalErrorCode;
    }

    @Override  // org.chromium.net.NetworkException
    public int getErrorCode() {
        return this.mErrorCode;
    }

    @Override
    public String getMessage() {
        StringBuilder stringBuilder0 = new StringBuilder(super.getMessage());
        stringBuilder0.append(", ErrorCode=");
        stringBuilder0.append(this.mErrorCode);
        if(this.mCronetInternalErrorCode != 0) {
            stringBuilder0.append(", InternalErrorCode=");
            stringBuilder0.append(this.mCronetInternalErrorCode);
        }
        stringBuilder0.append(", Retryable=");
        stringBuilder0.append(this.immediatelyRetryable());
        return stringBuilder0.toString();
    }

    @Override  // org.chromium.net.NetworkException
    public boolean immediatelyRetryable() {
        return this.mErrorCode == 3 || this.mErrorCode == 4 || this.mErrorCode == 5 || this.mErrorCode == 6 || this.mErrorCode == 8;
    }
}

