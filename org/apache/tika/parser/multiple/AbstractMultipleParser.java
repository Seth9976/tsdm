package org.apache.tika.parser.multiple;

import j..util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.tika.config.Param;
import org.apache.tika.exception.TikaException;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.TikaCoreProperties;
import org.apache.tika.mime.MediaTypeRegistry;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.apache.tika.sax.ContentHandlerFactory;
import org.apache.tika.utils.ParserUtils;
import org.xml.sax.ContentHandler;
import org.xml.sax.SAXException;

public abstract class AbstractMultipleParser implements Parser {
    public static enum MetadataPolicy {
        DISCARD_ALL,
        FIRST_WINS,
        LAST_WINS,
        KEEP_ALL;

    }

    protected static final String METADATA_POLICY_CONFIG_KEY = "metadataPolicy";
    private final Set offeredTypes;
    private final Collection parsers;
    private final MetadataPolicy policy;
    private MediaTypeRegistry registry;
    private static final long serialVersionUID = 0x4AB6A19AB0B72C0FL;

    public AbstractMultipleParser(MediaTypeRegistry mediaTypeRegistry0, Collection collection0, Map map0) {
        this(mediaTypeRegistry0, AbstractMultipleParser.getMetadataPolicy(map0), collection0);
    }

    public AbstractMultipleParser(MediaTypeRegistry mediaTypeRegistry0, MetadataPolicy abstractMultipleParser$MetadataPolicy0, Collection collection0) {
        this.policy = abstractMultipleParser$MetadataPolicy0;
        this.parsers = collection0;
        this.registry = mediaTypeRegistry0;
        this.offeredTypes = new HashSet();
        for(Object object0: collection0) {
            Set set0 = ((Parser)object0).getSupportedTypes(new ParseContext());
            this.offeredTypes.addAll(set0);
        }
    }

    public AbstractMultipleParser(MediaTypeRegistry mediaTypeRegistry0, MetadataPolicy abstractMultipleParser$MetadataPolicy0, Parser[] arr_parser) {
        this(mediaTypeRegistry0, abstractMultipleParser$MetadataPolicy0, Arrays.asList(arr_parser));
    }

    public List getAllParsers() {
        return DesugarCollections.unmodifiableList(new ArrayList(this.parsers));
    }

    public MediaTypeRegistry getMediaTypeRegistry() {
        return this.registry;
    }

    public static MetadataPolicy getMetadataPolicy(Map map0) {
        if(!map0.containsKey("metadataPolicy")) {
            throw new IllegalArgumentException("Required parameter \'metadataPolicy\' not supplied");
        }
        return (MetadataPolicy)((Param)map0.get("metadataPolicy")).getValue();
    }

    public MetadataPolicy getMetadataPolicy() {
        return this.policy;
    }

    @Override  // org.apache.tika.parser.Parser
    public Set getSupportedTypes(ParseContext parseContext0) {
        return this.offeredTypes;
    }

