package org.apache.tika.metadata;

public interface TikaPagedText {
    public static final Property PAGE_NUMBER = null;
    public static final Property PAGE_ROTATION = null;
    public static final String TIKA_PAGED_TEXT_PREFIX = "tika_pg:";

    static {
        TikaPagedText.PAGE_NUMBER = Property.internalInteger("tika_pg:page_number");
        TikaPagedText.PAGE_ROTATION = Property.internalRational("tika_pg:page_rotation");
    }
}

