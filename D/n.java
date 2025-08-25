package D;

import android.os.Process;

public final class n extends Thread {
    public final int i;

    public n(Runnable runnable0) {
        super(runnable0, "fonts-androidx");
        this.i = 10;
    }

    @Override
    public final void run() {
        Process.setThreadPriority(this.i);
        super.run();
    }
}

