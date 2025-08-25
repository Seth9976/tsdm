package org.apache.tika.metadata;

public interface Font {
    public static final Property FONT_NAME = null;
    public static final String PREFIX_FONT_META = "font";

    static {
        Font.FONT_NAME = Property.internalTextBag("font:name");
    }
}

