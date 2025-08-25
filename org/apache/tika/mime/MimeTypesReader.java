package org.apache.tika.mime;

import d3.h;
import java.io.InputStream;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.transform.TransformerException;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.sax.SAXResult;
import org.apache.tika.exception.TikaException;
import org.apache.tika.utils.XMLReaderUtils;
import org.w3c.dom.Document;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.helpers.DefaultHandler;
import q3.b;
import q3.d;

public class MimeTypesReader extends DefaultHandler implements MimeTypesReaderMetKeys {
    class ClauseRecord {
        private Clause clause;
        private final ClauseRecord parent;
        private List subclauses;

        public ClauseRecord(Clause clause0) {
            this.subclauses = null;
            this.parent = mimeTypesReader0.current;
            this.clause = clause0;
        }

        public List getClauses() {
            return this.subclauses;
        }

        public void stop() {
            Clause clause0 = this.clause;
            if(clause0 instanceof MinShouldMatchVal) {
                this.clause = new MinShouldMatchClause(((MinShouldMatchVal)clause0).getVal(), this.subclauses);
            }
            else {
                List list0 = this.subclauses;
                if(list0 != null) {
                    Clause clause1 = list0.size() == 1 ? ((Clause)this.subclauses.get(0)) : new OrClause(this.subclauses);
                    this.clause = new AndClause(new Clause[]{this.clause, clause1});
                }
            }
            ClauseRecord mimeTypesReader$ClauseRecord0 = this.parent;
            List list1 = mimeTypesReader$ClauseRecord0.subclauses;
            if(list1 == null) {
                mimeTypesReader$ClauseRecord0.subclauses = Collections.singletonList(this.clause);
            }
            else {
                if(list1.size() == 1) {
                    this.parent.subclauses = new ArrayList(this.parent.subclauses);
                }
                this.parent.subclauses.add(this.clause);
            }
            MimeTypesReader.this.current = MimeTypesReader.this.current.parent;
        }
    }

    static class MinShouldMatchVal implements Clause {
        private final int val;

        public MinShouldMatchVal(int v) {
            this.val = v;
        }

        @Override  // org.apache.tika.mime.Clause
        public boolean eval(byte[] arr_b) {
            throw new IllegalStateException("This should never be used on this placeholder class");
        }

        public int getVal() {
            return this.val;
        }

        @Override  // org.apache.tika.mime.Clause
        public int size() {
            return 0;
        }
    }

    static b LOG;
    private static int POOL_SIZE;
    private static final ReentrantReadWriteLock READ_WRITE_LOCK;
    private static ArrayBlockingQueue SAX_PARSERS;
    protected StringBuilder characters;
    private ClauseRecord current;
    protected int priority;
    protected MimeType type;
    protected final MimeTypes types;

    static {
        MimeTypesReader.READ_WRITE_LOCK = new ReentrantReadWriteLock();
        MimeTypesReader.POOL_SIZE = 10;
        MimeTypesReader.SAX_PARSERS = new ArrayBlockingQueue(10);
        MimeTypesReader.LOG = d.b(MimeTypesReader.class);
        try {
            MimeTypesReader.setPoolSize(10);
        }
        catch(TikaException tikaException0) {
            throw new RuntimeException("problem initializing SAXParser pool", tikaException0);
        }
    }

    public MimeTypesReader(MimeTypes mimeTypes0) {
        this.type = null;
        this.characters = null;
        this.current = new ClauseRecord(this, null);
        this.types = mimeTypes0;
    }

