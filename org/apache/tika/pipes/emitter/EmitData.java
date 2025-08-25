package org.apache.tika.pipes.emitter;

import d2.b;
import java.io.Serializable;
import java.util.List;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.parser.ParseContext;

public class EmitData implements Serializable {
    private final String containerStackTrace;
    private final EmitKey emitKey;
    private final List metadataList;
    private ParseContext parseContext;
    private static final long serialVersionUID = 0xCA68986646276CECL;

    public EmitData(EmitKey emitKey0, List list0) {
        this(emitKey0, list0, "");
    }

    public EmitData(EmitKey emitKey0, List list0, String s) {
        this(emitKey0, list0, s, new ParseContext());
    }

    public EmitData(EmitKey emitKey0, List list0, String s, ParseContext parseContext0) {
        this.parseContext = null;
        this.emitKey = emitKey0;
        this.metadataList = list0;
        if(s == null) {
            s = "";
        }
        this.containerStackTrace = s;
        this.parseContext = parseContext0;
    }

    private static long estimateSizeInBytes(String s, List list0, String s1) {
        long v = ((long)(s.length() * 2 + 36)) + ((long)(s1.length() * 2 + 36));
        for(Object object0: list0) {
            Metadata metadata0 = (Metadata)object0;
            String[] arr_s = metadata0.names();
            for(int v1 = 0; v1 < arr_s.length; ++v1) {
                String s2 = arr_s[v1];
                v += (long)(s2.length() * 2 + 36);
                String[] arr_s1 = metadata0.getValues(s2);
                for(int v2 = 0; v2 < arr_s1.length; ++v2) {
                    v += (long)(arr_s1[v2].length() * 2 + 36);
                }
            }
        }
        return v;
    }

    public String getContainerStackTrace() {
        return this.containerStackTrace;
    }

    public EmitKey getEmitKey() {
        return this.emitKey;
    }

    public long getEstimatedSizeBytes() {
        return EmitData.estimateSizeInBytes(this.getEmitKey().getEmitKey(), this.getMetadataList(), this.containerStackTrace);
    }

    public List getMetadataList() {
        return this.metadataList;
    }

    public ParseContext getParseContext() {
        return this.parseContext;
    }

    public void setParseContext(ParseContext parseContext0) {
        this.parseContext = parseContext0;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("EmitData{emitKey=");
        stringBuilder0.append(this.emitKey);
        stringBuilder0.append(", metadataList=");
        stringBuilder0.append(this.metadataList);
        stringBuilder0.append(", containerStackTrace=\'");
        return b.f(stringBuilder0, this.containerStackTrace, "\'}");
    }
}

