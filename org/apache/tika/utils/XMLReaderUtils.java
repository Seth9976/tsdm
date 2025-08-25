package org.apache.tika.utils;

import java.io.InputStream;
import java.io.Reader;
import java.io.Serializable;
import java.io.StringReader;
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParser;
import javax.xml.parsers.SAXParserFactory;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLResolver;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.TransformerFactoryConfigurationError;
import org.apache.tika.exception.TikaException;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.sax.OfflineContentHandler;
import org.w3c.dom.Document;
import org.xml.sax.Attributes;
import org.xml.sax.ContentHandler;
import org.xml.sax.DTDHandler;
import org.xml.sax.EntityResolver;
import org.xml.sax.ErrorHandler;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.SAXParseException;
import org.xml.sax.XMLReader;
import org.xml.sax.helpers.DefaultHandler;
import q3.b;
import q3.d;

public class XMLReaderUtils implements Serializable {
    static class BuiltInPoolSAXParser extends PoolSAXParser {
        public BuiltInPoolSAXParser(int v, SAXParser sAXParser0) {
            super(v, sAXParser0);
        }

        @Override  // org.apache.tika.utils.XMLReaderUtils$PoolSAXParser
        public void reset() {
            this.saxParser.reset();
            try {
                XMLReaderUtils.clearReader(this.saxParser.getXMLReader());
            }
            catch(SAXException unused_ex) {
            }
        }
    }

    static class PoolDOMBuilder {
        private final DocumentBuilder documentBuilder;
        private final int poolGeneration;

        public PoolDOMBuilder(int v, DocumentBuilder documentBuilder0) {
            this.poolGeneration = v;
            this.documentBuilder = documentBuilder0;
        }

        public DocumentBuilder getDocumentBuilder() {
            return this.documentBuilder;
        }

        public int getPoolGeneration() {
            return this.poolGeneration;
        }

        public void reset() {
            this.documentBuilder.reset();
            EntityResolver entityResolver0 = XMLReaderUtils.IGNORING_SAX_ENTITY_RESOLVER;
            this.documentBuilder.setEntityResolver(entityResolver0);
            this.documentBuilder.setErrorHandler(null);
        }
    }

    static abstract class PoolSAXParser {
        final int poolGeneration;
        final SAXParser saxParser;

        public PoolSAXParser(int v, SAXParser sAXParser0) {
            this.poolGeneration = v;
            this.saxParser = sAXParser0;
        }

        public int getGeneration() {
            return this.poolGeneration;
        }

        public SAXParser getSAXParser() {
            return this.saxParser;
        }

        public abstract void reset();
    }

    static class UnrecognizedPoolSAXParser extends PoolSAXParser {
        public UnrecognizedPoolSAXParser(int v, SAXParser sAXParser0) {
            super(v, sAXParser0);
        }

        @Override  // org.apache.tika.utils.XMLReaderUtils$PoolSAXParser
        public void reset() {
            try {
                this.saxParser.reset();
            }
            catch(UnsupportedOperationException unused_ex) {
            }
            try {
                XMLReaderUtils.clearReader(this.saxParser.getXMLReader());
            }
            catch(SAXException unused_ex) {
            }
            XMLReaderUtils.trySetXercesSecurityManager(this.saxParser);
        }
    }

    static class Xerces2PoolSAXParser extends PoolSAXParser {
        public Xerces2PoolSAXParser(int v, SAXParser sAXParser0) {
            super(v, sAXParser0);
        }

        @Override  // org.apache.tika.utils.XMLReaderUtils$PoolSAXParser
        public void reset() {
            try {
                Object object0 = this.saxParser.getProperty("http://apache.org/xml/properties/security-manager");
                this.saxParser.reset();
                this.saxParser.setProperty("http://apache.org/xml/properties/security-manager", object0);
            }
            catch(SAXException sAXException0) {
                XMLReaderUtils.LOG.i("problem resetting sax parser", sAXException0);
            }
            try {
                XMLReaderUtils.clearReader(this.saxParser.getXMLReader());
            }
            catch(SAXException unused_ex) {
            }
        }
    }

    static class XercesPoolSAXParser extends PoolSAXParser {
        public XercesPoolSAXParser(int v, SAXParser sAXParser0) {
            super(v, sAXParser0);
        }

        @Override  // org.apache.tika.utils.XMLReaderUtils$PoolSAXParser
        public void reset() {
            try {
                XMLReaderUtils.clearReader(this.saxParser.getXMLReader());
            }
            catch(SAXException unused_ex) {
            }
        }
    }

