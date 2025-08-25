package d3;

import Z2.e;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.util.UUID;

public abstract class d extends c {
    private final Serializable tag;

    public d(InputStream inputStream0) {
        super(inputStream0);
        this.tag = UUID.randomUUID();
    }

    @Override  // d3.c
    public void handleIOException(IOException iOException0) {
        throw new e(iOException0, this.tag);
    }

    // 去混淆评级： 低(20)
    public boolean isCauseOf(Throwable throwable0) {
        return this.tag != null && throwable0 instanceof e && this.tag.equals(((e)throwable0).i);
    }

    public void throwIfCauseOf(Throwable throwable0) {
        if(this.tag != null && throwable0 instanceof e && this.tag.equals(((e)throwable0).i)) {
            throw ((e)throwable0).a();
        }
    }
}

