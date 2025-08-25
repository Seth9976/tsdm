package d3;

import java.io.InputStream;

public final class b extends InputStream {
    public static final b i;

    static {
        b.i = new b();  // 初始化器: Ljava/io/InputStream;-><init>()V
    }

    @Override
    public final int read() {
        return -1;
    }

    @Override
    public final int read(byte[] arr_b, int v, int v1) {
        return -1;
    }
}