    public static final int DEFAULT_MAX_ENTITY_EXPANSIONS = 20;
    public static final int DEFAULT_POOL_SIZE = 10;
    private static ArrayBlockingQueue DOM_BUILDERS = null;
    private static final ReentrantReadWriteLock DOM_POOL_LOCK = null;
    private static final AtomicBoolean HAS_WARNED_STAX = null;
    private static final ContentHandler IGNORING_CONTENT_HANDLER = null;
    private static final DTDHandler IGNORING_DTD_HANDLER = null;
    private static final ErrorHandler IGNORING_ERROR_HANDLER = null;
    private static final EntityResolver IGNORING_SAX_ENTITY_RESOLVER = null;
    private static final XMLResolver IGNORING_STAX_ENTITY_RESOLVER = null;
    private static final String JAXP_ENTITY_EXPANSION_LIMIT_KEY = "jdk.xml.entityExpansionLimit";
    private static long LAST_LOG = 0L;
    private static final b LOG = null;
    private static volatile int MAX_ENTITY_EXPANSIONS = 0;
    private static final AtomicInteger POOL_GENERATION = null;
    private static int POOL_SIZE = 0;
    private static ArrayBlockingQueue SAX_PARSERS = null;
    private static final ReentrantReadWriteLock SAX_POOL_LOCK = null;
    private static final String XERCES_SECURITY_MANAGER = "org.apache.xerces.util.SecurityManager";
    private static final String XERCES_SECURITY_MANAGER_PROPERTY = "http://apache.org/xml/properties/security-manager";
    private static final long serialVersionUID = 0x54CCB32EF03A56D2L;

    static {
        XMLReaderUtils.LOG = d.b(XMLReaderUtils.class);
        XMLReaderUtils.HAS_WARNED_STAX = new AtomicBoolean(false);
        XMLReaderUtils.IGNORING_CONTENT_HANDLER = new DefaultHandler();
        XMLReaderUtils.IGNORING_DTD_HANDLER = new DTDHandler() {
            @Override  // org.xml.sax.DTDHandler
            public void notationDecl(String s, String s1, String s2) {
            }

            @Override  // org.xml.sax.DTDHandler
            public void unparsedEntityDecl(String s, String s1, String s2, String s3) {
            }
        };
        XMLReaderUtils.IGNORING_ERROR_HANDLER = new ErrorHandler() {
            @Override  // org.xml.sax.ErrorHandler
            public void error(SAXParseException sAXParseException0) {
            }

            @Override  // org.xml.sax.ErrorHandler
            public void fatalError(SAXParseException sAXParseException0) {
            }

            @Override  // org.xml.sax.ErrorHandler
            public void warning(SAXParseException sAXParseException0) {
            }
        };
        XMLReaderUtils.SAX_POOL_LOCK = new ReentrantReadWriteLock();
        XMLReaderUtils.DOM_POOL_LOCK = new ReentrantReadWriteLock();
        XMLReaderUtils.POOL_GENERATION = new AtomicInteger();
        XMLReaderUtils.IGNORING_SAX_ENTITY_RESOLVER = (String s, String s1) -> new InputSource(new StringReader(""));
        XMLReaderUtils.IGNORING_STAX_ENTITY_RESOLVER = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        XMLReaderUtils.POOL_SIZE = 10;
        XMLReaderUtils.LAST_LOG = -1L;
        XMLReaderUtils.MAX_ENTITY_EXPANSIONS = XMLReaderUtils.determineMaxEntityExpansions();
        XMLReaderUtils.SAX_PARSERS = new ArrayBlockingQueue(10);
        XMLReaderUtils.DOM_BUILDERS = new ArrayBlockingQueue(10);
        try {
            XMLReaderUtils.setPoolSize(10);
        }
        catch(TikaException tikaException0) {
            throw new RuntimeException("problem initializing SAXParser and DOMBuilder pools", tikaException0);
        }
    }

    private static PoolDOMBuilder acquireDOMBuilder() {
        PoolDOMBuilder xMLReaderUtils$PoolDOMBuilder0;
        ReentrantReadWriteLock reentrantReadWriteLock0 = XMLReaderUtils.DOM_POOL_LOCK;
        reentrantReadWriteLock0.readLock().lock();
        try {
            xMLReaderUtils$PoolDOMBuilder0 = (PoolDOMBuilder)XMLReaderUtils.DOM_BUILDERS.poll();
        }
        catch(Throwable throwable0) {
            XMLReaderUtils.DOM_POOL_LOCK.readLock().unlock();
            throw throwable0;
        }
        reentrantReadWriteLock0.readLock().unlock();
        if(xMLReaderUtils$PoolDOMBuilder0 == null) {
            XMLReaderUtils.LOG.t("Contention waiting for a DOMBuilder. Consider increasing the XMLReaderUtils.POOL_SIZE");
        }
        return xMLReaderUtils$PoolDOMBuilder0;
    }

