package j$.io;

import j..util.stream.Stream;
import j..util.stream.x0;
import j..util.t0;
import java.io.BufferedReader;

public final class DesugarBufferedReader {
    public static Stream lines(BufferedReader bufferedReader0) {
        return x0.f0(t0.n(new a(bufferedReader0)), false);
    }
}

