package org.apache.tika.parser;

import java.io.InputStream;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.xml.sax.ContentHandler;

public class DigestingParser extends ParserDecorator {
    public interface Digester {
        void digest(InputStream arg1, Metadata arg2, ParseContext arg3);
    }

    public interface DigesterFactory {
        Digester build();

        boolean isSkipContainerDocument();

        void setSkipContainerDocument(boolean arg1);
    }

    public interface Encoder {
        String encode(byte[] arg1);
    }

    private final Digester digester;
    private final boolean skipContainerDocument;

    public DigestingParser(Parser parser0, Digester digestingParser$Digester0, boolean z) {
        super(parser0);
        this.digester = digestingParser$Digester0;
        this.skipContainerDocument = z;
    }

    @Override  // org.apache.tika.parser.ParserDecorator
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        TemporaryResources temporaryResources0 = new TemporaryResources();
        TikaInputStream tikaInputStream0 = TikaInputStream.get(inputStream0, temporaryResources0, metadata0);
        try {
            if(this.shouldDigest(metadata0)) {
                this.digester.digest(tikaInputStream0, metadata0, parseContext0);
            }
            super.parse(tikaInputStream0, contentHandler0, metadata0, parseContext0);
        }
        finally {
            temporaryResources0.dispose();
        }
    }

    private boolean shouldDigest(Metadata metadata0) {
        if(this.digester == null) {
            return false;
        }
        if(!this.skipContainerDocument) {
            return true;
        }
        Integer integer0 = metadata0.getInt(TikaCoreProperties.EMBEDDED_DEPTH);
        return integer0 != null && ((int)integer0) != 0;
    }
}

