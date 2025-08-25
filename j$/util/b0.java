package j$.util;

import java.util.function.LongConsumer;

public interface b0 extends e0 {
    void forEachRemaining(LongConsumer arg1);

    boolean tryAdvance(LongConsumer arg1);

    b0 trySplit();
}

