package org.apache.tika.metadata;

public interface XMPMM {
    public static final Property DERIVED_FROM_DOCUMENTID = null;
    public static final Property DERIVED_FROM_INSTANCEID = null;
    public static final Property DOCUMENTID = null;
    public static final Property HISTORY_ACTION = null;
    public static final Property HISTORY_EVENT_INSTANCEID = null;
    public static final Property HISTORY_SOFTWARE_AGENT = null;
    public static final Property HISTORY_WHEN = null;
    public static final Property INSTANCEID = null;
    public static final String NAMESPACE_URI = "http://ns.adobe.com/xap/1.0/mm/";
    public static final Property ORIGINAL_DOCUMENTID = null;
    public static final String PREFIX = "xmpMM";
    public static final String PREFIX_ = "xmpMM:";
    public static final Property RENDITION_CLASS;
    public static final Property RENDITION_PARAMS;

    static {
        XMPMM.DOCUMENTID = Property.externalText("xmpMM:DocumentID");
        XMPMM.INSTANCEID = Property.externalText("xmpMM:InstanceID");
        XMPMM.ORIGINAL_DOCUMENTID = Property.externalText("xmpMM:OriginalDocumentID");
        XMPMM.RENDITION_CLASS = Property.externalOpenChoise("xmpMM:RenditionClass", new String[]{"default", "draft", "low-res", "proof", "screen", "thumbnail"});
        XMPMM.RENDITION_PARAMS = Property.externalText("xmpMM:RenditionParams");
        XMPMM.HISTORY_EVENT_INSTANCEID = Property.externalTextBag("xmpMM:History:InstanceID");
        XMPMM.HISTORY_ACTION = Property.externalTextBag("xmpMM:History:Action");
        XMPMM.HISTORY_WHEN = Property.externalTextBag("xmpMM:History:When");
        XMPMM.HISTORY_SOFTWARE_AGENT = Property.externalTextBag("xmpMM:History:SoftwareAgent");
        XMPMM.DERIVED_FROM_DOCUMENTID = Property.externalText("xmpMM:DerivedFrom:DocumentID");
        XMPMM.DERIVED_FROM_INSTANCEID = Property.externalText("xmpMM:DerivedFrom:InstanceID");
    }
}