    private static PoolSAXParser acquireSAXParser() {
        PoolSAXParser xMLReaderUtils$PoolSAXParser0;
        ReentrantReadWriteLock reentrantReadWriteLock0 = XMLReaderUtils.SAX_POOL_LOCK;
        reentrantReadWriteLock0.readLock().lock();
        try {
            xMLReaderUtils$PoolSAXParser0 = (PoolSAXParser)XMLReaderUtils.SAX_PARSERS.poll();
        }
        catch(Throwable throwable0) {
            XMLReaderUtils.SAX_POOL_LOCK.readLock().unlock();
            throw throwable0;
        }
        reentrantReadWriteLock0.readLock().unlock();
        if(xMLReaderUtils$PoolSAXParser0 == null) {
            XMLReaderUtils.LOG.t("Contention waiting for a SAXParser. Consider increasing the XMLReaderUtils.POOL_SIZE");
        }
        return xMLReaderUtils$PoolSAXParser0;
    }

    public static Document buildDOM(InputStream inputStream0) {
        PoolDOMBuilder xMLReaderUtils$PoolDOMBuilder0 = XMLReaderUtils.acquireDOMBuilder();
        try {
            return xMLReaderUtils$PoolDOMBuilder0.getDocumentBuilder().parse(inputStream0);
        }
        finally {
            XMLReaderUtils.releaseDOMBuilder(xMLReaderUtils$PoolDOMBuilder0);
        }
    }

    public static Document buildDOM(InputStream inputStream0, ParseContext parseContext0) {
        Document document0;
        PoolDOMBuilder xMLReaderUtils$PoolDOMBuilder1;
        DocumentBuilder documentBuilder0 = (DocumentBuilder)parseContext0.get(DocumentBuilder.class);
        if(documentBuilder0 == null) {
            PoolDOMBuilder xMLReaderUtils$PoolDOMBuilder0 = XMLReaderUtils.acquireDOMBuilder();
            xMLReaderUtils$PoolDOMBuilder1 = xMLReaderUtils$PoolDOMBuilder0;
            documentBuilder0 = xMLReaderUtils$PoolDOMBuilder0 == null ? XMLReaderUtils.getDocumentBuilder() : xMLReaderUtils$PoolDOMBuilder0.getDocumentBuilder();
        }
        else {
            xMLReaderUtils$PoolDOMBuilder1 = null;
        }
        try {
            document0 = documentBuilder0.parse(inputStream0);
        }
        catch(Throwable throwable0) {
            if(xMLReaderUtils$PoolDOMBuilder1 != null) {
                XMLReaderUtils.releaseDOMBuilder(xMLReaderUtils$PoolDOMBuilder1);
            }
            throw throwable0;
        }
        if(xMLReaderUtils$PoolDOMBuilder1 != null) {
            XMLReaderUtils.releaseDOMBuilder(xMLReaderUtils$PoolDOMBuilder1);
        }
        return document0;
    }

    public static Document buildDOM(Reader reader0, ParseContext parseContext0) {
        Document document0;
        PoolDOMBuilder xMLReaderUtils$PoolDOMBuilder1;
        DocumentBuilder documentBuilder0 = (DocumentBuilder)parseContext0.get(DocumentBuilder.class);
        if(documentBuilder0 == null) {
            PoolDOMBuilder xMLReaderUtils$PoolDOMBuilder0 = XMLReaderUtils.acquireDOMBuilder();
            xMLReaderUtils$PoolDOMBuilder1 = xMLReaderUtils$PoolDOMBuilder0;
            documentBuilder0 = xMLReaderUtils$PoolDOMBuilder0.getDocumentBuilder();
        }
        else {
            xMLReaderUtils$PoolDOMBuilder1 = null;
        }
        try {
            document0 = documentBuilder0.parse(new InputSource(reader0));
        }
        catch(Throwable throwable0) {
            if(xMLReaderUtils$PoolDOMBuilder1 != null) {
                XMLReaderUtils.releaseDOMBuilder(xMLReaderUtils$PoolDOMBuilder1);
            }
            throw throwable0;
        }
        if(xMLReaderUtils$PoolDOMBuilder1 != null) {
            XMLReaderUtils.releaseDOMBuilder(xMLReaderUtils$PoolDOMBuilder1);
        }
        return document0;
    }

    public static Document buildDOM(String s) {
        PoolDOMBuilder xMLReaderUtils$PoolDOMBuilder0 = XMLReaderUtils.acquireDOMBuilder();
        try {
            return xMLReaderUtils$PoolDOMBuilder0.getDocumentBuilder().parse(s);
        }
        finally {
            XMLReaderUtils.releaseDOMBuilder(xMLReaderUtils$PoolDOMBuilder0);
        }
    }

    public static Document buildDOM(Path path0) {
        try(InputStream inputStream0 = Files.newInputStream(path0, new OpenOption[0])) {
            return XMLReaderUtils.buildDOM(inputStream0);
        }
    }

