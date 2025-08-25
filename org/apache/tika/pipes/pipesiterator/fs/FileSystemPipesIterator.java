package org.apache.tika.pipes.pipesiterator.fs;

import java.io.Closeable;
import java.io.IOException;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import org.apache.tika.config.Field;
import org.apache.tika.config.Initializable;
import org.apache.tika.config.InitializableProblemHandler;
import org.apache.tika.config.TikaConfig;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.pipes.FetchEmitTuple;
import org.apache.tika.pipes.HandlerConfig;
import org.apache.tika.pipes.async.AsyncProcessor;
import org.apache.tika.pipes.emitter.EmitKey;
import org.apache.tika.pipes.fetcher.FetchKey;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.pipes.pipesiterator.TotalCountResult.STATUS;
import org.apache.tika.pipes.pipesiterator.TotalCountResult;
import org.apache.tika.pipes.pipesiterator.TotalCounter;
import q3.b;
import q3.d;

public class FileSystemPipesIterator extends PipesIterator implements Closeable, Initializable, TotalCounter {
    class FSFileVisitor implements FileVisitor {
        private final String emitterName;
        private final String fetcherName;

        private FSFileVisitor(String s, String s1) {
            this.fetcherName = s;
            this.emitterName = s1;
        }

        public FSFileVisitor(String s, String s1, int v) {
            this(s, s1);
        }

        @Override
        public FileVisitResult postVisitDirectory(Object object0, IOException iOException0) {
            return this.postVisitDirectory(((Path)object0), iOException0);
        }

        public FileVisitResult postVisitDirectory(Path path0, IOException iOException0) {
            return FileVisitResult.CONTINUE;
        }

        @Override
        public FileVisitResult preVisitDirectory(Object object0, BasicFileAttributes basicFileAttributes0) {
            return this.preVisitDirectory(((Path)object0), basicFileAttributes0);
        }

        public FileVisitResult preVisitDirectory(Path path0, BasicFileAttributes basicFileAttributes0) {
            return FileVisitResult.CONTINUE;
        }

        @Override
        public FileVisitResult visitFile(Object object0, BasicFileAttributes basicFileAttributes0) {
            return this.visitFile(((Path)object0), basicFileAttributes0);
        }

        public FileVisitResult visitFile(Path path0, BasicFileAttributes basicFileAttributes0) {
            String s = FileSystemPipesIterator.this.basePath.relativize(path0).toString();
            try {
                ParseContext parseContext0 = new ParseContext();
                HandlerConfig handlerConfig0 = FileSystemPipesIterator.this.getHandlerConfig();
                parseContext0.set(HandlerConfig.class, handlerConfig0);
                FetchEmitTuple fetchEmitTuple0 = new FetchEmitTuple(s, new FetchKey(this.fetcherName, s), new EmitKey(this.emitterName, s), new Metadata(), parseContext0, FileSystemPipesIterator.this.getOnParseException());
                FileSystemPipesIterator.this.tryToAdd(fetchEmitTuple0);
                return FileVisitResult.CONTINUE;
            }
            catch(TimeoutException timeoutException0) {
                throw new IOException(timeoutException0);
            }
            catch(InterruptedException unused_ex) {
                return FileVisitResult.TERMINATE;
            }
        }

        @Override
        public FileVisitResult visitFileFailed(Object object0, IOException iOException0) {
            return this.visitFileFailed(((Path)object0), iOException0);
        }

        public FileVisitResult visitFileFailed(Path path0, IOException iOException0) {
            return FileVisitResult.CONTINUE;
        }
    }

    static class FileCountWorker implements Closeable, TotalCounter {
        static class FSFileCounter implements FileVisitor {
            private final AtomicLong count;

            private FSFileCounter(AtomicLong atomicLong0) {
                this.count = atomicLong0;
            }

            public FSFileCounter(AtomicLong atomicLong0, int v) {
                this(atomicLong0);
            }

            @Override
            public FileVisitResult postVisitDirectory(Object object0, IOException iOException0) {
                return this.postVisitDirectory(((Path)object0), iOException0);
            }

