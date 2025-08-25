package org.apache.tika.pipes;

import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;

public class PipesParser implements Closeable {
    private final ArrayBlockingQueue clientQueue;
    private final List clients;
    private final PipesConfig pipesConfig;

    public PipesParser(PipesConfig pipesConfig0) {
        this.clients = new ArrayList();
        this.pipesConfig = pipesConfig0;
        this.clientQueue = new ArrayBlockingQueue(pipesConfig0.getNumClients());
        for(int v = 0; v < pipesConfig0.getNumClients(); ++v) {
            PipesClient pipesClient0 = new PipesClient(pipesConfig0);
            this.clientQueue.offer(pipesClient0);
            this.clients.add(pipesClient0);
        }
    }

    @Override
    public void close() {
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: this.clients) {
            PipesClient pipesClient0 = (PipesClient)object0;
            try {
                pipesClient0.close();
            }
            catch(IOException iOException0) {
                arrayList0.add(iOException0);
            }
        }
        if(arrayList0.size() > 0) {
            throw (IOException)arrayList0.get(0);
        }
    }

    public PipesResult parse(FetchEmitTuple fetchEmitTuple0) {
        PipesResult pipesResult0;
        PipesClient pipesClient0 = null;
        try {
            pipesClient0 = (PipesClient)this.clientQueue.poll(this.pipesConfig.getMaxWaitForClientMillis(), TimeUnit.MILLISECONDS);
            if(pipesClient0 == null) {
                return PipesResult.CLIENT_UNAVAILABLE_WITHIN_MS;
            }
            pipesResult0 = pipesClient0.process(fetchEmitTuple0);
        }
        catch(Throwable throwable0) {
            if(pipesClient0 != null) {
                this.clientQueue.offer(pipesClient0);
            }
            throw throwable0;
        }
        this.clientQueue.offer(pipesClient0);
        return pipesResult0;
    }
}

