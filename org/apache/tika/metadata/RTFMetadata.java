package org.apache.tika.metadata;

public interface RTFMetadata {
    public static final Property CONTAINS_ENCAPSULATED_HTML = null;
    public static final Property EMB_APP_VERSION = null;
    public static final Property EMB_CLASS = null;
    public static final Property EMB_ITEM = null;
    public static final Property EMB_TOPIC = null;
    public static final String PREFIX_RTF_META = "rtf_meta";
    public static final String RTF_PICT_META_PREFIX = "rtf_pict:";
    public static final Property THUMBNAIL;

    static {
        RTFMetadata.THUMBNAIL = Property.internalBoolean("rtf_meta:thumbnail");
        RTFMetadata.EMB_APP_VERSION = Property.internalText("rtf_meta:emb_app_version");
        RTFMetadata.EMB_CLASS = Property.internalText("rtf_meta:emb_class");
        RTFMetadata.EMB_TOPIC = Property.internalText("rtf_meta:emb_topic");
        RTFMetadata.EMB_ITEM = Property.internalText("rtf_meta:emb_item");
        RTFMetadata.CONTAINS_ENCAPSULATED_HTML = Property.internalBoolean("rtf_meta:contains_encapsulated_html");
    }
}

