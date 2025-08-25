package org.apache.tika.pipes.pipesiterator.filelist;

import io.flutter.plugin.editing.h;
import java.io.BufferedReader;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import org.apache.tika.config.Field;
import org.apache.tika.config.Initializable;
import org.apache.tika.config.InitializableProblemHandler;
import org.apache.tika.config.TikaConfig;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.pipes.FetchEmitTuple;
import org.apache.tika.pipes.HandlerConfig;
import org.apache.tika.pipes.emitter.EmitKey;
import org.apache.tika.pipes.fetcher.FetchKey;
import org.apache.tika.pipes.pipesiterator.PipesIterator;
import org.apache.tika.utils.StringUtils;

public class FileListPipesIterator extends PipesIterator implements Initializable {
    @Field
    private String fileList;
    private Path fileListPath;
    @Field
    private boolean hasHeader;

    public FileListPipesIterator() {
        this.hasHeader = false;
    }

    @Override  // org.apache.tika.pipes.pipesiterator.PipesIterator, org.apache.tika.config.Initializable
    public void checkInitialization(InitializableProblemHandler initializableProblemHandler0) {
        TikaConfig.mustNotBeEmpty("fileList", this.fileList);
        TikaConfig.mustNotBeEmpty("fetcherName", this.getFetcherName());
        TikaConfig.mustNotBeEmpty("emitterName", this.getFetcherName());
        Path path0 = Paths.get(this.fileList, new String[0]);
        this.fileListPath = path0;
        if(!Files.isRegularFile(path0, new LinkOption[0])) {
            throw new TikaConfigException("file list " + this.fileList + " does not exist. Must specify an existing file");
        }
    }

    @Override  // org.apache.tika.pipes.pipesiterator.PipesIterator
    public void enqueue() {
        try(BufferedReader bufferedReader0 = h.d(this.fileListPath)) {
            if(this.hasHeader) {
                bufferedReader0.readLine();
            }
            for(String s = bufferedReader0.readLine(); true; s = bufferedReader0.readLine()) {
                if(s == null) {
                    break;
                }
                if(!s.startsWith("#") && !StringUtils.isBlank(s)) {
                    FetchKey fetchKey0 = new FetchKey(this.getFetcherName(), s);
                    EmitKey emitKey0 = new EmitKey(this.getEmitterName(), s);
                    ParseContext parseContext0 = new ParseContext();
                    HandlerConfig handlerConfig0 = this.getHandlerConfig();
                    parseContext0.set(HandlerConfig.class, handlerConfig0);
                    this.tryToAdd(new FetchEmitTuple(s, fetchKey0, emitKey0, new Metadata(), parseContext0, this.getOnParseException()));
                }
            }
        }
    }

    @Field
    public void setFileList(String s) {
        this.fileList = s;
    }

    @Field
    public void setHasHeader(boolean z) {
        this.hasHeader = z;
    }
}

