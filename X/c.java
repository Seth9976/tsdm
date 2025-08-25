package X;

import java.util.concurrent.Executor;

public final class c implements Executor {
    @Override
    public final void execute(Runnable runnable0) {
        runnable0.run();
    }
}

