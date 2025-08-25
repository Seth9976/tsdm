package org.apache.tika.sax;

import java.io.StringWriter;
import java.io.Writer;
import org.apache.tika.exception.WriteLimitReachedException;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.ParseRecord;
import org.xml.sax.ContentHandler;

public class WriteOutContentHandler extends ContentHandlerDecorator {
    private ParseContext parseContext;
    private boolean throwOnWriteLimitReached;
    private int writeCount;
    private final int writeLimit;
    private boolean writeLimitReached;

    public WriteOutContentHandler() {
        this(100000);
    }

    public WriteOutContentHandler(int v) {
        this(new StringWriter(), v);
    }

    public WriteOutContentHandler(Writer writer0) {
        this(writer0, -1);
    }

    public WriteOutContentHandler(Writer writer0, int v) {
        this(new ToTextContentHandler(writer0), v);
    }

    public WriteOutContentHandler(ContentHandler contentHandler0, int v) {
        super(contentHandler0);
        this.writeCount = 0;
        this.throwOnWriteLimitReached = true;
        this.parseContext = null;
        this.writeLimit = v;
    }

    public WriteOutContentHandler(ContentHandler contentHandler0, int v, boolean z, ParseContext parseContext0) {
        super(contentHandler0);
        this.writeCount = 0;
        this.writeLimit = v;
        this.throwOnWriteLimitReached = z;
        this.parseContext = parseContext0;
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void characters(char[] arr_c, int v, int v1) {
        if(this.writeLimitReached) {
            return;
        }
        int v2 = this.writeLimit;
        if(v2 != -1) {
            int v3 = this.writeCount;
            if(v3 + v1 > v2) {
                super.characters(arr_c, v, v2 - v3);
                this.handleWriteLimitReached();
                return;
            }
        }
        super.characters(arr_c, v, v1);
        this.writeCount += v1;
    }

    private void handleWriteLimitReached() {
        this.writeLimitReached = true;
        this.writeCount = this.writeLimit;
        if(this.throwOnWriteLimitReached) {
            throw new WriteLimitReachedException(this.writeLimit);
        }
        ParseRecord parseRecord0 = (ParseRecord)this.parseContext.get(ParseRecord.class);
        if(parseRecord0 != null) {
            parseRecord0.setWriteLimitReached(true);
        }
    }

    @Override  // org.apache.tika.sax.ContentHandlerDecorator
    public void ignorableWhitespace(char[] arr_c, int v, int v1) {
        if(this.writeLimitReached) {
            return;
        }
        int v2 = this.writeLimit;
        if(v2 != -1) {
            int v3 = this.writeCount;
            if(v3 + v1 > v2) {
                super.ignorableWhitespace(arr_c, v, v2 - v3);
                this.handleWriteLimitReached();
                return;
            }
        }
        super.ignorableWhitespace(arr_c, v, v1);
        this.writeCount += v1;
    }
}

