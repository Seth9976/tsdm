package org.apache.tika.pipes;

import j..util.Objects;
import java.io.Serializable;
import java.util.Locale;
import org.apache.tika.sax.BasicContentHandlerFactory.HANDLER_TYPE;

public class HandlerConfig implements Serializable {
    public static enum PARSE_MODE {
        RMETA,
        CONCATENATE;

        public static PARSE_MODE parseMode(String s) {
            PARSE_MODE[] arr_handlerConfig$PARSE_MODE = PARSE_MODE.values();
            int v = 0;
            for(int v1 = 0; v1 < arr_handlerConfig$PARSE_MODE.length; ++v1) {
                PARSE_MODE handlerConfig$PARSE_MODE0 = arr_handlerConfig$PARSE_MODE[v1];
                if(handlerConfig$PARSE_MODE0.name().equalsIgnoreCase(s)) {
                    return handlerConfig$PARSE_MODE0;
                }
            }
            StringBuilder stringBuilder0 = new StringBuilder();
            PARSE_MODE[] arr_handlerConfig$PARSE_MODE1 = PARSE_MODE.values();
            for(int v2 = 0; v < arr_handlerConfig$PARSE_MODE1.length; ++v2) {
                PARSE_MODE handlerConfig$PARSE_MODE1 = arr_handlerConfig$PARSE_MODE1[v];
                if(v2 > 0) {
                    stringBuilder0.append(", ");
                }
                stringBuilder0.append(handlerConfig$PARSE_MODE1.name().toLowerCase(Locale.US));
                ++v;
            }
            throw new IllegalArgumentException("mode must be one of: (" + stringBuilder0 + "). I regret I do not understand: " + s);
        }
    }

    public static final HandlerConfig DEFAULT_HANDLER_CONFIG = null;
    int maxEmbeddedResources;
    PARSE_MODE parseMode;
    private static final long serialVersionUID = 0xCA68986646276CECL;
    boolean throwOnWriteLimitReached;
    private HANDLER_TYPE type;
    int writeLimit;

    static {
        HandlerConfig.DEFAULT_HANDLER_CONFIG = new HandlerConfig(HANDLER_TYPE.TEXT, PARSE_MODE.RMETA, -1, -1, true);
    }

    public HandlerConfig() {
        this.type = HANDLER_TYPE.TEXT;
        this.writeLimit = -1;
        this.maxEmbeddedResources = -1;
        this.throwOnWriteLimitReached = true;
        this.parseMode = PARSE_MODE.RMETA;
    }

    public HandlerConfig(HANDLER_TYPE basicContentHandlerFactory$HANDLER_TYPE0, PARSE_MODE handlerConfig$PARSE_MODE0, int v, int v1, boolean z) {
        this.type = basicContentHandlerFactory$HANDLER_TYPE0;
        this.parseMode = handlerConfig$PARSE_MODE0;
        this.writeLimit = v;
        this.maxEmbeddedResources = v1;
        this.throwOnWriteLimitReached = z;
    }

    @Override
    public boolean equals(Object object0) {
        return this == object0 ? true : object0 != null && this.getClass() == object0.getClass() && this.writeLimit == ((HandlerConfig)object0).writeLimit && this.maxEmbeddedResources == ((HandlerConfig)object0).maxEmbeddedResources && this.throwOnWriteLimitReached == ((HandlerConfig)object0).throwOnWriteLimitReached && this.type == ((HandlerConfig)object0).type && this.parseMode == ((HandlerConfig)object0).parseMode;
    }

    public int getMaxEmbeddedResources() {
        return this.maxEmbeddedResources;
    }

    public PARSE_MODE getParseMode() {
        return this.parseMode;
    }

    public HANDLER_TYPE getType() {
        return this.type;
    }

    public int getWriteLimit() {
        return this.writeLimit;
    }

    @Override
    public int hashCode() {
        int v = ((Objects.hashCode(this.type) * 0x1F + this.writeLimit) * 0x1F + this.maxEmbeddedResources) * 0x1F;
        return this.throwOnWriteLimitReached ? Objects.hashCode(this.parseMode) + (v + 0x4CF) * 0x1F : Objects.hashCode(this.parseMode) + (v + 0x4D5) * 0x1F;
    }

    public boolean isThrowOnWriteLimitReached() {
        return this.throwOnWriteLimitReached;
    }

    public void setMaxEmbeddedResources(int v) {
        this.maxEmbeddedResources = v;
    }

    public void setParseMode(String s) {
        this.parseMode = PARSE_MODE.parseMode(s);
    }

    public void setParseMode(PARSE_MODE handlerConfig$PARSE_MODE0) {
        this.parseMode = handlerConfig$PARSE_MODE0;
    }

    public void setThrowOnWriteLimitReached(boolean z) {
        this.throwOnWriteLimitReached = z;
    }

    public void setType(String s) {
        this.setType(HANDLER_TYPE.valueOf(s));
    }

    public void setType(HANDLER_TYPE basicContentHandlerFactory$HANDLER_TYPE0) {
        this.type = basicContentHandlerFactory$HANDLER_TYPE0;
    }

    public void setWriteLimit(int v) {
        this.writeLimit = v;
    }

    @Override
    public String toString() {
        return "HandlerConfig{type=" + this.type + ", writeLimit=" + this.writeLimit + ", maxEmbeddedResources=" + this.maxEmbeddedResources + ", throwOnWriteLimitReached=" + this.throwOnWriteLimitReached + ", parseMode=" + this.parseMode + "}";
    }
}

