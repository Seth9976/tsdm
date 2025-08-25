package org.apache.tika.fork;

import j..util.DesugarCollections;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import org.apache.tika.config.Field;
import org.apache.tika.exception.TikaException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.AutoDetectParser;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.apache.tika.sax.AbstractRecursiveParserWrapperHandler;
import org.apache.tika.sax.TeeContentHandler;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

public class ForkParser implements Closeable, Parser {
    private int currentlyInUse;
    private List java;
    private final ClassLoader loader;
    @Field
    private int maxFilesProcessedPerClient;
    private final Parser parser;
    private final ParserFactoryFactory parserFactoryFactory;
    private final Queue pool;
    @Field
    private int poolSize;
    private static final long serialVersionUID = 0xBB20CBA21A5FBDF2L;
    @Field
    private long serverParseTimeoutMillis;
    @Field
    private long serverPulseMillis;
    @Field
    private long serverWaitTimeoutMillis;
    private final Path tikaBin;

    public ForkParser() {
        this(ForkParser.class.getClassLoader());
    }

    public ForkParser(ClassLoader classLoader0) {
        this(classLoader0, new AutoDetectParser());
    }

    public ForkParser(ClassLoader classLoader0, Parser parser0) {
        this.pool = new LinkedList();
        this.java = Arrays.asList(new String[]{"java", "-Xmx32m", "-Djava.awt.headless=true"});
        this.poolSize = 5;
        this.currentlyInUse = 0;
        this.serverPulseMillis = 1000L;
        this.serverParseTimeoutMillis = 60000L;
        this.serverWaitTimeoutMillis = 60000L;
        this.maxFilesProcessedPerClient = -1;
        if(parser0 instanceof ForkParser) {
            throw new IllegalArgumentException("The underlying parser of a ForkParser should not be a ForkParser, but a specific implementation.");
        }
        this.tikaBin = null;
        this.parserFactoryFactory = null;
        this.loader = classLoader0;
        this.parser = parser0;
    }

    public ForkParser(Path path0, ParserFactoryFactory parserFactoryFactory0) {
        this.pool = new LinkedList();
        this.java = Arrays.asList(new String[]{"java", "-Xmx32m", "-Djava.awt.headless=true"});
        this.poolSize = 5;
        this.currentlyInUse = 0;
        this.serverPulseMillis = 1000L;
        this.serverParseTimeoutMillis = 60000L;
        this.serverWaitTimeoutMillis = 60000L;
        this.maxFilesProcessedPerClient = -1;
        this.loader = null;
        this.parser = null;
        this.tikaBin = path0;
        this.parserFactoryFactory = parserFactoryFactory0;
    }

    public ForkParser(Path path0, ParserFactoryFactory parserFactoryFactory0, ClassLoader classLoader0) {
        this.pool = new LinkedList();
        this.java = Arrays.asList(new String[]{"java", "-Xmx32m", "-Djava.awt.headless=true"});
        this.poolSize = 5;
        this.currentlyInUse = 0;
        this.serverPulseMillis = 1000L;
        this.serverParseTimeoutMillis = 60000L;
        this.serverWaitTimeoutMillis = 60000L;
        this.maxFilesProcessedPerClient = -1;
        this.parser = null;
        this.loader = classLoader0;
        this.tikaBin = path0;
        this.parserFactoryFactory = parserFactoryFactory0;
    }

    private ForkClient acquireClient() {
        synchronized(this) {
            while(true) {
                ForkClient forkClient0 = (ForkClient)this.pool.poll();
                if(forkClient0 == null && this.currentlyInUse < this.poolSize) {
                    forkClient0 = this.newClient();
                }
                if(forkClient0 != null && !forkClient0.ping()) {
                    forkClient0.close();
                    forkClient0 = null;
                }
                if(forkClient0 != null) {
                    ++this.currentlyInUse;
                    return forkClient0;
                }
                if(this.currentlyInUse >= this.poolSize) {
                    try {
                        this.wait();
                        continue;
                    }
                    catch(InterruptedException interruptedException0) {
                    }
                    break;
                }
            }
        }
        throw new TikaException("Interrupted while waiting for a fork parser", interruptedException0);
    }

    @Override
    public void close() {
        synchronized(this) {
            for(Object object0: this.pool) {
                ((ForkClient)object0).close();
            }
            this.pool.clear();
            this.poolSize = 0;
        }
    }