    private static PoolSAXParser buildPoolParser(int v, SAXParser sAXParser0) {
        boolean z2;
        boolean z1;
        boolean z = false;
        try {
            z1 = false;
            sAXParser0.reset();
            z1 = true;
        }
        catch(UnsupportedOperationException unused_ex) {
        }
        try {
            Object object0 = Class.forName("org.apache.xerces.util.SecurityManager").getDeclaredConstructor().newInstance();
            object0.getClass().getMethod("setEntityExpansionLimit", Integer.TYPE).invoke(object0, XMLReaderUtils.MAX_ENTITY_EXPANSIONS);
            sAXParser0.setProperty("http://apache.org/xml/properties/security-manager", object0);
            z2 = true;
            goto label_18;
        }
        catch(SecurityException securityException0) {
            throw securityException0;
        }
        catch(ClassNotFoundException unused_ex) {
        }
        catch(Throwable throwable0) {
            long v1 = XMLReaderUtils.LAST_LOG;
            if(System.currentTimeMillis() > TimeUnit.MINUTES.toMillis(5L) + v1) {
                XMLReaderUtils.LOG.i("SAX Security Manager could not be setup [log suppressed for 5 minutes]", throwable0);
                XMLReaderUtils.LAST_LOG = System.currentTimeMillis();
            }
        }
        z2 = false;
    label_18:
        if(!z2) {
            try {
                sAXParser0.setProperty("http://www.oracle.com/xml/jaxp/properties/entityExpansionLimit", XMLReaderUtils.MAX_ENTITY_EXPANSIONS);
                z = true;
            }
            catch(SAXException sAXException0) {
                long v2 = XMLReaderUtils.LAST_LOG;
                if(System.currentTimeMillis() > TimeUnit.MINUTES.toMillis(5L) + v2) {
                    XMLReaderUtils.LOG.i("SAX Security Manager could not be setup [log suppressed for 5 minutes]", sAXException0);
                    XMLReaderUtils.LAST_LOG = System.currentTimeMillis();
                }
            }
        }
        if(!z1 && z2) {
            return new XercesPoolSAXParser(v, sAXParser0);
        }
        if(z1 && z2) {
            return new Xerces2PoolSAXParser(v, sAXParser0);
        }
        return z1 && !z2 && z ? new BuiltInPoolSAXParser(v, sAXParser0) : new UnrecognizedPoolSAXParser(v, sAXParser0);
    }

    private static void clearReader(XMLReader xMLReader0) {
        if(xMLReader0 == null) {
            return;
        }
        xMLReader0.setContentHandler(XMLReaderUtils.IGNORING_CONTENT_HANDLER);
        xMLReader0.setDTDHandler(XMLReaderUtils.IGNORING_DTD_HANDLER);
        xMLReader0.setEntityResolver(XMLReaderUtils.IGNORING_SAX_ENTITY_RESOLVER);
        xMLReader0.setErrorHandler(XMLReaderUtils.IGNORING_ERROR_HANDLER);
    }

    private static int determineMaxEntityExpansions() {
        String s = System.getProperty("jdk.xml.entityExpansionLimit");
        if(s != null) {
            try {
                return Integer.parseInt(s);
            }
            catch(NumberFormatException unused_ex) {
                XMLReaderUtils.LOG.z(s, 20, "Couldn\'t parse an integer for the entity expansion limit: {}; backing off to default: {}");
            }
        }
        return 20;
    }

    public static String getAttrValue(String s, Attributes attributes0) {
        for(int v = 0; v < attributes0.getLength(); ++v) {
            if(s.equals(attributes0.getLocalName(v))) {
                return attributes0.getValue(v);
            }
        }
        return null;
    }

    public static DocumentBuilder getDocumentBuilder() {
        try {
            DocumentBuilder documentBuilder0 = XMLReaderUtils.getDocumentBuilderFactory().newDocumentBuilder();
            documentBuilder0.setEntityResolver(XMLReaderUtils.IGNORING_SAX_ENTITY_RESOLVER);
            documentBuilder0.setErrorHandler(null);
            return documentBuilder0;
        }
        catch(ParserConfigurationException parserConfigurationException0) {
            throw new TikaException("XML parser not available", parserConfigurationException0);
        }
    }

    public static DocumentBuilder getDocumentBuilder(ParseContext parseContext0) {
        DocumentBuilder documentBuilder0 = (DocumentBuilder)parseContext0.get(DocumentBuilder.class);
        return documentBuilder0 == null ? XMLReaderUtils.getDocumentBuilder() : documentBuilder0;
    }

