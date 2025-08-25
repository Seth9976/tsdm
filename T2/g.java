package T2;

import q1.i;

public final class g extends RuntimeException {
    public final transient i i;

    public g(i i0) {
        this.i = i0;
    }

    @Override
    public final Throwable fillInStackTrace() {
        this.setStackTrace(new StackTraceElement[0]);
        return this;
    }

    @Override
    public final String getLocalizedMessage() {
        return this.i.toString();
    }
}

