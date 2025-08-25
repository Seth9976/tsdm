package org.apache.tika.pipes;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.tika.config.Field;
import org.apache.tika.config.Initializable;
import org.apache.tika.config.InitializableProblemHandler;
import org.apache.tika.exception.TikaConfigException;

public abstract class PipesReporterBase extends PipesReporter implements Initializable {
    static class AcceptAllFilter extends StatusFilter {
        private AcceptAllFilter() {
            super(0);
        }

        public AcceptAllFilter(int v) {
        }

        @Override  // org.apache.tika.pipes.PipesReporterBase$StatusFilter
        public boolean accept(STATUS pipesResult$STATUS0) {
            return true;
        }
    }

    static class ExcludesFilter extends StatusFilter {
        private final Set excludes;

        public ExcludesFilter(Set set0) {
            super(0);
            this.excludes = set0;
        }

        @Override  // org.apache.tika.pipes.PipesReporterBase$StatusFilter
        public boolean accept(STATUS pipesResult$STATUS0) {
            return !this.excludes.contains(pipesResult$STATUS0);
        }
    }

    static class IncludesFilter extends StatusFilter {
        private final Set includes;

        private IncludesFilter(Set set0) {
            super(0);
            this.includes = set0;
        }

        public IncludesFilter(Set set0, int v) {
            this(set0);
        }

        @Override  // org.apache.tika.pipes.PipesReporterBase$StatusFilter
        public boolean accept(STATUS pipesResult$STATUS0) {
            return this.includes.contains(pipesResult$STATUS0);
        }
    }

    static abstract class StatusFilter {
        private StatusFilter() {
        }

        public StatusFilter(int v) {
        }

        public abstract boolean accept(STATUS arg1);
    }

    private final Set excludes;
    private final Set includes;
    private StatusFilter statusFilter;

    public PipesReporterBase() {
        this.includes = new HashSet();
        this.excludes = new HashSet();
    }

    public boolean accept(STATUS pipesResult$STATUS0) {
        return this.statusFilter.accept(pipesResult$STATUS0);
    }

    private StatusFilter buildStatusFilter(Set set0, Set set1) {
        if(set0.size() > 0 && set1.size() > 0) {
            throw new TikaConfigException("Only one of includes and excludes may have any contents");
        }
        if(set0.size() > 0) {
            return new IncludesFilter(set0, 0);
        }
        return set1.size() > 0 ? new ExcludesFilter(set1) : new AcceptAllFilter(0);
    }

    @Override  // org.apache.tika.config.Initializable
    public void checkInitialization(InitializableProblemHandler initializableProblemHandler0) {
    }

    private String getOptionString() [...] // 潜在的解密器

    @Override  // org.apache.tika.config.Initializable
    public void initialize(Map map0) {
        this.statusFilter = this.buildStatusFilter(this.includes, this.excludes);
    }

    @Field
    public void setExcludes(List list0) {
        for(Object object0: list0) {
            String s = (String)object0;
            try {
                this.excludes.add(STATUS.valueOf(s));
            }
            catch(IllegalArgumentException illegalArgumentException0) {
                throw new TikaConfigException("I regret I don\'t recognize " + s + ". I only understand: " + "CLIENT_UNAVAILABLE_WITHIN_MS, FETCHER_INITIALIZATION_EXCEPTION, FETCH_EXCEPTION, EMPTY_OUTPUT, PARSE_EXCEPTION_NO_EMIT, PARSE_EXCEPTION_EMIT, PARSE_SUCCESS, PARSE_SUCCESS_WITH_EXCEPTION, OOM, TIMEOUT, UNSPECIFIED_CRASH, NO_EMITTER_FOUND, EMIT_SUCCESS, EMIT_SUCCESS_PARSE_EXCEPTION, EMIT_EXCEPTION, INTERRUPTED_EXCEPTION, NO_FETCHER_FOUND, INTERMEDIATE_RESULT", illegalArgumentException0);
            }
        }
    }

    @Field
    public void setIncludes(List list0) {
        for(Object object0: list0) {
            String s = (String)object0;
            try {
                this.includes.add(STATUS.valueOf(s));
            }
            catch(IllegalArgumentException illegalArgumentException0) {
                throw new TikaConfigException("I regret I don\'t recognize " + s + ". I only understand: " + "CLIENT_UNAVAILABLE_WITHIN_MS, FETCHER_INITIALIZATION_EXCEPTION, FETCH_EXCEPTION, EMPTY_OUTPUT, PARSE_EXCEPTION_NO_EMIT, PARSE_EXCEPTION_EMIT, PARSE_SUCCESS, PARSE_SUCCESS_WITH_EXCEPTION, OOM, TIMEOUT, UNSPECIFIED_CRASH, NO_EMITTER_FOUND, EMIT_SUCCESS, EMIT_SUCCESS_PARSE_EXCEPTION, EMIT_EXCEPTION, INTERRUPTED_EXCEPTION, NO_FETCHER_FOUND, INTERMEDIATE_RESULT", illegalArgumentException0);
            }
        }
    }
}

