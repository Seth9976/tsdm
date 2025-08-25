package org.apache.tika.parser.multiple;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.mime.MediaTypeRegistry;
import org.apache.tika.parser.ParseContext;
import org.apache.tika.parser.Parser;
import org.xml.sax.ContentHandler;

public class FallbackParser extends AbstractMultipleParser {
    public static final List allowedPolicies = null;
    private static final long serialVersionUID = 5844409020977206167L;

    static {
        FallbackParser.allowedPolicies = Arrays.asList(MetadataPolicy.values());
    }

    public FallbackParser(MediaTypeRegistry mediaTypeRegistry0, Collection collection0, Map map0) {
        super(mediaTypeRegistry0, collection0, map0);
    }

    public FallbackParser(MediaTypeRegistry mediaTypeRegistry0, MetadataPolicy abstractMultipleParser$MetadataPolicy0, Collection collection0) {
        super(mediaTypeRegistry0, abstractMultipleParser$MetadataPolicy0, collection0);
    }

    public FallbackParser(MediaTypeRegistry mediaTypeRegistry0, MetadataPolicy abstractMultipleParser$MetadataPolicy0, Parser[] arr_parser) {
        super(mediaTypeRegistry0, abstractMultipleParser$MetadataPolicy0, arr_parser);
    }

    @Override  // org.apache.tika.parser.multiple.AbstractMultipleParser
    public boolean parserCompleted(Parser parser0, Metadata metadata0, ContentHandler contentHandler0, ParseContext parseContext0, Exception exception0) {
        return exception0 != null;
    }
}

