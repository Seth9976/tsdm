package org.chromium.net.impl;

public class BidirectionalStreamNetworkException extends NetworkExceptionImpl {
    static final boolean $assertionsDisabled;

    public BidirectionalStreamNetworkException(String s, int v, int v1) {
        super(s, v, v1);
    }

    @Override  // org.chromium.net.impl.NetworkExceptionImpl
    public boolean immediatelyRetryable() {
        return this.mCronetInternalErrorCode == -358 || this.mCronetInternalErrorCode == 0xFFFFFEA0 ? true : super.immediatelyRetryable();
    }
}

