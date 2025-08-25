package org.apache.tika.renderer;

import java.io.InputStream;
import java.io.Serializable;
import java.util.Set;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;

public interface Renderer extends Serializable {
    Set getSupportedTypes(ParseContext arg1);

    RenderResults render(InputStream arg1, Metadata arg2, ParseContext arg3, RenderRequest[] arg4);
}

