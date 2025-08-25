package org.apache.tika.sax;

import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Locale;
import org.apache.tika.parser.ParseContext;
import org.xml.sax.ContentHandler;
import org.xml.sax.helpers.DefaultHandler;

public class BasicContentHandlerFactory implements ContentHandlerFactory, WriteLimiter {
    public static enum HANDLER_TYPE {
        BODY,
        IGNORE,
        TEXT,
        HTML,
        XML;

    }

    private final ParseContext parseContext;
    private final boolean throwOnWriteLimitReached;
    private final HANDLER_TYPE type;
    private final int writeLimit;

    public BasicContentHandlerFactory(HANDLER_TYPE basicContentHandlerFactory$HANDLER_TYPE0, int v) {
        this(basicContentHandlerFactory$HANDLER_TYPE0, v, true, null);
    }

    public BasicContentHandlerFactory(HANDLER_TYPE basicContentHandlerFactory$HANDLER_TYPE0, int v, boolean z, ParseContext parseContext0) {
        this.type = basicContentHandlerFactory$HANDLER_TYPE0;
        this.writeLimit = v;
        this.throwOnWriteLimitReached = z;
        this.parseContext = parseContext0;
        if(!z && parseContext0 == null) {
            throw new IllegalArgumentException("parse context must not be null if throwOnWriteLimitReached is false");
        }
    }

    private ContentHandler getFormatHandler() {
        switch(org.apache.tika.sax.BasicContentHandlerFactory.1.$SwitchMap$org$apache$tika$sax$BasicContentHandlerFactory$HANDLER_TYPE[this.type.ordinal()]) {
            case 1: {
                return new ToTextContentHandler();
            }
            case 2: {
                return new ToHTMLContentHandler();
            }
            case 3: {
                return new ToXMLContentHandler();
            }
            default: {
                return new ToTextContentHandler();
            }
        }
    }

    @Override  // org.apache.tika.sax.ContentHandlerFactory
    public ContentHandler getNewContentHandler() {
        HANDLER_TYPE basicContentHandlerFactory$HANDLER_TYPE0 = this.type;
        if(basicContentHandlerFactory$HANDLER_TYPE0 == HANDLER_TYPE.BODY) {
            return new BodyContentHandler(new WriteOutContentHandler(new ToTextContentHandler(), this.writeLimit, this.throwOnWriteLimitReached, this.parseContext));
        }
        if(basicContentHandlerFactory$HANDLER_TYPE0 == HANDLER_TYPE.IGNORE) {
            return new DefaultHandler();
        }
        ContentHandler contentHandler0 = this.getFormatHandler();
        return this.writeLimit < 0 ? contentHandler0 : new WriteOutContentHandler(contentHandler0, this.writeLimit, this.throwOnWriteLimitReached, this.parseContext);
    }

    @Override  // org.apache.tika.sax.ContentHandlerFactory
    public ContentHandler getNewContentHandler(OutputStream outputStream0, Charset charset0) {
        HANDLER_TYPE basicContentHandlerFactory$HANDLER_TYPE0 = this.type;
        if(basicContentHandlerFactory$HANDLER_TYPE0 == HANDLER_TYPE.IGNORE) {
            return new DefaultHandler();
        }
        try {
            if(this.writeLimit > -1) {
                switch(basicContentHandlerFactory$HANDLER_TYPE0) {
                    case 1: {
                        return new WriteOutContentHandler(new ToTextContentHandler(outputStream0, charset0.name()), this.writeLimit);
                    }
                    case 2: {
                        return new WriteOutContentHandler(new ToHTMLContentHandler(outputStream0, charset0.name()), this.writeLimit);
                    }
                    case 3: {
                        return new WriteOutContentHandler(new ToXMLContentHandler(outputStream0, charset0.name()), this.writeLimit);
                    }
                    case 4: {
                        return new WriteOutContentHandler(new BodyContentHandler(new OutputStreamWriter(outputStream0, charset0)), this.writeLimit);
                    }
                    default: {
                        return new WriteOutContentHandler(new ToTextContentHandler(outputStream0, charset0.name()), this.writeLimit);
                    }
                }
            }
            switch(basicContentHandlerFactory$HANDLER_TYPE0) {
                case 1: {
                    return new ToTextContentHandler(outputStream0, charset0.name());
                }
                case 2: {
                    return new ToHTMLContentHandler(outputStream0, charset0.name());
                }
                case 3: {
                    return new ToXMLContentHandler(outputStream0, charset0.name());
                }
                case 4: {
                    return new BodyContentHandler(new OutputStreamWriter(outputStream0, charset0));
                }
                default: {
                    return new ToTextContentHandler(outputStream0, charset0.name());
                }
            }
        }
        catch(UnsupportedEncodingException unused_ex) {
            throw new RuntimeException("couldn\'t find charset for name: " + charset0);
        }
    }

    public HANDLER_TYPE getType() {
        return this.type;
    }

    @Override  // org.apache.tika.sax.WriteLimiter
    public int getWriteLimit() {
        return this.writeLimit;
    }

    @Override  // org.apache.tika.sax.WriteLimiter
    public boolean isThrowOnWriteLimitReached() {
        return this.throwOnWriteLimitReached;
    }

    public static HANDLER_TYPE parseHandlerType(String s, HANDLER_TYPE basicContentHandlerFactory$HANDLER_TYPE0) {
        if(s != null) {
            String s1 = s.toLowerCase(Locale.ROOT);
            s1.getClass();
            switch(s1) {
                case "body": {
                    return HANDLER_TYPE.BODY;
                }
                case "html": {
                    return HANDLER_TYPE.HTML;
                }
                case "ignore": {
                    return HANDLER_TYPE.IGNORE;
                }
                case "text": {
                    return HANDLER_TYPE.TEXT;
                }
                case "txt": {
                    return HANDLER_TYPE.TEXT;
                }
                case "xml": {
                    return HANDLER_TYPE.XML;
                }
                default: {
                    return basicContentHandlerFactory$HANDLER_TYPE0;
                }
            }
        }
        return basicContentHandlerFactory$HANDLER_TYPE0;
    }
}

