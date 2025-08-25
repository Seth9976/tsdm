package org.apache.tika.embedder;

import java.io.InputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.util.Set;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;

public interface Embedder extends Serializable {
    void embed(Metadata arg1, InputStream arg2, OutputStream arg3, ParseContext arg4);

    Set getSupportedEmbedTypes(ParseContext arg1);
}