            public FileVisitResult postVisitDirectory(Path path0, IOException iOException0) {
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult preVisitDirectory(Object object0, BasicFileAttributes basicFileAttributes0) {
                return this.preVisitDirectory(((Path)object0), basicFileAttributes0);
            }

            public FileVisitResult preVisitDirectory(Path path0, BasicFileAttributes basicFileAttributes0) {
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult visitFile(Object object0, BasicFileAttributes basicFileAttributes0) {
                return this.visitFile(((Path)object0), basicFileAttributes0);
            }

            public FileVisitResult visitFile(Path path0, BasicFileAttributes basicFileAttributes0) {
                this.count.incrementAndGet();
                return FileVisitResult.CONTINUE;
            }

            @Override
            public FileVisitResult visitFileFailed(Object object0, IOException iOException0) {
                return this.visitFileFailed(((Path)object0), iOException0);
            }

            public FileVisitResult visitFileFailed(Path path0, IOException iOException0) {
                return FileVisitResult.CONTINUE;
            }
        }

        private final Path basePath;
        private TotalCountResult finalResult;
        private STATUS status;
        private final AtomicLong totalCount;
        private Thread totalCounterThread;

        public FileCountWorker(Path path0) {
            this.totalCount = new AtomicLong(0L);
            this.basePath = path0;
            this.status = STATUS.NOT_COMPLETED;
        }

        @Override
        public void close() {
            this.totalCounterThread.interrupt();
        }

        @Override  // org.apache.tika.pipes.pipesiterator.TotalCounter
        public TotalCountResult getTotalCount() {
            TotalCountResult totalCountResult0 = this.finalResult;
            return totalCountResult0 == null ? new TotalCountResult(this.totalCount.get(), this.status) : totalCountResult0;
        }

        // 检测为 Lambda 实现
        private void lambda$startTotalCount$0() [...]

        @Override  // org.apache.tika.pipes.pipesiterator.TotalCounter
        public void startTotalCount() {
            Thread thread0 = new Thread(() -> try {
                FSFileCounter fileSystemPipesIterator$FileCountWorker$FSFileCounter0 = new FSFileCounter(this.totalCount, 0);
                Files.walkFileTree(this.basePath, fileSystemPipesIterator$FileCountWorker$FSFileCounter0);
                this.status = STATUS.COMPLETED;
                this.finalResult = new TotalCountResult(this.totalCount.get(), this.status);
            }
            catch(IOException iOException0) {
                FileSystemPipesIterator.LOG.i("problem counting files", iOException0);
                this.status = STATUS.EXCEPTION;
                this.finalResult = new TotalCountResult(this.totalCount.get(), this.status);
            });
            this.totalCounterThread = thread0;
            thread0.setDaemon(true);
            this.totalCounterThread.start();
        }
    }

    private static final b LOG;
    private Path basePath;
    private boolean countTotal;
    private FileCountWorker fileCountWorker;

    static {
        FileSystemPipesIterator.LOG = d.b(AsyncProcessor.class);
    }

    public FileSystemPipesIterator() {
        this.countTotal = false;
    }

    public FileSystemPipesIterator(Path path0) {
        this.countTotal = false;
        this.basePath = path0;
    }

    @Override  // org.apache.tika.pipes.pipesiterator.PipesIterator, org.apache.tika.config.Initializable
    public void checkInitialization(InitializableProblemHandler initializableProblemHandler0) {
        TikaConfig.mustNotBeEmpty("basePath", this.basePath);
        TikaConfig.mustNotBeEmpty("fetcherName", this.getFetcherName());
        TikaConfig.mustNotBeEmpty("emitterName", this.getFetcherName());
    }

    @Override
    public void close() {
        FileCountWorker fileSystemPipesIterator$FileCountWorker0 = this.fileCountWorker;
        if(fileSystemPipesIterator$FileCountWorker0 != null) {
            fileSystemPipesIterator$FileCountWorker0.close();
        }
    }

    @Override  // org.apache.tika.pipes.pipesiterator.PipesIterator
    public void enqueue() {
        if(Files.isDirectory(this.basePath, new LinkOption[0])) {
            try {
                Files.walkFileTree(this.basePath, new FSFileVisitor(this, this.getFetcherName(), this.getEmitterName(), 0));
                return;
            }
            catch(IOException iOException0) {
                Throwable throwable0 = iOException0.getCause();
                if(throwable0 != null && throwable0 instanceof TimeoutException) {
                    throw (TimeoutException)throwable0;
                }
                throw iOException0;
            }
        }
        throw new IllegalArgumentException("\"basePath\" directory does not exist: " + this.basePath.toAbsolutePath());
    }

    @Override  // org.apache.tika.pipes.pipesiterator.TotalCounter
    public TotalCountResult getTotalCount() {
        return this.countTotal ? this.fileCountWorker.getTotalCount() : TotalCountResult.UNSUPPORTED;
    }

    @Override  // org.apache.tika.pipes.pipesiterator.PipesIterator, org.apache.tika.config.Initializable
    public void initialize(Map map0) {
        if(this.countTotal) {
            this.fileCountWorker = new FileCountWorker(this.basePath);
        }
    }

    @Field
    public void setBasePath(String s) {
        this.basePath = Paths.get(s, new String[0]);
    }

    @Field
    public void setCountTotal(boolean z) {
        this.countTotal = z;
    }

    @Override  // org.apache.tika.pipes.pipesiterator.TotalCounter
    public void startTotalCount() {
        if(!this.countTotal) {
            return;
        }
        this.fileCountWorker.startTotalCount();
    }
}

