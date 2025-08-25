package org.apache.tika.pipes.async;

import j..time.Instant;
import java.util.HashMap;
import java.util.Map;
import org.apache.tika.pipes.pipesiterator.TotalCountResult.STATUS;
import org.apache.tika.pipes.pipesiterator.TotalCountResult;

public class AsyncStatus {
    public static enum ASYNC_STATUS {
        STARTED,
        COMPLETED,
        CRASHED;

    }

    private ASYNC_STATUS asyncStatus;
    private String crashMessage;
    private Instant lastUpdate;
    private final Instant started;
    private Map statusCounts;
    private TotalCountResult totalCountResult;

    public AsyncStatus() {
        this.totalCountResult = new TotalCountResult(0L, STATUS.NOT_COMPLETED);
        this.statusCounts = new HashMap();
        this.asyncStatus = ASYNC_STATUS.STARTED;
        this.crashMessage = "";
        Instant instant0 = Instant.now();
        this.started = instant0;
        this.lastUpdate = instant0;
    }

    public ASYNC_STATUS getAsyncStatus() {
        return this.asyncStatus;
    }

    public String getCrashMessage() {
        return this.crashMessage;
    }

    public Instant getLastUpdate() {
        return this.lastUpdate;
    }

    public Instant getStarted() {
        return this.started;
    }

    public Map getStatusCounts() {
        return this.statusCounts;
    }

    public TotalCountResult getTotalCountResult() {
        return this.totalCountResult;
    }

    @Override
    public String toString() {
        return "AsyncStatus{started=" + this.started + ", lastUpdate=" + this.lastUpdate + ", totalCountResult=" + this.totalCountResult + ", statusCounts=" + this.statusCounts + ", asyncStatus=" + this.asyncStatus + ", crashMessage=\'" + this.crashMessage + "\'}";
    }

    public void update(Map map0, TotalCountResult totalCountResult0, ASYNC_STATUS asyncStatus$ASYNC_STATUS0) {
        synchronized(this) {
            this.lastUpdate = Instant.now();
            this.statusCounts = map0;
            this.totalCountResult = totalCountResult0;
            this.asyncStatus = asyncStatus$ASYNC_STATUS0;
        }
    }

    public void updateCrash(String s) {
        this.crashMessage = s;
    }
}

