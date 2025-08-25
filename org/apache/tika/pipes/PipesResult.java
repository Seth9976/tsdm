package org.apache.tika.pipes;

import org.apache.tika.pipes.emitter.EmitData;

public class PipesResult {
    public static enum STATUS {
        CLIENT_UNAVAILABLE_WITHIN_MS,
        FETCHER_INITIALIZATION_EXCEPTION,
        FETCH_EXCEPTION,
        EMPTY_OUTPUT,
        PARSE_EXCEPTION_NO_EMIT,
        PARSE_EXCEPTION_EMIT,
        PARSE_SUCCESS,
        PARSE_SUCCESS_WITH_EXCEPTION,
        OOM,
        TIMEOUT,
        UNSPECIFIED_CRASH,
        NO_EMITTER_FOUND,
        EMIT_SUCCESS,
        EMIT_SUCCESS_PARSE_EXCEPTION,
        EMIT_EXCEPTION,
        INTERRUPTED_EXCEPTION,
        NO_FETCHER_FOUND,
        INTERMEDIATE_RESULT;

    }

    public static final PipesResult CLIENT_UNAVAILABLE_WITHIN_MS;
    public static final PipesResult EMIT_SUCCESS;
    public static final PipesResult EMPTY_OUTPUT;
    public static final PipesResult INTERRUPTED_EXCEPTION;
    public static final PipesResult OOM;
    public static final PipesResult TIMEOUT;
    public static final PipesResult UNSPECIFIED_CRASH;
    private final EmitData emitData;
    private boolean intermediate;
    private final String message;
    private final STATUS status;

    static {
        PipesResult.CLIENT_UNAVAILABLE_WITHIN_MS = new PipesResult(STATUS.CLIENT_UNAVAILABLE_WITHIN_MS);
        PipesResult.TIMEOUT = new PipesResult(STATUS.TIMEOUT);
        PipesResult.OOM = new PipesResult(STATUS.OOM);
        PipesResult.UNSPECIFIED_CRASH = new PipesResult(STATUS.UNSPECIFIED_CRASH);
        PipesResult.EMIT_SUCCESS = new PipesResult(STATUS.EMIT_SUCCESS);
        PipesResult.INTERRUPTED_EXCEPTION = new PipesResult(STATUS.INTERRUPTED_EXCEPTION);
        PipesResult.EMPTY_OUTPUT = new PipesResult(STATUS.EMPTY_OUTPUT);
    }

    public PipesResult(STATUS pipesResult$STATUS0) {
        this(pipesResult$STATUS0, null, null, false);
    }

    public PipesResult(STATUS pipesResult$STATUS0, String s) {
        this(pipesResult$STATUS0, null, s, false);
    }

    private PipesResult(STATUS pipesResult$STATUS0, EmitData emitData0, String s, boolean z) {
        this.status = pipesResult$STATUS0;
        this.emitData = emitData0;
        this.message = s;
        this.intermediate = z;
    }

    public PipesResult(STATUS pipesResult$STATUS0, EmitData emitData0, boolean z) {
        this(pipesResult$STATUS0, emitData0, null, z);
    }

    public PipesResult(EmitData emitData0) {
        this(STATUS.PARSE_SUCCESS, emitData0, null, false);
    }

    public PipesResult(EmitData emitData0, String s) {
        this(STATUS.PARSE_SUCCESS_WITH_EXCEPTION, emitData0, s, false);
    }

    public EmitData getEmitData() {
        return this.emitData;
    }

    public String getMessage() {
        return this.message;
    }

    public STATUS getStatus() {
        return this.status;
    }

    public boolean isIntermediate() {
        return this.intermediate;
    }

    @Override
    public String toString() {
        return "PipesResult{intermediate=" + this.intermediate + ", status=" + this.status + ", emitData=" + this.emitData + ", message=\'" + this.message + "\'}";
    }
}

