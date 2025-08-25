package org.apache.tika.mime;

import d3.g;
import java.io.IOException;
import org.apache.tika.detect.MagicDetector;
import org.apache.tika.metadata.Metadata;

class MagicMatch implements Clause {
    private MagicDetector detector;
    private final String mask;
    private final MediaType mediaType;
    private final String offset;
    private final String type;
    private final String value;

    public MagicMatch(MediaType mediaType0, String s, String s1, String s2, String s3) {
        this.detector = null;
        this.mediaType = mediaType0;
        this.type = s;
        this.offset = s1;
        this.value = s2;
        this.mask = s3;
    }

    @Override  // org.apache.tika.mime.Clause
    public boolean eval(byte[] arr_b) {
        try {
            MagicDetector magicDetector0 = this.getDetector();
            g g0 = new g();  // 初始化器: La3/d;-><init>()V
            g0.X(arr_b);
            if(magicDetector0.detect(g0.W(), new Metadata()) != MediaType.OCTET_STREAM) {
                return true;
            }
        }
        catch(IOException unused_ex) {
        }
        return false;
    }

    private MagicDetector getDetector() {
        synchronized(this) {
            if(this.detector == null) {
                this.detector = MagicDetector.parse(this.mediaType, this.type, this.offset, this.value, this.mask);
            }
            return this.detector;
        }
    }

    @Override  // org.apache.tika.mime.Clause
    public int size() {
        return this.getDetector().getLength();
    }

    @Override
    public String toString() {
        return this.mediaType.toString() + " " + this.type + " " + this.offset + " " + this.value + " " + this.mask;
    }
}

