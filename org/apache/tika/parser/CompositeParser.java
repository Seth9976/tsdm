package org.apache.tika.parser;

import j..util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import org.apache.tika.exception.TikaException;
import org.apache.tika.exception.WriteLimitReachedException;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.mime.MediaType;
import org.apache.tika.mime.MediaTypeRegistry;
import org.apache.tika.sax.TaggedContentHandler;
import org.apache.tika.utils.ExceptionUtils;
import org.apache.tika.utils.ParserUtils;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

public class CompositeParser implements Parser {
    private Parser fallback;
    private List parsers;
    private MediaTypeRegistry registry;
    private static final long serialVersionUID = 0x1E6E8DA286131BB0L;

    public CompositeParser() {
        this(new MediaTypeRegistry(), new Parser[0]);
    }

    public CompositeParser(MediaTypeRegistry mediaTypeRegistry0, List list0) {
        this(mediaTypeRegistry0, list0, null);
    }

    public CompositeParser(MediaTypeRegistry mediaTypeRegistry0, List list0, Collection collection0) {
        this.fallback = new EmptyParser();
        if(collection0 == null || collection0.isEmpty()) {
            this.parsers = list0;
        }
        else {
            this.parsers = new ArrayList();
            for(Object object0: list0) {
                Parser parser0 = (Parser)object0;
                if(!this.isExcluded(collection0, parser0.getClass())) {
                    this.parsers.add(parser0);
                }
            }
        }
        this.registry = mediaTypeRegistry0;
    }

    public CompositeParser(MediaTypeRegistry mediaTypeRegistry0, Parser[] arr_parser) {
        this(mediaTypeRegistry0, Arrays.asList(arr_parser));
    }

