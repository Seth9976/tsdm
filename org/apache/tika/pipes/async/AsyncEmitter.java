package org.apache.tika.pipes.async;

import j..time.Instant;
import j..time.temporal.ChronoUnit;
import j..util.Map.-EL;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.apache.tika.pipes.emitter.EmitData;
import org.apache.tika.pipes.emitter.Emitter;
import org.apache.tika.pipes.emitter.EmitterManager;
import org.apache.tika.pipes.emitter.TikaEmitterException;
import org.apache.tika.utils.ExceptionUtils;
import q3.b;
import q3.d;

public class AsyncEmitter implements Callable {
    class EmitDataCache {
        long estimatedSize;
        Map map;
        private final long maxBytes;
        int size;

        public EmitDataCache(long v) {
            this.estimatedSize = 0L;
            this.size = 0;
            this.map = new HashMap();
            this.maxBytes = v;
        }

        public void add(EmitData emitData0) {
            ++this.size;
            long v = emitData0.getEstimatedSizeBytes();
            if(this.estimatedSize + v > this.maxBytes) {
                AsyncEmitter.LOG.m("estimated size ({}) > maxBytes({}), going to emitAll", ((long)(this.estimatedSize + v)), this.maxBytes);
                this.emitAll();
            }
            List list0 = (List)Map.-EL.computeIfAbsent(this.map, emitData0.getEmitKey().getEmitterName(), (String s) -> new ArrayList());
            this.updateEstimatedSize(v);
            list0.add(emitData0);
        }

        private void emitAll() {
            AsyncEmitter.LOG.m("about to emit {} files, {} estimated bytes", this.size, this.estimatedSize);
            int v = 0;
            for(Object object0: this.map.entrySet()) {
                this.tryToEmit(AsyncEmitter.this.emitterManager.getEmitter(((String)((Map.Entry)object0).getKey())), ((List)((Map.Entry)object0).getValue()));
                v += ((List)((Map.Entry)object0).getValue()).size();
            }
            AsyncEmitter.LOG.a(v, "emitted: {} files");
            this.estimatedSize = 0L;
            this.size = 0;
            this.map.clear();
            AsyncEmitter.this.lastEmitted = Instant.now();
        }

        // 检测为 Lambda 实现
        private static List lambda$add$0(String s) [...]

        private void tryToEmit(Emitter emitter0, List list0) {
            try {
                emitter0.emit(list0);
            }
            catch(IOException | TikaEmitterException iOException0) {
                AsyncEmitter.LOG.z(emitter0.getClass(), ExceptionUtils.getStackTrace(iOException0), "emitter class ({}): {}");
            }
        }

        public void updateEstimatedSize(long v) {
            this.estimatedSize += v;
        }
    }

    static final int EMITTER_FUTURE_CODE = 2;
    static final EmitData EMIT_DATA_STOP_SEMAPHORE;
    private static final b LOG;
    private final AsyncConfig asyncConfig;
    private final ArrayBlockingQueue emitDataQueue;
    private final EmitterManager emitterManager;
    Instant lastEmitted;

    static {
        AsyncEmitter.EMIT_DATA_STOP_SEMAPHORE = new EmitData(null, null, null);
        AsyncEmitter.LOG = d.b(AsyncEmitter.class);
    }

    public AsyncEmitter(AsyncConfig asyncConfig0, ArrayBlockingQueue arrayBlockingQueue0, EmitterManager emitterManager0) {
        this.lastEmitted = Instant.now();
        this.asyncConfig = asyncConfig0;
        this.emitDataQueue = arrayBlockingQueue0;
        this.emitterManager = emitterManager0;
    }

    public Integer call() {
        EmitDataCache asyncEmitter$EmitDataCache0 = new EmitDataCache(this, this.asyncConfig.getEmitMaxEstimatedBytes());
        EmitData emitData0;
        while((emitData0 = (EmitData)this.emitDataQueue.poll(500L, TimeUnit.MILLISECONDS)) != AsyncEmitter.EMIT_DATA_STOP_SEMAPHORE) {
            if(emitData0 == null) {
                AsyncEmitter.LOG.v("Nothing on the async queue");
            }
            else {
                asyncEmitter$EmitDataCache0.add(emitData0);
            }
            b b0 = AsyncEmitter.LOG;
            b0.m("cache size: ({}) bytes and extract count: {}", asyncEmitter$EmitDataCache0.estimatedSize, asyncEmitter$EmitDataCache0.size);
            Instant instant0 = this.lastEmitted;
            Instant instant1 = Instant.now();
            long v = ChronoUnit.MILLIS.between(instant0, instant1);
            if(v > this.asyncConfig.getEmitWithinMillis()) {
                b0.m("{} elapsed > {}, going to emitAll", v, this.asyncConfig.getEmitWithinMillis());
                asyncEmitter$EmitDataCache0.emitAll();
            }
        }
        asyncEmitter$EmitDataCache0.emitAll();
        return 2;
    }

    @Override
    public Object call() {
        return this.call();
    }
}

