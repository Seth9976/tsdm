package org.apache.tika.metadata;

public interface XMPRights {
    public static final Property CERTIFICATE = null;
    public static final Property MARKED = null;
    public static final String NAMESPACE_URI_XMP_RIGHTS = "http://ns.adobe.com/xap/1.0/rights/";
    public static final Property OWNER = null;
    public static final String PREFIX_ = "xmpRights:";
    public static final String PREFIX_XMP_RIGHTS = "xmpRights";
    public static final Property USAGE_TERMS;
    public static final Property WEB_STATEMENT;

    static {
        XMPRights.CERTIFICATE = Property.internalText("xmpRights:Certificate");
        XMPRights.MARKED = Property.internalBoolean("xmpRights:Marked");
        XMPRights.OWNER = Property.internalTextBag("xmpRights:Owner");
        XMPRights.USAGE_TERMS = Property.internalText("xmpRights:UsageTerms");
        XMPRights.WEB_STATEMENT = Property.internalText("xmpRights:WebStatement");
    }
}