    private boolean assignableFrom(Collection collection0, Class class0) {
        for(Object object0: collection0) {
            if(((Class)object0).isAssignableFrom(class0)) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public Map findDuplicateParsers(ParseContext parseContext0) {
        HashMap hashMap0 = new HashMap();
        Map map0 = new HashMap();
        for(Object object0: this.parsers) {
            Parser parser0 = (Parser)object0;
            for(Object object1: parser0.getSupportedTypes(parseContext0)) {
                MediaType mediaType0 = this.registry.normalize(((MediaType)object1));
                if(hashMap0.containsKey(mediaType0)) {
                    List list0 = (List)((HashMap)map0).get(mediaType0);
                    if(list0 == null) {
                        list0 = new ArrayList();
                        ((ArrayList)list0).add(((Parser)hashMap0.get(mediaType0)));
                        ((HashMap)map0).put(mediaType0, list0);
                    }
                    list0.add(parser0);
                }
                else {
                    hashMap0.put(mediaType0, parser0);
                }
            }
        }
        return map0;
    }

    public List getAllComponentParsers() {
        return DesugarCollections.unmodifiableList(this.parsers);
    }

    public Parser getFallback() {
        return this.fallback;
    }

    public MediaTypeRegistry getMediaTypeRegistry() {
        return this.registry;
    }

    public Parser getParser(Metadata metadata0) {
        return this.getParser(metadata0, new ParseContext());
    }

    public Parser getParser(Metadata metadata0, ParseContext parseContext0) {
        Map map0 = this.getParsers(parseContext0);
        String s = metadata0.get(TikaCoreProperties.CONTENT_TYPE_PARSER_OVERRIDE);
        if(s == null) {
            s = metadata0.get("Content-Type");
        }
        MediaType mediaType0 = MediaType.parse(s);
        if(mediaType0 != null) {
            mediaType0 = this.registry.normalize(mediaType0);
        }
        while(mediaType0 != null) {
            Parser parser0 = (Parser)map0.get(mediaType0);
            if(parser0 != null) {
                return parser0;
            }
            mediaType0 = this.registry.getSupertype(mediaType0);
        }
        return this.fallback;
    }

    public Map getParsers() {
        return this.getParsers(new ParseContext());
    }

    public Map getParsers(ParseContext parseContext0) {
        Map map0 = new HashMap();
        for(Object object0: this.parsers) {
            Parser parser0 = (Parser)object0;
            for(Object object1: parser0.getSupportedTypes(parseContext0)) {
                ((HashMap)map0).put(this.registry.normalize(((MediaType)object1)), parser0);
            }
        }
        return map0;
    }

    @Override  // org.apache.tika.parser.Parser
    public Set getSupportedTypes(ParseContext parseContext0) {
        return this.getParsers(parseContext0).keySet();
    }

    // 去混淆评级： 低(20)
    private boolean isExcluded(Collection collection0, Class class0) {
        return collection0.contains(class0) || this.assignableFrom(collection0, class0);
    }

    @Override  // org.apache.tika.parser.Parser
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        Parser parser0 = this.getParser(metadata0, parseContext0);
        TemporaryResources temporaryResources0 = new TemporaryResources();
        Class class0 = ParseRecord.class;
        ParseRecord parseRecord0 = (ParseRecord)parseContext0.get(class0);
        if(parseRecord0 == null) {
            parseRecord0 = new ParseRecord();
            parseContext0.set(class0, parseRecord0);
        }
        try {
            TikaInputStream tikaInputStream0 = TikaInputStream.get(inputStream0, temporaryResources0, metadata0);
            TaggedContentHandler taggedContentHandler0 = contentHandler0 == null ? null : new TaggedContentHandler(contentHandler0);
            String s = ParserUtils.getParserClassname(parser0);
            parseRecord0.addParserClass(s);
            ParserUtils.recordParserDetails(s, metadata0);
            parseRecord0.beforeParse();
            try {
                parser0.parse(tikaInputStream0, taggedContentHandler0, metadata0, parseContext0);
            }
            catch(SecurityException securityException0) {
                throw securityException0;
            }
            catch(IOException iOException0) {
                tikaInputStream0.throwIfCauseOf(iOException0);
                throw new TikaException("TIKA-198: Illegal IOException from " + parser0, iOException0);
            }
            catch(SAXException sAXException0) {
                WriteLimitReachedException.throwIfWriteLimitReached(sAXException0);
                if(taggedContentHandler0 != null) {
                    taggedContentHandler0.throwIfCauseOf(sAXException0);
                }
                throw new TikaException("TIKA-237: Illegal SAXException from " + parser0, sAXException0);
            }
            catch(RuntimeException runtimeException0) {
                throw new TikaException("Unexpected RuntimeException from " + parser0, runtimeException0);
            }
        }
        finally {
            temporaryResources0.dispose();
            parseRecord0.afterParse();
            if(parseRecord0.getDepth() == 0) {
                String[] arr_s = parseRecord0.getParsers();
                metadata0.set(TikaCoreProperties.TIKA_PARSED_BY_FULL_SET, arr_s);
                this.recordEmbeddedMetadata(metadata0, parseContext0);
            }
        }
    }

    private void recordEmbeddedMetadata(Metadata metadata0, ParseContext parseContext0) {
        ParseRecord parseRecord0 = (ParseRecord)parseContext0.get(ParseRecord.class);
        if(parseRecord0 != null) {
            for(Object object0: parseRecord0.getExceptions()) {
                String s = ExceptionUtils.getStackTrace(((Exception)object0));
                metadata0.add(TikaCoreProperties.EMBEDDED_EXCEPTION, s);
            }
            for(Object object1: parseRecord0.getWarnings()) {
                metadata0.add(TikaCoreProperties.EMBEDDED_WARNING, ((String)object1));
            }
            if(parseRecord0.isWriteLimitReached()) {
                metadata0.set(TikaCoreProperties.WRITE_LIMIT_REACHED, true);
            }
            for(Object object2: parseRecord0.getMetadataList()) {
                Metadata metadata1 = (Metadata)object2;
                String[] arr_s = metadata1.names();
                for(int v = 0; v < arr_s.length; ++v) {
                    String s1 = arr_s[v];
                    String[] arr_s1 = metadata1.getValues(s1);
                    for(int v1 = 0; v1 < arr_s1.length; ++v1) {
                        metadata0.add(s1, arr_s1[v1]);
                    }
                }
            }
        }
    }

    public void setFallback(Parser parser0) {
        this.fallback = parser0;
    }

    public void setMediaTypeRegistry(MediaTypeRegistry mediaTypeRegistry0) {
        this.registry = mediaTypeRegistry0;
    }

    public void setParsers(Map map0) {
        this.parsers = new ArrayList(map0.size());
        for(Object object0: map0.entrySet()) {
            this.parsers.add(ParserDecorator.withTypes(((Parser)((Map.Entry)object0).getValue()), Collections.singleton(((MediaType)((Map.Entry)object0).getKey()))));
        }
    }
}

