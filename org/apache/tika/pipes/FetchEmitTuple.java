package org.apache.tika.pipes;

import j..util.Objects;
import java.io.Serializable;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.pipes.emitter.EmitKey;
import org.apache.tika.pipes.extractor.EmbeddedDocumentBytesConfig;
import org.apache.tika.pipes.fetcher.FetchKey;

public class FetchEmitTuple implements Serializable {
    public static enum ON_PARSE_EXCEPTION {
        SKIP,
        EMIT;

    }

    public static final ON_PARSE_EXCEPTION DEFAULT_ON_PARSE_EXCEPTION;
    private EmbeddedDocumentBytesConfig embeddedDocumentBytesConfig;
    private EmitKey emitKey;
    private final FetchKey fetchKey;
    private final String id;
    private final Metadata metadata;
    private final ON_PARSE_EXCEPTION onParseException;
    private final ParseContext parseContext;

    static {
        FetchEmitTuple.DEFAULT_ON_PARSE_EXCEPTION = ON_PARSE_EXCEPTION.EMIT;
    }

    public FetchEmitTuple(String s, FetchKey fetchKey0, EmitKey emitKey0) {
        this(s, fetchKey0, emitKey0, new Metadata());
    }

    public FetchEmitTuple(String s, FetchKey fetchKey0, EmitKey emitKey0, Metadata metadata0) {
        this(s, fetchKey0, emitKey0, metadata0, new ParseContext());
    }

    public FetchEmitTuple(String s, FetchKey fetchKey0, EmitKey emitKey0, Metadata metadata0, ParseContext parseContext0) {
        this(s, fetchKey0, emitKey0, metadata0, parseContext0, ON_PARSE_EXCEPTION.EMIT);
    }

    public FetchEmitTuple(String s, FetchKey fetchKey0, EmitKey emitKey0, Metadata metadata0, ParseContext parseContext0, ON_PARSE_EXCEPTION fetchEmitTuple$ON_PARSE_EXCEPTION0) {
        this.id = s;
        this.fetchKey = fetchKey0;
        this.emitKey = emitKey0;
        this.metadata = metadata0;
        this.parseContext = parseContext0;
        this.onParseException = fetchEmitTuple$ON_PARSE_EXCEPTION0;
    }

    // 去混淆评级： 中等(70)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 != null && this.getClass() == object0.getClass() && Objects.equals(this.id, ((FetchEmitTuple)object0).id) && Objects.equals(this.fetchKey, ((FetchEmitTuple)object0).fetchKey) && Objects.equals(this.emitKey, ((FetchEmitTuple)object0).emitKey) && Objects.equals(this.metadata, ((FetchEmitTuple)object0).metadata) && Objects.equals(this.parseContext, ((FetchEmitTuple)object0).parseContext) && this.onParseException == ((FetchEmitTuple)object0).onParseException && Objects.equals(this.embeddedDocumentBytesConfig, ((FetchEmitTuple)object0).embeddedDocumentBytesConfig);
    }

    public EmitKey getEmitKey() {
        return this.emitKey;
    }

    public FetchKey getFetchKey() {
        return this.fetchKey;
    }

    public String getId() {
        return this.id;
    }

    public Metadata getMetadata() {
        return this.metadata;
    }

    public ON_PARSE_EXCEPTION getOnParseException() {
        return this.onParseException;
    }

    public ParseContext getParseContext() {
        return this.parseContext;
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(this.embeddedDocumentBytesConfig) + (Objects.hashCode(this.onParseException) + (Objects.hashCode(this.parseContext) + (Objects.hashCode(this.metadata) + (Objects.hashCode(this.emitKey) + (Objects.hashCode(this.fetchKey) + Objects.hashCode(this.id) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F) * 0x1F;
    }

    public void setEmitKey(EmitKey emitKey0) {
        this.emitKey = emitKey0;
    }

    @Override
    public String toString() {
        return "FetchEmitTuple{id=\'" + this.id + "\', fetchKey=" + this.fetchKey + ", emitKey=" + this.emitKey + ", metadata=" + this.metadata + ", parseContext=" + this.parseContext + ", onParseException=" + this.onParseException + ", embeddedDocumentBytesConfig=" + this.embeddedDocumentBytesConfig + "}";
    }
}

