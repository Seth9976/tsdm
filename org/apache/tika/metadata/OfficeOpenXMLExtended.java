package org.apache.tika.metadata;

public interface OfficeOpenXMLExtended {
    public static final Property APPLICATION = null;
    public static final Property APP_VERSION = null;
    public static final Property COMMENTS = null;
    public static final Property COMPANY = null;
    public static final Property DOC_SECURITY = null;
    public static final Property DOC_SECURITY_STRING = null;
    public static final Property HIDDEN_SLIDES = null;
    public static final Property MANAGER = null;
    public static final String NAMESPACE_URI = "http://schemas.openxmlformats.org/officeDocument/2006/extended-properties/";
    public static final Property NOTES = null;
    public static final String PREFIX = "extended-properties";
    public static final Property PRESENTATION_FORMAT = null;
    public static final String SECURITY_LOCKED_FOR_ANNOTATIONS = "LockedForAnnotations";
    public static final String SECURITY_NONE = "None";
    public static final String SECURITY_PASSWORD_PROTECTED = "PasswordProtected";
    public static final String SECURITY_READ_ONLY_ENFORCED = "ReadOnlyEnforced";
    public static final String SECURITY_READ_ONLY_RECOMMENDED = "ReadOnlyRecommended";
    public static final String SECURITY_UNKNOWN = "Unknown";
    public static final Property TEMPLATE = null;
    public static final Property TOTAL_TIME = null;
    public static final String WORD_PROCESSING_NAMESPACE_URI = "http://schemas.openxmlformats.org/wordprocessingml/2006/main";
    public static final String WORD_PROCESSING_PREFIX = "w";

    static {
        OfficeOpenXMLExtended.TEMPLATE = Property.externalText("extended-properties:Template");
        OfficeOpenXMLExtended.MANAGER = Property.externalTextBag("extended-properties:Manager");
        OfficeOpenXMLExtended.COMPANY = Property.externalText("extended-properties:Company");
        OfficeOpenXMLExtended.PRESENTATION_FORMAT = Property.externalText("extended-properties:PresentationFormat");
        OfficeOpenXMLExtended.NOTES = Property.externalInteger("extended-properties:Notes");
        OfficeOpenXMLExtended.TOTAL_TIME = Property.externalInteger("extended-properties:TotalTime");
        OfficeOpenXMLExtended.HIDDEN_SLIDES = Property.externalInteger("extended-properties:HiddedSlides");
        OfficeOpenXMLExtended.APPLICATION = Property.externalText("extended-properties:Application");
        OfficeOpenXMLExtended.APP_VERSION = Property.externalText("extended-properties:AppVersion");
        OfficeOpenXMLExtended.DOC_SECURITY = Property.externalInteger("extended-properties:DocSecurity");
        OfficeOpenXMLExtended.DOC_SECURITY_STRING = Property.externalClosedChoise("extended-properties:DocSecurityString", new String[]{"None", "PasswordProtected", "ReadOnlyRecommended", "ReadOnlyEnforced", "LockedForAnnotations", "Unknown"});
        OfficeOpenXMLExtended.COMMENTS = Property.externalTextBag("w:Comments");
    }
}

