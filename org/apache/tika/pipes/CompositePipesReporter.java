package org.apache.tika.pipes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.tika.config.Field;
import org.apache.tika.config.Initializable;
import org.apache.tika.config.InitializableProblemHandler;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.pipes.pipesiterator.TotalCountResult;

public class CompositePipesReporter extends PipesReporter implements Initializable {
    private List pipesReporters;

    public CompositePipesReporter() {
        this.pipesReporters = new ArrayList();
    }

    @Field
    public void addPipesReporter(PipesReporter pipesReporter0) {
        this.pipesReporters.add(pipesReporter0);
    }

    @Override  // org.apache.tika.config.Initializable
    public void checkInitialization(InitializableProblemHandler initializableProblemHandler0) {
        List list0 = this.pipesReporters;
        if(list0 == null) {
            throw new TikaConfigException("must specify \'pipesReporters\'");
        }
        if(list0.size() == 0) {
            throw new TikaConfigException("must specify at least one pipes reporter");
        }
    }

    @Override  // org.apache.tika.pipes.PipesReporter
    public void close() {
        Throwable throwable0 = null;
        for(Object object0: this.pipesReporters) {
            PipesReporter pipesReporter0 = (PipesReporter)object0;
            try {
                pipesReporter0.close();
            }
            catch(IOException throwable0) {
            }
        }
        if(throwable0 != null) {
            throw throwable0;
        }
    }

    @Override  // org.apache.tika.pipes.PipesReporter
    public void error(String s) {
        for(Object object0: this.pipesReporters) {
            ((PipesReporter)object0).error(s);
        }
    }

    @Override  // org.apache.tika.pipes.PipesReporter
    public void error(Throwable throwable0) {
        for(Object object0: this.pipesReporters) {
            ((PipesReporter)object0).error(throwable0);
        }
    }

    public List getPipesReporters() {
        return this.pipesReporters;
    }

    @Override  // org.apache.tika.config.Initializable
    public void initialize(Map map0) {
    }

    @Override  // org.apache.tika.pipes.PipesReporter
    public void report(FetchEmitTuple fetchEmitTuple0, PipesResult pipesResult0, long v) {
        for(Object object0: this.pipesReporters) {
            ((PipesReporter)object0).report(fetchEmitTuple0, pipesResult0, v);
        }
    }

    @Override  // org.apache.tika.pipes.PipesReporter
    public void report(TotalCountResult totalCountResult0) {
        for(Object object0: this.pipesReporters) {
            ((PipesReporter)object0).report(totalCountResult0);
        }
    }

    @Override  // org.apache.tika.pipes.PipesReporter
    public boolean supportsTotalCount() {
        for(Object object0: this.pipesReporters) {
            if(((PipesReporter)object0).supportsTotalCount()) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }
}

