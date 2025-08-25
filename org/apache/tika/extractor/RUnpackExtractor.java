package org.apache.tika.extractor;

import d3.a;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import org.apache.tika.exception.CorruptedFileException;
import org.apache.tika.exception.EncryptedDocumentException;
import org.apache.tika.exception.TikaException;
import org.apache.tika.io.BoundedInputStream;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.sax.BodyContentHandler;
import org.apache.tika.sax.EmbeddedContentHandler;
import org.xml.sax.ContentHandler;
import org.xml.sax.helpers.AttributesImpl;
import q3.b;
import q3.d;

public class RUnpackExtractor extends ParsingEmbeddedDocumentExtractor {
    private static final File ABSTRACT_PATH;
    private static final b LOGGER;
    private long bytesExtracted;
    private EmbeddedBytesSelector embeddedBytesSelector;
    private final long maxEmbeddedBytesForExtraction;

    static {
        RUnpackExtractor.LOGGER = d.b(ParsingEmbeddedDocumentExtractor.class);
        RUnpackExtractor.ABSTRACT_PATH = new File("");
    }

    public RUnpackExtractor(ParseContext parseContext0, long v) {
        super(parseContext0);
        this.embeddedBytesSelector = EmbeddedBytesSelector.ACCEPT_ALL;
        this.bytesExtracted = 0L;
        this.maxEmbeddedBytesForExtraction = v;
    }

    public EmbeddedBytesSelector getEmbeddedBytesSelector() {
        return this.embeddedBytesSelector;
    }

    private void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0) {
        this.getDelegatingParser().parse(inputStream0, new EmbeddedContentHandler(new BodyContentHandler(contentHandler0)), metadata0, this.context);
    }

    @Override  // org.apache.tika.extractor.ParsingEmbeddedDocumentExtractor
    public void parseEmbedded(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, boolean z) {
        if(z) {
            AttributesImpl attributesImpl0 = new AttributesImpl();
            attributesImpl0.addAttribute("", "class", "class", "CDATA", "package-entry");
            contentHandler0.startElement("http://www.w3.org/1999/xhtml", "div", "div", attributesImpl0);
        }
        String s = metadata0.get("resourceName");
        if(this.isWriteFileNameToContent() && s != null && s.length() > 0 && z) {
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
            if(((EmbeddedDocumentBytesHandler)this.context.get(EmbeddedDocumentBytesHandler.class)) == null) {
                this.parse(tikaInputStream0, contentHandler0, metadata0);
            }
            else {
                this.parseWithBytes(tikaInputStream0, contentHandler0, metadata0);
            }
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

    private void parseWithBytes(TikaInputStream tikaInputStream0, ContentHandler contentHandler0, Metadata metadata0) {
        Path path0 = tikaInputStream0.getPath();
        try {
            this.parse(new a(tikaInputStream0), contentHandler0, metadata0);  // 初始化器: Ld3/c;-><init>(Ljava/io/InputStream;)V
        }
        finally {
            this.storeEmbeddedBytes(path0, metadata0);
        }
    }

    public void setEmbeddedBytesSelector(EmbeddedBytesSelector embeddedBytesSelector0) {
        this.embeddedBytesSelector = embeddedBytesSelector0;
    }

    private void storeEmbeddedBytes(Path path0, Metadata metadata0) {
        if(this.embeddedBytesSelector.select(metadata0)) {
            EmbeddedDocumentBytesHandler embeddedDocumentBytesHandler0 = (EmbeddedDocumentBytesHandler)this.context.get(EmbeddedDocumentBytesHandler.class);
            int v = (int)metadata0.getInt(TikaCoreProperties.EMBEDDED_ID);
            try(InputStream inputStream0 = Files.newInputStream(path0, new OpenOption[0])) {
                long v1 = this.bytesExtracted;
                long v2 = this.maxEmbeddedBytesForExtraction;
                if(v1 >= v2) {
                    throw new IOException("Bytes extracted (" + this.bytesExtracted + ") >= max allowed (" + this.maxEmbeddedBytesForExtraction + ")");
                }
                try(BoundedInputStream boundedInputStream0 = new BoundedInputStream(v2 - v1, inputStream0)) {
                    embeddedDocumentBytesHandler0.add(v, metadata0, boundedInputStream0);
                    this.bytesExtracted += boundedInputStream0.getPos();
                    if(boundedInputStream0.hasHitBound()) {
                        throw new IOException("Bytes extracted (" + this.bytesExtracted + ") >= max allowed (" + this.maxEmbeddedBytesForExtraction + "). Truncated bytes");
                    }
                    if(inputStream0 != null) {
                    }
                }
            }
            catch(IOException iOException0) {
                RUnpackExtractor.LOGGER.i("problem writing out embedded bytes", iOException0);
            }
        }
        else {
            b b0 = RUnpackExtractor.LOGGER;
            if(b0.f()) {
                b0.m("skipping embedded bytes {} <-> {}", metadata0.get("Content-Type"), metadata0.get(TikaCoreProperties.EMBEDDED_RESOURCE_TYPE));
            }
        }
    }
}

