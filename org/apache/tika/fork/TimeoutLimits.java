package org.apache.tika.fork;

class TimeoutLimits {
    private final long parseTimeoutMS;
    private final long pulseMS;
    private final long waitTimeoutMS;

    public TimeoutLimits(long v, long v1, long v2) {
        this.pulseMS = v;
        this.parseTimeoutMS = v1;
        this.waitTimeoutMS = v2;
    }

    public long getParseTimeoutMS() {
        return this.parseTimeoutMS;
    }

    public long getPulseMS() {
        return this.pulseMS;
    }

    public long getWaitTimeoutMS() {
        return this.waitTimeoutMS;
    }
}

