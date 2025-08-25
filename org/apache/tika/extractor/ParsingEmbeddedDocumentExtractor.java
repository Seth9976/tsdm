package org.apache.tika.extractor;

import d3.a;
import java.io.File;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import org.apache.tika.exception.CorruptedFileException;
import org.apache.tika.exception.EncryptedDocumentException;
import org.apache.tika.exception.TikaException;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.DelegatingParser;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.ParseRecord;
import org.apache.tika.parser.Parser;
import org.apache.tika.sax.BodyContentHandler;
import org.apache.tika.sax.EmbeddedContentHandler;
import org.xml.sax.ContentHandler;
import org.xml.sax.helpers.AttributesImpl;

public class ParsingEmbeddedDocumentExtractor implements EmbeddedDocumentExtractor {
    private static final File ABSTRACT_PATH;
    private static final Parser DELEGATING_PARSER;
    protected final ParseContext context;
    private boolean writeFileNameToContent;

    static {
        ParsingEmbeddedDocumentExtractor.ABSTRACT_PATH = new File("");
        ParsingEmbeddedDocumentExtractor.DELEGATING_PARSER = new DelegatingParser();
    }

    public ParsingEmbeddedDocumentExtractor(ParseContext parseContext0) {
        this.writeFileNameToContent = true;
        this.context = parseContext0;
    }

    public Parser getDelegatingParser() {
        return ParsingEmbeddedDocumentExtractor.DELEGATING_PARSER;
    }

    public boolean isWriteFileNameToContent() {
        return this.writeFileNameToContent;
    }

    @Override  // org.apache.tika.extractor.EmbeddedDocumentExtractor
    public void parseEmbedded(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, boolean z) {
        if(z) {
            AttributesImpl attributesImpl0 = new AttributesImpl();
            attributesImpl0.addAttribute("", "class", "class", "CDATA", "package-entry");
            contentHandler0.startElement("http://www.w3.org/1999/xhtml", "div", "div", attributesImpl0);
        }
        String s = metadata0.get("resourceName");
        if(this.writeFileNameToContent && s != null && s.length() > 0 && z) {
            contentHandler0.startElement("http://www.w3.org/1999/xhtml", "h1", "h1", new AttributesImpl());
            char[] arr_c = s.toCharArray();
            contentHandler0.characters(arr_c, 0, arr_c.length);
            contentHandler0.endElement("http://www.w3.org/1999/xhtml", "h1", "h1");
        }
        try(TemporaryResources temporaryResources0 = new TemporaryResources()) {
            TikaInputStream tikaInputStream0 = TikaInputStream.get(new a(inputStream0), temporaryResources0, metadata0);  // 初始化器: Ld3/c;-><init>(Ljava/io/InputStream;)V
            if(inputStream0 instanceof TikaInputStream) {
                Object object0 = ((TikaInputStream)inputStream0).getOpenContainer();
                if(object0 != null) {
                    tikaInputStream0.setOpenContainer(object0);
                }
            }
            EmbeddedContentHandler embeddedContentHandler0 = new EmbeddedContentHandler(new BodyContentHandler(contentHandler0));
            ParsingEmbeddedDocumentExtractor.DELEGATING_PARSER.parse(tikaInputStream0, embeddedContentHandler0, metadata0, this.context);
        }
        catch(EncryptedDocumentException encryptedDocumentException0) {
            this.recordException(encryptedDocumentException0, this.context);
        }
        catch(CorruptedFileException corruptedFileException0) {
            throw new IOException(corruptedFileException0);
        }
        catch(TikaException tikaException0) {
            this.recordException(tikaException0, this.context);
        }
        if(z) {
            contentHandler0.endElement("http://www.w3.org/1999/xhtml", "div", "div");
        }
    }

    public void recordException(Exception exception0, ParseContext parseContext0) {
        ParseRecord parseRecord0 = (ParseRecord)parseContext0.get(ParseRecord.class);
        if(parseRecord0 == null) {
            return;
        }
        parseRecord0.addException(exception0);
    }

    public void setWriteFileNameToContent(boolean z) {
        this.writeFileNameToContent = z;
    }

    @Override  // org.apache.tika.extractor.EmbeddedDocumentExtractor
    public boolean shouldParseEmbedded(Metadata metadata0) {
        DocumentSelector documentSelector0 = (DocumentSelector)this.context.get(DocumentSelector.class);
        if(documentSelector0 != null) {
            return documentSelector0.select(metadata0);
        }
        FilenameFilter filenameFilter0 = (FilenameFilter)this.context.get(FilenameFilter.class);
        if(filenameFilter0 != null) {
            String s = metadata0.get("resourceName");
            return s == null ? true : filenameFilter0.accept(ParsingEmbeddedDocumentExtractor.ABSTRACT_PATH, s);
        }
        return true;
    }
}