    public List getJavaCommandAsList() {
        return DesugarCollections.unmodifiableList(this.java);
    }

    public int getPoolSize() {
        synchronized(this) {
        }
        return this.poolSize;
    }

    @Override  // org.apache.tika.parser.Parser
    public Set getSupportedTypes(ParseContext parseContext0) {
        return this.parser.getSupportedTypes(parseContext0);
    }

    private ForkClient newClient() {
        TimeoutLimits timeoutLimits0 = new TimeoutLimits(this.serverPulseMillis, this.serverParseTimeoutMillis, this.serverWaitTimeoutMillis);
        ClassLoader classLoader0 = this.loader;
        if(classLoader0 == null && this.parser == null && this.tikaBin != null && this.parserFactoryFactory != null) {
            return new ForkClient(this.tikaBin, this.parserFactoryFactory, this.java, timeoutLimits0);
        }
        if(classLoader0 != null && this.parser != null && this.tikaBin == null && this.parserFactoryFactory == null) {
            return new ForkClient(this.loader, this.parser, this.java, timeoutLimits0);
        }
        if(classLoader0 == null || this.parser != null || this.tikaBin == null || this.parserFactoryFactory == null) {
            throw new IllegalStateException("Unexpected combination of state items");
        }
        return new ForkClient(this.tikaBin, this.parserFactoryFactory, this.loader, this.java, timeoutLimits0);
    }

    @Override  // org.apache.tika.parser.Parser
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        Throwable throwable1;
        boolean z = false;
        if(inputStream0 == null) {
            throw new NullPointerException("null stream");
        }
        ForkClient forkClient0 = this.acquireClient();
        try {
            try {
                if(!(contentHandler0 instanceof AbstractRecursiveParserWrapperHandler)) {
                    contentHandler0 = new TeeContentHandler(new ContentHandler[]{contentHandler0, new MetadataContentHandler(metadata0)});
                }
                throwable1 = forkClient0.call("parse", new Object[]{inputStream0, contentHandler0, metadata0, parseContext0});
                goto label_17;
            }
            catch(TikaException tikaException0) {
                try {
                    throw tikaException0;
                }
                catch(Throwable throwable0) {
                    z = true;
                }
            }
            catch(IOException iOException0) {
                throw new TikaException("Failed to communicate with a forked parser process. The process has most likely crashed due to some error like running out of memory. A new process will be started for the next parsing request.", iOException0);
            }
        }
        catch(Throwable throwable0) {
        }
        this.releaseClient(forkClient0, z);
        throw throwable0;
    label_17:
        this.releaseClient(forkClient0, true);
        if(throwable1 instanceof IOException) {
            throw (IOException)throwable1;
        }
        if(throwable1 instanceof SAXException) {
            throw (SAXException)throwable1;
        }
        if(throwable1 instanceof TikaException) {
            throw (TikaException)throwable1;
        }
        if(throwable1 != null) {
            throw new TikaException("Unexpected error in forked server process", throwable1);
        }
    }

    private void releaseClient(ForkClient forkClient0, boolean z) {
        synchronized(this) {
            int v1 = this.currentlyInUse - 1;
            this.currentlyInUse = v1;
            if(v1 + this.pool.size() >= this.poolSize || !z) {
                forkClient0.close();
            }
            else {
                if(this.maxFilesProcessedPerClient <= 0 || forkClient0.getFilesProcessed() < this.maxFilesProcessedPerClient) {
                    this.pool.offer(forkClient0);
                }
                else {
                    forkClient0.close();
                }
                this.notifyAll();
            }
        }
    }

    public void setJavaCommand(List list0) {
        this.java = new ArrayList(list0);
    }

    public void setMaxFilesProcessedPerServer(int v) {
        this.maxFilesProcessedPerClient = v;
    }

    public void setPoolSize(int v) {
        synchronized(this) {
            this.poolSize = v;
        }
    }

    public void setServerParseTimeoutMillis(long v) {
        this.serverParseTimeoutMillis = v;
    }

    public void setServerPulseMillis(long v) {
        this.serverPulseMillis = v;
    }

    public void setServerWaitTimeoutMillis(long v) {
        this.serverWaitTimeoutMillis = v;
    }
}