    public static Metadata mergeMetadata(Metadata metadata0, Metadata metadata1, MetadataPolicy abstractMultipleParser$MetadataPolicy0) {
        if(abstractMultipleParser$MetadataPolicy0 != MetadataPolicy.DISCARD_ALL) {
            String[] arr_s = metadata1.names();
            for(int v = 0; v < arr_s.length; ++v) {
                String s = arr_s[v];
                if(!s.equals(TikaCoreProperties.TIKA_PARSED_BY.getName()) && !s.equals(ParserUtils.EMBEDDED_PARSER.getName()) && !s.equals(TikaCoreProperties.EMBEDDED_EXCEPTION.getName())) {
                    String[] arr_s1 = metadata0.getValues(s);
                    String[] arr_s2 = metadata1.getValues(s);
                    if(arr_s1 == null || arr_s1.length == 0) {
                        int v7 = arr_s2.length;
                        for(int v8 = 0; v8 < v7; ++v8) {
                            metadata0.add(s, arr_s2[v8]);
                        }
                    }
                    else if(!Arrays.deepEquals(arr_s2, arr_s1)) {
                        switch(abstractMultipleParser$MetadataPolicy0) {
                            case 1: {
                                metadata0.remove(s);
                                int v1 = arr_s2.length;
                                for(int v2 = 0; v2 < v1; ++v2) {
                                    metadata0.add(s, arr_s2[v2]);
                                }
                                break;
                            }
                            case 3: {
                                ArrayList arrayList0 = new ArrayList(Arrays.asList(arr_s2));
                                metadata0.remove(s);
                                int v3 = arr_s2.length;
                                for(int v4 = 0; v4 < v3; ++v4) {
                                    metadata0.add(s, arr_s2[v4]);
                                }
                                int v5 = arr_s1.length;
                                for(int v6 = 0; v6 < v5; ++v6) {
                                    String s1 = arr_s1[v6];
                                    if(!arrayList0.contains(s1)) {
                                        metadata0.add(s, s1);
                                        arrayList0.add(s1);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return metadata0;
    }

    private void parse(InputStream inputStream0, ContentHandler contentHandler0, ContentHandlerFactory contentHandlerFactory0, Metadata metadata0, ParseContext parseContext0) {
        Throwable throwable2;
        Exception exception1;
        Metadata metadata3;
        Parser parser0;
        Metadata metadata2;
        InputStream inputStream1;
        Metadata metadata1 = ParserUtils.cloneMetadata(metadata0);
        TemporaryResources temporaryResources0 = new TemporaryResources();
        try {
            inputStream1 = ParserUtils.ensureStreamReReadable(inputStream0, temporaryResources0, metadata0);
            metadata2 = metadata1;
            Iterator iterator0 = this.parsers.iterator();
            while(true) {
            label_5:
                if(!iterator0.hasNext()) {
                    goto label_39;
                }
                Object object0 = iterator0.next();
                parser0 = (Parser)object0;
                if(contentHandlerFactory0 != null) {
                    break;
                }
                goto label_10;
            }
        }
        catch(Throwable throwable0) {
            goto label_36;
        }
        try {
            contentHandler0 = contentHandlerFactory0.getNewContentHandler();
        }
        catch(Throwable throwable1) {
            goto label_21;
        }
        try {
        label_10:
            ParserUtils.recordParserDetails(parser0, metadata0);
            metadata3 = ParserUtils.cloneMetadata(metadata0);
        }
        catch(Throwable throwable0) {
            goto label_36;
        }
        try {
            exception1 = exception0;
            parser0.parse(inputStream1, contentHandler0, metadata3, parseContext0);
            exception1 = null;
            goto label_23;
        }
        catch(Exception exception0) {
        }
        catch(Throwable throwable1) {
            goto label_21;
        }
        try {
            ParserUtils.recordParserFailure(parser0, exception1, metadata0);
            ParserUtils.recordParserFailure(parser0, exception1, metadata3);
            goto label_23;
        label_21:
            throwable2 = throwable1;
            goto label_37;
        label_23:
            boolean z = this.parserCompleted(parser0, metadata3, contentHandler0, parseContext0, exception1);
            metadata1 = AbstractMultipleParser.mergeMetadata(metadata3, metadata2, this.policy);
            if(z) {
                metadata2 = ParserUtils.cloneMetadata(metadata1);
                inputStream1 = ParserUtils.streamResetForReRead(inputStream1, temporaryResources0);
                goto label_5;
            }
            if(exception1 != null) {
                if(exception1 instanceof IOException) {
                    throw (IOException)exception1;
                }
                if(!(exception1 instanceof SAXException)) {
                    throw exception1 instanceof TikaException ? ((TikaException)exception1) : new TikaException("Unexpected RuntimeException from " + parser0, exception1);
                }
                throw (SAXException)exception1;
            }
            goto label_39;
        }
        catch(Throwable throwable0) {
        label_36:
            throwable2 = throwable0;
        }
    label_37:
        temporaryResources0.dispose();
        throw throwable2;
    label_39:
        temporaryResources0.dispose();
        String[] arr_s = metadata1.names();
        for(int v = 0; v < arr_s.length; ++v) {
            String s = arr_s[v];
            metadata0.remove(s);
            String[] arr_s1 = metadata1.getValues(s);
            for(int v1 = 0; v1 < arr_s1.length; ++v1) {
                metadata0.add(s, arr_s1[v1]);
            }
        }
        return;
    }

    @Deprecated
    public void parse(InputStream inputStream0, ContentHandlerFactory contentHandlerFactory0, Metadata metadata0, ParseContext parseContext0) {
        this.parse(inputStream0, null, contentHandlerFactory0, metadata0, parseContext0);
    }

    @Override  // org.apache.tika.parser.Parser
    public void parse(InputStream inputStream0, ContentHandler contentHandler0, Metadata metadata0, ParseContext parseContext0) {
        this.parse(inputStream0, contentHandler0, null, metadata0, parseContext0);
    }

    public abstract boolean parserCompleted(Parser arg1, Metadata arg2, ContentHandler arg3, ParseContext arg4, Exception arg5);

    public void parserPrepare(Parser parser0, Metadata metadata0, ParseContext parseContext0) {
    }

    public void setMediaTypeRegistry(MediaTypeRegistry mediaTypeRegistry0) {
        this.registry = mediaTypeRegistry0;
    }
}

