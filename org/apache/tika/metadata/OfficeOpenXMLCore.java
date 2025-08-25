package org.apache.tika.metadata;

public interface OfficeOpenXMLCore {
    public static final Property CATEGORY = null;
    public static final Property CONTENT_STATUS = null;
    public static final Property LAST_MODIFIED_BY = null;
    public static final Property LAST_PRINTED = null;
    public static final String NAMESPACE_URI = "http://schemas.openxmlformats.org/package/2006/metadata/core-properties/";
    public static final String PREFIX = "cp";
    public static final Property REVISION;
    @Deprecated
    public static final Property SUBJECT;
    public static final Property VERSION;

    static {
        OfficeOpenXMLCore.CATEGORY = Property.externalText("cp:category");
        OfficeOpenXMLCore.CONTENT_STATUS = Property.externalText("cp:contentStatus");
        OfficeOpenXMLCore.LAST_MODIFIED_BY = Property.externalText("cp:lastModifiedBy");
        OfficeOpenXMLCore.LAST_PRINTED = Property.externalDate("cp:lastPrinted");
        OfficeOpenXMLCore.REVISION = Property.externalText("cp:revision");
        OfficeOpenXMLCore.VERSION = Property.externalText("cp:version");
        OfficeOpenXMLCore.SUBJECT = Property.composite(Property.externalText("cp:subject"), new Property[]{DublinCore.SUBJECT});
    }
}

