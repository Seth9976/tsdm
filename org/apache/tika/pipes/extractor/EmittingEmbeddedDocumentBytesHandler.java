package org.apache.tika.pipes.extractor;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import org.apache.tika.exception.TikaConfigException;
import org.apache.tika.extractor.AbstractEmbeddedDocumentBytesHandler;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.pipes.FetchEmitTuple;
import org.apache.tika.pipes.emitter.EmitKey;
import org.apache.tika.pipes.emitter.Emitter;
import org.apache.tika.pipes.emitter.EmitterManager;
import org.apache.tika.pipes.emitter.StreamEmitter;
import org.apache.tika.pipes.emitter.TikaEmitterException;

public class EmittingEmbeddedDocumentBytesHandler extends AbstractEmbeddedDocumentBytesHandler {
    private static final Metadata METADATA;
    private static final ParseContext PARSE_CONTEXT;
    private final EmitKey containerEmitKey;
    private final EmbeddedDocumentBytesConfig embeddedDocumentBytesConfig;
    private final StreamEmitter emitter;

    static {
        EmittingEmbeddedDocumentBytesHandler.METADATA = new Metadata();
        EmittingEmbeddedDocumentBytesHandler.PARSE_CONTEXT = new ParseContext();
    }

    public EmittingEmbeddedDocumentBytesHandler(FetchEmitTuple fetchEmitTuple0, EmitterManager emitterManager0) {
        this.containerEmitKey = fetchEmitTuple0.getEmitKey();
        EmbeddedDocumentBytesConfig embeddedDocumentBytesConfig0 = (EmbeddedDocumentBytesConfig)fetchEmitTuple0.getParseContext().get(EmbeddedDocumentBytesConfig.class);
        this.embeddedDocumentBytesConfig = embeddedDocumentBytesConfig0;
        if(embeddedDocumentBytesConfig0 == null) {
            throw new TikaConfigException("EmbeddedDocumentBytesConfig must not be null!");
        }
        Emitter emitter0 = emitterManager0.getEmitter(embeddedDocumentBytesConfig0.getEmitter());
        if(!(emitter0 instanceof StreamEmitter)) {
            throw new TikaConfigException("Emitter " + embeddedDocumentBytesConfig0.getEmitter() + " must implement a StreamEmitter");
        }
        this.emitter = (StreamEmitter)emitter0;
    }

    @Override  // org.apache.tika.extractor.AbstractEmbeddedDocumentBytesHandler
    public void add(int v, Metadata metadata0, InputStream inputStream0) {
        String s = this.getEmitKey(this.containerEmitKey.getEmitKey(), v, this.embeddedDocumentBytesConfig, metadata0);
        try {
            this.emitter.emit(s, inputStream0, EmittingEmbeddedDocumentBytesHandler.METADATA, EmittingEmbeddedDocumentBytesHandler.PARSE_CONTEXT);
        }
        catch(TikaEmitterException tikaEmitterException0) {
            throw new IOException(tikaEmitterException0);
        }
    }

    @Override
    public void close() {
        StreamEmitter streamEmitter0 = this.emitter;
        if(streamEmitter0 instanceof Closeable) {
            ((Closeable)streamEmitter0).close();
        }
    }
}