    public static DocumentBuilderFactory getDocumentBuilderFactory() {
        DocumentBuilderFactory documentBuilderFactory0 = DocumentBuilderFactory.newInstance();
        b b0 = XMLReaderUtils.LOG;
        if(b0.f()) {
            b0.a(documentBuilderFactory0.getClass(), "DocumentBuilderFactory class {}");
        }
        documentBuilderFactory0.setExpandEntityReferences(false);
        documentBuilderFactory0.setNamespaceAware(true);
        documentBuilderFactory0.setValidating(false);
        XMLReaderUtils.trySetSAXFeature(documentBuilderFactory0, "http://javax.xml.XMLConstants/feature/secure-processing", true);
        XMLReaderUtils.trySetSAXFeature(documentBuilderFactory0, "http://xml.org/sax/features/external-general-entities", false);
        XMLReaderUtils.trySetSAXFeature(documentBuilderFactory0, "http://xml.org/sax/features/external-parameter-entities", false);
        XMLReaderUtils.trySetSAXFeature(documentBuilderFactory0, "http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        XMLReaderUtils.trySetSAXFeature(documentBuilderFactory0, "http://apache.org/xml/features/nonvalidating/load-dtd-grammar", false);
        XMLReaderUtils.trySetXercesSecurityManager(documentBuilderFactory0);
        return documentBuilderFactory0;
    }

    public static int getMaxEntityExpansions() {
        return XMLReaderUtils.MAX_ENTITY_EXPANSIONS;
    }

    public static int getPoolSize() {
        return XMLReaderUtils.POOL_SIZE;
    }

    public static SAXParser getSAXParser() {
        try {
            SAXParser sAXParser0 = XMLReaderUtils.getSAXParserFactory().newSAXParser();
            XMLReaderUtils.trySetXercesSecurityManager(sAXParser0);
            return sAXParser0;
        }
        catch(ParserConfigurationException parserConfigurationException0) {
            throw new TikaException("Unable to configure a SAX parser", parserConfigurationException0);
        }
        catch(SAXException sAXException0) {
            throw new TikaException("Unable to create a SAX parser", sAXException0);
        }
    }

    public static SAXParserFactory getSAXParserFactory() {
        SAXParserFactory sAXParserFactory0 = SAXParserFactory.newInstance();
        b b0 = XMLReaderUtils.LOG;
        if(b0.f()) {
            b0.a(sAXParserFactory0.getClass(), "SAXParserFactory class {}");
        }
        sAXParserFactory0.setNamespaceAware(true);
        sAXParserFactory0.setValidating(false);
        XMLReaderUtils.trySetSAXFeature(sAXParserFactory0, "http://javax.xml.XMLConstants/feature/secure-processing", true);
        XMLReaderUtils.trySetSAXFeature(sAXParserFactory0, "http://xml.org/sax/features/external-general-entities", false);
        XMLReaderUtils.trySetSAXFeature(sAXParserFactory0, "http://xml.org/sax/features/external-parameter-entities", false);
        XMLReaderUtils.trySetSAXFeature(sAXParserFactory0, "http://apache.org/xml/features/nonvalidating/load-external-dtd", false);
        XMLReaderUtils.trySetSAXFeature(sAXParserFactory0, "http://apache.org/xml/features/nonvalidating/load-dtd-grammar", false);
        return sAXParserFactory0;
    }

    public static Transformer getTransformer() {
        try {
            TransformerFactory transformerFactory0 = TransformerFactory.newInstance();
            transformerFactory0.setFeature("http://javax.xml.XMLConstants/feature/secure-processing", true);
            XMLReaderUtils.trySetTransformerAttribute(transformerFactory0, "http://javax.xml.XMLConstants/property/accessExternalDTD", "");
            XMLReaderUtils.trySetTransformerAttribute(transformerFactory0, "http://javax.xml.XMLConstants/property/accessExternalStylesheet", "");
            return transformerFactory0.newTransformer();
        }
        catch(TransformerConfigurationException | TransformerFactoryConfigurationError throwable0) {
            throw new TikaException("Transformer not available", throwable0);
        }
    }

    public static Transformer getTransformer(ParseContext parseContext0) {
        Transformer transformer0 = (Transformer)parseContext0.get(Transformer.class);
        return transformer0 == null ? XMLReaderUtils.getTransformer() : transformer0;
    }

    public static XMLInputFactory getXMLInputFactory() {
        XMLInputFactory xMLInputFactory0 = XMLInputFactory.newFactory();
        b b0 = XMLReaderUtils.LOG;
        if(b0.f()) {
            b0.a(xMLInputFactory0.getClass(), "XMLInputFactory class {}");
        }
        XMLReaderUtils.tryToSetStaxProperty(xMLInputFactory0, "javax.xml.stream.isNamespaceAware", true);
        XMLReaderUtils.tryToSetStaxProperty(xMLInputFactory0, "javax.xml.stream.isValidating", false);
        xMLInputFactory0.setXMLResolver(XMLReaderUtils.IGNORING_STAX_ENTITY_RESOLVER);
        XMLReaderUtils.trySetStaxSecurityManager(xMLInputFactory0);
        return xMLInputFactory0;
    }

    public static XMLInputFactory getXMLInputFactory(ParseContext parseContext0) {
        XMLInputFactory xMLInputFactory0 = (XMLInputFactory)parseContext0.get(XMLInputFactory.class);
        return xMLInputFactory0 == null ? XMLReaderUtils.getXMLInputFactory() : xMLInputFactory0;
    }

    public static XMLReader getXMLReader() {
        XMLReader xMLReader0;
        try {
            xMLReader0 = XMLReaderUtils.getSAXParser().getXMLReader();
        }
        catch(SAXException sAXException0) {
            throw new TikaException("Unable to create an XMLReader", sAXException0);
        }
        xMLReader0.setEntityResolver(XMLReaderUtils.IGNORING_SAX_ENTITY_RESOLVER);
        return xMLReader0;
    }

    // 检测为 Lambda 实现
    private static InputSource lambda$static$0(String s, String s1) [...]

    private static Object lambda$static$1(String s, String s1, String s2, String s3) {
        return "";
    }

    public static void parseSAX(InputStream inputStream0, ContentHandler contentHandler0, ParseContext parseContext0) {
        PoolSAXParser xMLReaderUtils$PoolSAXParser1;
        SAXParser sAXParser0 = (SAXParser)parseContext0.get(SAXParser.class);
        if(sAXParser0 == null) {
            PoolSAXParser xMLReaderUtils$PoolSAXParser0 = XMLReaderUtils.acquireSAXParser();
            xMLReaderUtils$PoolSAXParser1 = xMLReaderUtils$PoolSAXParser0;
            sAXParser0 = xMLReaderUtils$PoolSAXParser0 == null ? XMLReaderUtils.getSAXParser() : xMLReaderUtils$PoolSAXParser0.getSAXParser();
        }
        else {
            xMLReaderUtils$PoolSAXParser1 = null;
        }
        try {
            sAXParser0.parse(inputStream0, new OfflineContentHandler(contentHandler0));
        }
        catch(Throwable throwable0) {
            if(xMLReaderUtils$PoolSAXParser1 != null) {
                XMLReaderUtils.releaseParser(xMLReaderUtils$PoolSAXParser1);
            }
            throw throwable0;
        }
        if(xMLReaderUtils$PoolSAXParser1 != null) {
            XMLReaderUtils.releaseParser(xMLReaderUtils$PoolSAXParser1);
        }
    }

    public static void parseSAX(Reader reader0, ContentHandler contentHandler0, ParseContext parseContext0) {
        PoolSAXParser xMLReaderUtils$PoolSAXParser1;
        SAXParser sAXParser0 = (SAXParser)parseContext0.get(SAXParser.class);
        if(sAXParser0 == null) {
            PoolSAXParser xMLReaderUtils$PoolSAXParser0 = XMLReaderUtils.acquireSAXParser();
            xMLReaderUtils$PoolSAXParser1 = xMLReaderUtils$PoolSAXParser0;
            sAXParser0 = xMLReaderUtils$PoolSAXParser0 == null ? XMLReaderUtils.getSAXParser() : xMLReaderUtils$PoolSAXParser0.getSAXParser();
        }
        else {
            xMLReaderUtils$PoolSAXParser1 = null;
        }
        try {
            sAXParser0.parse(new InputSource(reader0), new OfflineContentHandler(contentHandler0));
        }
        catch(Throwable throwable0) {
            if(xMLReaderUtils$PoolSAXParser1 != null) {
                XMLReaderUtils.releaseParser(xMLReaderUtils$PoolSAXParser1);
            }
            throw throwable0;
        }
        if(xMLReaderUtils$PoolSAXParser1 != null) {
            XMLReaderUtils.releaseParser(xMLReaderUtils$PoolSAXParser1);
        }
    }

    private static void releaseDOMBuilder(PoolDOMBuilder xMLReaderUtils$PoolDOMBuilder0) {
        if(xMLReaderUtils$PoolDOMBuilder0.getPoolGeneration() == XMLReaderUtils.POOL_GENERATION.get()) {
            try {
                xMLReaderUtils$PoolDOMBuilder0.reset();
            }
            catch(UnsupportedOperationException unused_ex) {
            }
            ReentrantReadWriteLock reentrantReadWriteLock0 = XMLReaderUtils.DOM_POOL_LOCK;
            reentrantReadWriteLock0.readLock().lock();
            try {
                if(!XMLReaderUtils.DOM_BUILDERS.offer(xMLReaderUtils$PoolDOMBuilder0)) {
                    XMLReaderUtils.LOG.t("DocumentBuilder not taken back into pool.  If you haven\'t resized the pool, this could be a sign that there are more calls to \'acquire\' than to \'release\'");
                }
            }
            catch(Throwable throwable0) {
                XMLReaderUtils.DOM_POOL_LOCK.readLock().unlock();
                throw throwable0;
            }
            reentrantReadWriteLock0.readLock().unlock();
        }
    }

    private static void releaseParser(PoolSAXParser xMLReaderUtils$PoolSAXParser0) {
        try {
            xMLReaderUtils$PoolSAXParser0.reset();
        }
        catch(UnsupportedOperationException unused_ex) {
        }
        if(xMLReaderUtils$PoolSAXParser0.getGeneration() == XMLReaderUtils.POOL_GENERATION.get()) {
            ReentrantReadWriteLock reentrantReadWriteLock0 = XMLReaderUtils.SAX_POOL_LOCK;
            reentrantReadWriteLock0.readLock().lock();
            try {
                if(!XMLReaderUtils.SAX_PARSERS.offer(xMLReaderUtils$PoolSAXParser0)) {
                    XMLReaderUtils.LOG.t("SAXParser not taken back into pool.  If you haven\'t resized the pool this could be a sign that there are more calls to \'acquire\' than to \'release\'");
                }
            }
            catch(Throwable throwable0) {
                XMLReaderUtils.SAX_POOL_LOCK.readLock().unlock();
                throw throwable0;
            }
            reentrantReadWriteLock0.readLock().unlock();
        }
    }

    public static void setMaxEntityExpansions(int v) {
        XMLReaderUtils.MAX_ENTITY_EXPANSIONS = v;
    }

    public static void setPoolSize(int v) {
        XMLReaderUtils.SAX_POOL_LOCK.writeLock().lock();
        try {
            for(Object object0: XMLReaderUtils.SAX_PARSERS) {
                ((PoolSAXParser)object0).reset();
            }
            XMLReaderUtils.SAX_PARSERS.clear();
            XMLReaderUtils.SAX_PARSERS = new ArrayBlockingQueue(v);
            int v2 = XMLReaderUtils.POOL_GENERATION.incrementAndGet();
            for(int v4 = 0; v4 < v; ++v4) {
                try {
                    XMLReaderUtils.SAX_PARSERS.offer(XMLReaderUtils.buildPoolParser(v2, XMLReaderUtils.getSAXParserFactory().newSAXParser()));
                }
                catch(SAXException | ParserConfigurationException exception0) {
                    throw new TikaException("problem creating sax parser", exception0);
                }
            }
        }
        finally {
            XMLReaderUtils.SAX_POOL_LOCK.writeLock().unlock();
        }
        XMLReaderUtils.DOM_POOL_LOCK.writeLock().lock();
        try {
            XMLReaderUtils.DOM_BUILDERS.clear();
            XMLReaderUtils.DOM_BUILDERS = new ArrayBlockingQueue(v);
            for(int v3 = 0; v3 < v; ++v3) {
                XMLReaderUtils.DOM_BUILDERS.offer(new PoolDOMBuilder(XMLReaderUtils.POOL_GENERATION.get(), XMLReaderUtils.getDocumentBuilder()));
            }
        }
        finally {
            XMLReaderUtils.DOM_POOL_LOCK.writeLock().unlock();
        }
        XMLReaderUtils.POOL_SIZE = v;
    }

    private static void trySetSAXFeature(DocumentBuilderFactory documentBuilderFactory0, String s, boolean z) {
        try {
            documentBuilderFactory0.setFeature(s, z);
        }
        catch(Exception exception0) {
            XMLReaderUtils.LOG.z(s, exception0, "SAX Feature unsupported: {}");
        }
        catch(AbstractMethodError abstractMethodError0) {
            XMLReaderUtils.LOG.z(s, abstractMethodError0, "Cannot set SAX feature because outdated XML parser in classpath: {}");
        }
    }

    private static void trySetSAXFeature(SAXParserFactory sAXParserFactory0, String s, boolean z) {
        try {
            sAXParserFactory0.setFeature(s, z);
        }
        catch(SecurityException securityException0) {
            throw securityException0;
        }
        catch(Exception exception0) {
            XMLReaderUtils.LOG.z(s, exception0, "SAX Feature unsupported: {}");
        }
        catch(AbstractMethodError abstractMethodError0) {
            XMLReaderUtils.LOG.z(s, abstractMethodError0, "Cannot set SAX feature because outdated XML parser in classpath: {}");
        }
    }

    private static void trySetStaxSecurityManager(XMLInputFactory xMLInputFactory0) {
        try {
            xMLInputFactory0.setProperty("http://www.oracle.com/xml/jaxp/properties/entityExpansionLimit", XMLReaderUtils.MAX_ENTITY_EXPANSIONS);
        }
        catch(IllegalArgumentException unused_ex) {
            try {
                xMLInputFactory0.setProperty("com.ctc.wstx.maxEntityCount", XMLReaderUtils.MAX_ENTITY_EXPANSIONS);
            }
            catch(IllegalArgumentException unused_ex) {
                if(!XMLReaderUtils.HAS_WARNED_STAX.getAndSet(true)) {
                    Class class0 = xMLInputFactory0.getClass();
                    XMLReaderUtils.LOG.t("Could not set limit on maximum entity expansions for: " + class0);
                }
            }
        }
    }

    private static void trySetTransformerAttribute(TransformerFactory transformerFactory0, String s, String s1) {
        try {
            transformerFactory0.setAttribute(s, s1);
        }
        catch(SecurityException securityException0) {
            throw securityException0;
        }
        catch(Exception exception0) {
            XMLReaderUtils.LOG.z(s, exception0, "Transformer Attribute unsupported: {}");
        }
        catch(AbstractMethodError abstractMethodError0) {
            XMLReaderUtils.LOG.z(s, abstractMethodError0, "Cannot set Transformer attribute because outdated XML parser in classpath: {}");
        }
    }

    private static void trySetXercesSecurityManager(DocumentBuilderFactory documentBuilderFactory0) {
        try {
            Object object0 = Class.forName("org.apache.xerces.util.SecurityManager").getDeclaredConstructor().newInstance();
            object0.getClass().getMethod("setEntityExpansionLimit", Integer.TYPE).invoke(object0, XMLReaderUtils.MAX_ENTITY_EXPANSIONS);
            documentBuilderFactory0.setAttribute("http://apache.org/xml/properties/security-manager", object0);
            return;
        }
        catch(ClassNotFoundException throwable0) {
            long v = XMLReaderUtils.LAST_LOG;
            if(System.currentTimeMillis() > TimeUnit.MINUTES.toMillis(5L) + v) {
                XMLReaderUtils.LOG.i("SAX Security Manager could not be setup [log suppressed for 5 minutes]", throwable0);
                XMLReaderUtils.LAST_LOG = System.currentTimeMillis();
            }
        }
        catch(Throwable unused_ex) {
        }
        try {
            documentBuilderFactory0.setAttribute("http://www.oracle.com/xml/jaxp/properties/entityExpansionLimit", XMLReaderUtils.MAX_ENTITY_EXPANSIONS);
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            long v1 = XMLReaderUtils.LAST_LOG;
            if(System.currentTimeMillis() > TimeUnit.MINUTES.toMillis(5L) + v1) {
                XMLReaderUtils.LOG.i("SAX Security Manager could not be setup [log suppressed for 5 minutes]", illegalArgumentException0);
                XMLReaderUtils.LAST_LOG = System.currentTimeMillis();
            }
        }
    }

    private static void trySetXercesSecurityManager(SAXParser sAXParser0) {
        try {
            Object object0 = Class.forName("org.apache.xerces.util.SecurityManager").getDeclaredConstructor().newInstance();
            object0.getClass().getMethod("setEntityExpansionLimit", Integer.TYPE).invoke(object0, XMLReaderUtils.MAX_ENTITY_EXPANSIONS);
            sAXParser0.setProperty("http://apache.org/xml/properties/security-manager", object0);
            return;
        }
        catch(ClassNotFoundException throwable0) {
            long v = XMLReaderUtils.LAST_LOG;
            if(System.currentTimeMillis() > TimeUnit.MINUTES.toMillis(5L) + v) {
                XMLReaderUtils.LOG.i("SAX Security Manager could not be setup [log suppressed for 5 minutes]", throwable0);
                XMLReaderUtils.LAST_LOG = System.currentTimeMillis();
            }
        }
        catch(Throwable unused_ex) {
        }
        try {
            sAXParser0.setProperty("http://www.oracle.com/xml/jaxp/properties/entityExpansionLimit", XMLReaderUtils.MAX_ENTITY_EXPANSIONS);
        }
        catch(SAXException sAXException0) {
            long v1 = XMLReaderUtils.LAST_LOG;
            if(System.currentTimeMillis() > TimeUnit.MINUTES.toMillis(5L) + v1) {
                XMLReaderUtils.LOG.i("SAX Security Manager could not be setup [log suppressed for 5 minutes]", sAXException0);
                XMLReaderUtils.LAST_LOG = System.currentTimeMillis();
            }
        }
    }

    private static void tryToSetStaxProperty(XMLInputFactory xMLInputFactory0, String s, boolean z) {
        try {
            xMLInputFactory0.setProperty(s, Boolean.valueOf(z));
        }
        catch(IllegalArgumentException illegalArgumentException0) {
            XMLReaderUtils.LOG.z(s, illegalArgumentException0, "StAX Feature unsupported: {}");
        }
    }
}

