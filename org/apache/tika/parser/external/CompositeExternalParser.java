package org.apache.tika.parser.external;

import org.apache.tika.mime.MediaTypeRegistry;
import org.apache.tika.parser.CompositeParser;

public class CompositeExternalParser extends CompositeParser {
    private static final long serialVersionUID = 0x609F8B7CB3EE5A18L;

    public CompositeExternalParser() {
        this(new MediaTypeRegistry());
    }

    public CompositeExternalParser(MediaTypeRegistry mediaTypeRegistry0) {
        super(mediaTypeRegistry0, ExternalParsersFactory.create());
    }
}

