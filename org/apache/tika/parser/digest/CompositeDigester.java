package org.apache.tika.parser.digest;

import java.io.IOException;
import java.io.InputStream;
import org.apache.tika.exception.TikaException;
import org.apache.tika.io.TemporaryResources;
import org.apache.tika.io.TikaInputStream;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.DigestingParser.Digester;
import org.apache.tika.parser.ParseContext;

public class CompositeDigester implements Digester {
    private final Digester[] digesters;

    public CompositeDigester(Digester[] arr_digestingParser$Digester) {
        this.digesters = arr_digestingParser$Digester;
    }

    @Override  // org.apache.tika.parser.DigestingParser$Digester
    public void digest(InputStream inputStream0, Metadata metadata0, ParseContext parseContext0) {
        TemporaryResources temporaryResources0 = new TemporaryResources();
        TikaInputStream tikaInputStream0 = TikaInputStream.get(inputStream0, temporaryResources0, metadata0);
        try {
            Digester[] arr_digestingParser$Digester = this.digesters;
            for(int v = 0; v < arr_digestingParser$Digester.length; ++v) {
                arr_digestingParser$Digester[v].digest(tikaInputStream0, metadata0, parseContext0);
            }
        }
        catch(Throwable throwable0) {
            try {
                temporaryResources0.dispose();
            }
            catch(TikaException tikaException0) {
                throw new IOException(tikaException0);
            }
            throw throwable0;
        }
        try {
            temporaryResources0.dispose();
        }
        catch(TikaException tikaException1) {
            throw new IOException(tikaException1);
        }
    }
}

