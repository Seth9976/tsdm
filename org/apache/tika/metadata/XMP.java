package org.apache.tika.metadata;

public interface XMP {
    public static final Property ABOUT = null;
    public static final Property ADVISORY = null;
    public static final Property CREATE_DATE = null;
    public static final Property CREATOR_TOOL = null;
    public static final Property IDENTIFIER = null;
    public static final Property LABEL = null;
    public static final Property METADATA_DATE = null;
    public static final Property MODIFY_DATE = null;
    public static final String NAMESPACE_URI = "http://ns.adobe.com/xap/1.0/";
    public static final Property NICKNAME = null;
    public static final String PREFIX = "xmp";
    public static final String PREFIX_ = "xmp:";
    public static final Property RATING;

    static {
        XMP.ABOUT = Property.externalTextBag("xmp:About");
        XMP.ADVISORY = Property.externalTextBag("xmp:Advisory");
        XMP.CREATE_DATE = Property.externalDate("xmp:CreateDate");
        XMP.CREATOR_TOOL = Property.externalText("xmp:CreatorTool");
        XMP.IDENTIFIER = Property.externalTextBag("xmp:Identifier");
        XMP.LABEL = Property.externalText("xmp:Label");
        XMP.METADATA_DATE = Property.externalDate("xmp:MetadataDate");
        XMP.MODIFY_DATE = Property.externalDate("xmp:ModifyDate");
        XMP.NICKNAME = Property.externalText("xmp:NickName");
        XMP.RATING = Property.externalInteger("xmp:Rating");
    }
}

