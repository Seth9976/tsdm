package org.apache.tika.pipes.extractor;

import d2.b;
import j..util.Objects;
import java.io.Serializable;

public class EmbeddedDocumentBytesConfig implements Serializable {
    public static enum SUFFIX_STRATEGY {
        NONE,
        EXISTING,
        DETECTED;

        public static SUFFIX_STRATEGY parse(String s) {
            if(s.equalsIgnoreCase("none")) {
                return SUFFIX_STRATEGY.NONE;
            }
            if(s.equalsIgnoreCase("existing")) {
                return SUFFIX_STRATEGY.EXISTING;
            }
            if(!s.equalsIgnoreCase("detected")) {
                throw new IllegalArgumentException("can\'t parse " + s);
            }
            return SUFFIX_STRATEGY.DETECTED;
        }
    }

    public static EmbeddedDocumentBytesConfig SKIP = null;
    private String embeddedIdPrefix;
    private String emitKeyBase;
    private String emitter;
    private boolean extractEmbeddedDocumentBytes;
    private boolean includeOriginal;
    private static final long serialVersionUID = 0xCA68986646276CECL;
    private SUFFIX_STRATEGY suffixStrategy;
    private int zeroPadName;

    static {
        EmbeddedDocumentBytesConfig.SKIP = new EmbeddedDocumentBytesConfig(false);
    }

    public EmbeddedDocumentBytesConfig() {
        this.zeroPadName = 0;
        this.suffixStrategy = SUFFIX_STRATEGY.NONE;
        this.embeddedIdPrefix = "-";
        this.includeOriginal = false;
        this.emitKeyBase = "";
        this.extractEmbeddedDocumentBytes = true;
    }

    public EmbeddedDocumentBytesConfig(boolean z) {
        this.zeroPadName = 0;
        this.suffixStrategy = SUFFIX_STRATEGY.NONE;
        this.embeddedIdPrefix = "-";
        this.includeOriginal = false;
        this.emitKeyBase = "";
        this.extractEmbeddedDocumentBytes = z;
    }

    // 去混淆评级： 低(40)
    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 != null && this.getClass() == object0.getClass() && this.extractEmbeddedDocumentBytes == ((EmbeddedDocumentBytesConfig)object0).extractEmbeddedDocumentBytes && this.zeroPadName == ((EmbeddedDocumentBytesConfig)object0).zeroPadName && this.includeOriginal == ((EmbeddedDocumentBytesConfig)object0).includeOriginal && this.suffixStrategy == ((EmbeddedDocumentBytesConfig)object0).suffixStrategy && Objects.equals(this.embeddedIdPrefix, ((EmbeddedDocumentBytesConfig)object0).embeddedIdPrefix) && Objects.equals(this.emitter, ((EmbeddedDocumentBytesConfig)object0).emitter) && Objects.equals(this.emitKeyBase, ((EmbeddedDocumentBytesConfig)object0).emitKeyBase);
    }

    public String getEmbeddedIdPrefix() [...] // 潜在的解密器

    public String getEmitKeyBase() [...] // 潜在的解密器

    public String getEmitter() {
        return this.emitter;
    }

    public static EmbeddedDocumentBytesConfig getSKIP() {
        return EmbeddedDocumentBytesConfig.SKIP;
    }

    public SUFFIX_STRATEGY getSuffixStrategy() {
        return this.suffixStrategy;
    }

    public int getZeroPadName() {
        return this.zeroPadName;
    }

    @Override
    public int hashCode() {
        int v = 0x4D5;
        int v1 = (Objects.hashCode(this.emitter) + (Objects.hashCode(this.embeddedIdPrefix) + (Objects.hashCode(this.suffixStrategy) + ((this.extractEmbeddedDocumentBytes ? 0x4CF : 0x4D5) * 0x1F + this.zeroPadName) * 0x1F) * 0x1F) * 0x1F) * 0x1F;
        if(this.includeOriginal) {
            v = 0x4CF;
        }
        return Objects.hashCode(this.emitKeyBase) + (v1 + v) * 0x1F;
    }

    public boolean isExtractEmbeddedDocumentBytes() {
        return this.extractEmbeddedDocumentBytes;
    }

    public boolean isIncludeOriginal() {
        return this.includeOriginal;
    }

    public void setEmbeddedIdPrefix(String s) {
        this.embeddedIdPrefix = s;
    }

    public void setEmitKeyBase(String s) {
        this.emitKeyBase = s;
    }

    public void setEmitter(String s) {
        this.emitter = s;
    }

    public void setExtractEmbeddedDocumentBytes(boolean z) {
        this.extractEmbeddedDocumentBytes = z;
    }

    public void setIncludeOriginal(boolean z) {
        this.includeOriginal = z;
    }

    public void setSuffixStrategy(String s) {
        this.setSuffixStrategy(SUFFIX_STRATEGY.valueOf(s));
    }

    public void setSuffixStrategy(SUFFIX_STRATEGY embeddedDocumentBytesConfig$SUFFIX_STRATEGY0) {
        this.suffixStrategy = embeddedDocumentBytesConfig$SUFFIX_STRATEGY0;
    }

    public void setZeroPadName(int v) {
        this.zeroPadName = v;
    }

    @Override
    public String toString() {
        boolean z = this.extractEmbeddedDocumentBytes;
        int v = this.zeroPadName;
        SUFFIX_STRATEGY embeddedDocumentBytesConfig$SUFFIX_STRATEGY0 = this.suffixStrategy;
        String s = this.embeddedIdPrefix;
        String s1 = this.emitter;
        boolean z1 = this.includeOriginal;
        String s2 = this.emitKeyBase;
        StringBuilder stringBuilder0 = new StringBuilder("EmbeddedDocumentBytesConfig{extractEmbeddedDocumentBytes=");
        stringBuilder0.append(z);
        stringBuilder0.append(", zeroPadName=");
        stringBuilder0.append(v);
        stringBuilder0.append(", suffixStrategy=");
        stringBuilder0.append(embeddedDocumentBytesConfig$SUFFIX_STRATEGY0);
        stringBuilder0.append(", embeddedIdPrefix=\'");
        stringBuilder0.append(s);
        stringBuilder0.append("\', emitter=\'");
        stringBuilder0.append(s1);
        stringBuilder0.append("\', includeOriginal=");
        stringBuilder0.append(z1);
        stringBuilder0.append(", emitKeyBase=\'");
        return b.f(stringBuilder0, s2, "\'}");
    }
}

