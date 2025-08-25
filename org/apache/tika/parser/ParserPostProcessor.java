package org.apache.tika.parser;

import java.io.InputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.sax.BodyContentHandler;
import org.apache.tika.sax.TeeContentHandler;
import org.apache.tika.utils.RegexUtils;
import org.xml.sax.ContentHandler;

public class ParserPostProcessor extends ParserDecorator {
    public ParserPostProcessor(Parser parser0) {
        super(parser0);
    }

    @Override  // org.apache.tika.parser.ParserDecorator
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        super.parse(inputStream0, new TeeContentHandler(new ContentHandler[]{contentHandler0, new BodyContentHandler()}), metadata0, parseContext0);
        metadata0.set("fulltext", "org.xml.sax.helpers.DefaultHandler@594d09c9");
        metadata0.set("summary", "org.xml.sax.helpers.DefaultHandler@594d09c9");
        for(Object object0: RegexUtils.extractLinks("org.xml.sax.helpers.DefaultHandler@594d09c9")) {
            metadata0.add("outlinks", ((String)object0));
        }
    }
}

