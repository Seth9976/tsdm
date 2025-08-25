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

public class SupplementingParser extends AbstractMultipleParser {
    public static final List allowedPolicies = null;
    private static final long serialVersionUID = 0x458A2DF6B63AE52L;

    static {
        SupplementingParser.allowedPolicies = Arrays.asList(new MetadataPolicy[]{MetadataPolicy.FIRST_WINS, MetadataPolicy.LAST_WINS, MetadataPolicy.KEEP_ALL});
    }

    public SupplementingParser(MediaTypeRegistry mediaTypeRegistry0, Collection collection0, Map map0) {
        super(mediaTypeRegistry0, collection0, map0);
    }

    public SupplementingParser(MediaTypeRegistry mediaTypeRegistry0, MetadataPolicy abstractMultipleParser$MetadataPolicy0, Collection collection0) {
        super(mediaTypeRegistry0, abstractMultipleParser$MetadataPolicy0, collection0);
        if(!SupplementingParser.allowedPolicies.contains(abstractMultipleParser$MetadataPolicy0)) {
            throw new IllegalArgumentException("Unsupported policy for SupplementingParser: " + abstractMultipleParser$MetadataPolicy0);
        }
    }

    public SupplementingParser(MediaTypeRegistry mediaTypeRegistry0, MetadataPolicy abstractMultipleParser$MetadataPolicy0, Parser[] arr_parser) {
        this(mediaTypeRegistry0, abstractMultipleParser$MetadataPolicy0, Arrays.asList(arr_parser));
    }

    @Override  // org.apache.tika.parser.multiple.AbstractMultipleParser
    public boolean parserCompleted(Parser parser0, Metadata metadata0, ContentHandler contentHandler0, ParseContext parseContext0, Exception exception0) {
        return true;
    }
}

