package org.apache.tika.parser;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PipedReader;
import java.io.PipedWriter;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.concurrent.Executor;
import org.apache.tika.exception.ZeroByteFileException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.sax.BodyContentHandler;

public class ParsingReader extends Reader {
    class ParsingTask implements Runnable {
        private ParsingTask() {
        }

        public ParsingTask(int v) {
        }

        @Override
        public void run() {
            try {
                BodyContentHandler bodyContentHandler0 = new BodyContentHandler(ParsingReader.this.writer);
                ParsingReader.this.parser.parse(ParsingReader.this.stream, bodyContentHandler0, ParsingReader.this.metadata, ParsingReader.this.context);
            }
            catch(Throwable throwable0) {
                ParsingReader.this.throwable = throwable0;
            }
            try {
                ParsingReader.this.stream.close();
            }
            catch(Throwable throwable1) {
                if(ParsingReader.this.throwable == null) {
                    ParsingReader.this.throwable = throwable1;
                }
            }
            try {
                ParsingReader.this.writer.close();
            }
            catch(Throwable throwable2) {
                if(ParsingReader.this.throwable == null) {
                    ParsingReader.this.throwable = throwable2;
                }
            }
        }
    }

    private final ParseContext context;
    private final Metadata metadata;
    private final Parser parser;
    private final Reader reader;
    private final InputStream stream;
    private transient Throwable throwable;
    private final Writer writer;

    public ParsingReader(File file0) {
        this(new FileInputStream(file0), file0.getName());
    }

    public ParsingReader(InputStream inputStream0) {
        this(new AutoDetectParser(), inputStream0, new Metadata(), new ParseContext());
        this.context.set(Parser.class, this.parser);
    }

    public ParsingReader(InputStream inputStream0, String s) {
        this(new AutoDetectParser(), inputStream0, ParsingReader.getMetadata(s), new ParseContext());
        this.context.set(Parser.class, this.parser);
    }

    public ParsingReader(Path path0) {
        this(Files.newInputStream(path0, new OpenOption[0]), path0.getFileName().toString());
    }

    public ParsingReader(Parser parser0, InputStream inputStream0, Metadata metadata0, ParseContext parseContext0) {
        this(parser0, inputStream0, metadata0, parseContext0, (Runnable runnable0) -> {
            String s = metadata0.get("resourceName");
            Thread thread0 = new Thread(runnable0, (s == null ? "Apache Tika" : "Apache Tika: " + s));
            thread0.setDaemon(true);
            thread0.start();
        });
    }

    public ParsingReader(Parser parser0, InputStream inputStream0, Metadata metadata0, ParseContext parseContext0, Executor executor0) {
        this.parser = parser0;
        PipedReader pipedReader0 = new PipedReader();
        BufferedReader bufferedReader0 = new BufferedReader(pipedReader0);
        this.reader = bufferedReader0;
        try {
            this.writer = new PipedWriter(pipedReader0);
        }
        catch(IOException iOException0) {
            throw new IllegalStateException(iOException0);
        }
        this.stream = inputStream0;
        this.metadata = metadata0;
        this.context = parseContext0;
        executor0.execute(new ParsingTask(this, 0));
        bufferedReader0.mark(1);
        bufferedReader0.read();
        bufferedReader0.reset();
    }

    @Override
    public void close() {
        this.reader.close();
    }

    private static Metadata getMetadata(String s) {
        Metadata metadata0 = new Metadata();
        if(s != null && s.length() > 0) {
            metadata0.set("resourceName", s);
        }
        return metadata0;
    }

    // 检测为 Lambda 实现
    private static void lambda$new$0(Metadata metadata0, Runnable runnable0) [...]

    @Override
    public int read(char[] arr_c, int v, int v1) {
        Throwable throwable0 = this.throwable;
        if(throwable0 instanceof ZeroByteFileException) {
            return -1;
        }
        if(throwable0 instanceof IOException) {
            throw (IOException)throwable0;
        }
        if(throwable0 != null) {
            throw new IOException("", this.throwable);
        }
        return this.reader.read(arr_c, v, v1);
    }
}

