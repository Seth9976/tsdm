package m3;

import org.apache.tika.parser.AbstractExternalProcessParser;
import org.apache.tika.utils.ProcessUtils;

public final class o implements Runnable {
    public final int i;

    public o(int v) {
        this.i = v;
        super();
    }

    @Override
    public final void run() {
        switch(this.i) {
            case 0: {
                p.a();
                return;
            }
            case 1: {
                AbstractExternalProcessParser.lambda$static$0();
                return;
            }
            default: {
                ProcessUtils.lambda$static$0();
            }
        }
    }
}

