package org.apache.tika.metadata;

public interface WARC {
    public static final String PREFIX = "warc:";
    public static final Property WARC_PAYLOAD_CONTENT_TYPE;
    public static final Property WARC_RECORD_CONTENT_TYPE;
    public static final Property WARC_RECORD_ID;
    public static final Property WARC_WARNING;

    static {
        WARC.WARC_WARNING = Property.externalTextBag("warc:warning");
        WARC.WARC_RECORD_CONTENT_TYPE = Property.externalText("warc:record-content-type");
        WARC.WARC_PAYLOAD_CONTENT_TYPE = Property.externalText("warc:payload-content-type");
        WARC.WARC_RECORD_ID = Property.externalText("warc:WARC-Record-ID");
    }
}

