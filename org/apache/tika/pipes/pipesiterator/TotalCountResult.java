package org.apache.tika.pipes.pipesiterator;

public class TotalCountResult {
    public static enum STATUS {
        UNSUPPORTED,
        EXCEPTION,
        NOT_COMPLETED,
        COMPLETED;

    }

    public static TotalCountResult UNSUPPORTED;
    private STATUS status;
    private long totalCount;

    static {
        TotalCountResult.UNSUPPORTED = new TotalCountResult(-1L, STATUS.UNSUPPORTED);
    }

    public TotalCountResult() {
        this.totalCount = 0L;
        this.status = STATUS.NOT_COMPLETED;
    }

    public TotalCountResult(long v, STATUS totalCountResult$STATUS0) {
        this.totalCount = v;
        this.status = totalCountResult$STATUS0;
    }

    public STATUS getStatus() {
        return this.status;
    }

    public long getTotalCount() {
        return this.totalCount;
    }

    @Override
    public String toString() {
        return "TotalCountResult{totalCount=" + this.totalCount + ", status=" + this.status + "}";
    }
}