    private static SAXParser acquireSAXParser() {
        SAXParser sAXParser0;
        try {
            while(true) {
            label_1:
                MimeTypesReader.READ_WRITE_LOCK.readLock().lock();
                sAXParser0 = (SAXParser)MimeTypesReader.SAX_PARSERS.poll(10L, TimeUnit.MILLISECONDS);
                break;
            }
        }
        catch(InterruptedException interruptedException0) {
            throw new TikaException("interrupted while waiting for SAXParser", interruptedException0);
        }
        finally {
            MimeTypesReader.READ_WRITE_LOCK.readLock().unlock();
        }
        if(sAXParser0 == null) {
            goto label_1;
        }
        return sAXParser0;
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void characters(char[] arr_c, int v, int v1) {
        StringBuilder stringBuilder0 = this.characters;
        if(stringBuilder0 != null) {
            stringBuilder0.append(arr_c, v, v1);
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void endElement(String s, String s1, String s2) {
        if(this.type != null) {
            if("mime-type".equals(s2)) {
                this.type = null;
                return;
            }
            if("_comment".equals(s2)) {
                this.type.setDescription(this.characters.toString().trim());
                this.characters = null;
                return;
            }
            if("acronym".equals(s2)) {
                this.type.setAcronym(this.characters.toString().trim());
                this.characters = null;
                return;
            }
            if("tika:uti".equals(s2)) {
                this.type.setUniformTypeIdentifier(this.characters.toString().trim());
                this.characters = null;
                return;
            }
            if("tika:link".equals(s2)) {
                try {
                    this.type.addLink(new URI(this.characters.toString().trim()));
                    this.characters = null;
                    return;
                }
                catch(URISyntaxException uRISyntaxException0) {
                    throw new IllegalArgumentException("unable to parse link: " + this.characters, uRISyntaxException0);
                }
            }
            if("match".equals(s2)) {
                this.current.stop();
                return;
            }
            if("magic".equals(s2)) {
                for(Object object0: this.current.getClauses()) {
                    this.type.addMagic(new Magic(this.type, this.priority, ((Clause)object0)));
                }
                this.current = null;
            }
        }
    }

    public void handleGlobError(MimeType mimeType0, String s, MimeTypeException mimeTypeException0, String s1, Attributes attributes0) {
        throw new SAXException(mimeTypeException0);
    }

    public void handleMimeError(String s, MimeTypeException mimeTypeException0, String s1, Attributes attributes0) {
        throw new SAXException(mimeTypeException0);
    }

    private static SAXParser newSAXParser() {
        SAXParserFactory sAXParserFactory0 = SAXParserFactory.newInstance();
        sAXParserFactory0.setNamespaceAware(false);
        try {
            sAXParserFactory0.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
        }
        catch(ParserConfigurationException | SAXException unused_ex) {
            MimeTypesReader.LOG.t("can\'t set secure processing feature on: " + sAXParserFactory0.getClass() + ". User assumes responsibility for consequences.");
        }
        try {
            return sAXParserFactory0.newSAXParser();
        }
        catch(ParserConfigurationException | SAXException exception0) {
            throw new TikaException("Can\'t create new sax parser", exception0);
        }
    }

    public void read(InputStream inputStream0) {
        SAXParser sAXParser0;
        try {
            try {
                sAXParser0 = null;
                sAXParser0 = MimeTypesReader.acquireSAXParser();
                sAXParser0.parse(inputStream0, this);
            }
            catch(TikaException tikaException0) {
                throw new MimeTypeException("Unable to create an XML parser", tikaException0);
            }
            catch(SAXException sAXException0) {
                throw new MimeTypeException("Invalid type configuration", sAXException0);
            }
        }
        catch(Throwable throwable0) {
            if(sAXParser0 != null) {
                MimeTypesReader.releaseParser(sAXParser0);
            }
            throw throwable0;
        }
        MimeTypesReader.releaseParser(sAXParser0);
    }

    public void read(Document document0) {
        try {
            XMLReaderUtils.getTransformer().transform(new DOMSource(document0), new SAXResult(this));
        }
        catch(TransformerException | TikaException transformerException0) {
            throw new MimeTypeException("Failed to parse type registry", transformerException0);
        }
    }

    private static void releaseParser(SAXParser sAXParser0) {
        try {
            sAXParser0.reset();
        }
        catch(UnsupportedOperationException unused_ex) {
        }
        try {
            MimeTypesReader.READ_WRITE_LOCK.readLock().lock();
            MimeTypesReader.SAX_PARSERS.offer(sAXParser0);
        }
        finally {
            MimeTypesReader.READ_WRITE_LOCK.readLock().unlock();
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public InputSource resolveEntity(String s, String s1) {
        return new InputSource(new h(new byte[0]));
    }

    public static void setPoolSize(int v) {
        try {
            MimeTypesReader.READ_WRITE_LOCK.writeLock().lock();
            MimeTypesReader.SAX_PARSERS = new ArrayBlockingQueue(v);
            for(int v2 = 0; v2 < v; ++v2) {
                MimeTypesReader.SAX_PARSERS.offer(MimeTypesReader.newSAXParser());
            }
            MimeTypesReader.POOL_SIZE = v;
        }
        finally {
            MimeTypesReader.READ_WRITE_LOCK.writeLock().unlock();
        }
    }

    @Override  // org.xml.sax.helpers.DefaultHandler
    public void startElement(String s, String s1, String s2, Attributes attributes0) {
        if(this.type != null) {
            if("alias".equals(s2)) {
                String s4 = attributes0.getValue("type");
                MimeType mimeType1 = this.type;
                MediaType mediaType0 = MediaType.parse(s4);
                this.types.addAlias(mimeType1, mediaType0);
                return;
            }
            if("sub-class-of".equals(s2)) {
                String s5 = attributes0.getValue("type");
                MimeType mimeType2 = this.type;
                MediaType mediaType1 = MediaType.parse(s5);
                this.types.setSuperType(mimeType2, mediaType1);
                return;
            }
            if("acronym".equals(s2) || "_comment".equals(s2) || "tika:link".equals(s2) || "tika:uti".equals(s2)) {
                this.characters = new StringBuilder();
                return;
            }
            if("glob".equals(s2)) {
                String s6 = attributes0.getValue("pattern");
                String s7 = attributes0.getValue("isregex");
                if(s6 != null) {
                    try {
                        this.types.addPattern(this.type, s6, Boolean.parseBoolean(s7));
                    }
                    catch(MimeTypeException mimeTypeException1) {
                        this.handleGlobError(this.type, s6, mimeTypeException1, s2, attributes0);
                    }
                }
            }
            else {
                if("root-XML".equals(s2)) {
                    String s8 = attributes0.getValue("namespaceURI");
                    String s9 = attributes0.getValue("localName");
                    this.type.addRootXML(s8, s9);
                    return;
                }
                if("match".equals(s2)) {
                    if(attributes0.getValue("minShouldMatch") != null) {
                        this.current = new ClauseRecord(this, new MinShouldMatchVal(Integer.parseInt(attributes0.getValue("minShouldMatch"))));
                        return;
                    }
                    String s10 = attributes0.getValue("type");
                    String s11 = attributes0.getValue("offset");
                    String s12 = attributes0.getValue("value");
                    String s13 = attributes0.getValue("mask");
                    if(s10 == null) {
                        s10 = "string";
                    }
                    this.current = new ClauseRecord(this, new MagicMatch(this.type.getType(), s10, s11, s12, s13));
                    return;
                }
                if("magic".equals(s2)) {
                    String s14 = attributes0.getValue("priority");
                    this.priority = s14 == null || s14.length() <= 0 ? 50 : Integer.parseInt(s14);
                    this.current = new ClauseRecord(this, null);
                }
            }
        }
        else if("mime-type".equals(s2)) {
            String s3 = attributes0.getValue("type");
            boolean z = "true".equals(attributes0.getValue("interpreted"));
            try {
                MimeType mimeType0 = this.types.forName(s3);
                this.type = mimeType0;
                mimeType0.setInterpreted(z);
            }
            catch(MimeTypeException mimeTypeException0) {
                this.handleMimeError(s3, mimeTypeException0, s2, attributes0);
            }
        }
    }
}

