package org.apache.tika.metadata;

public interface DublinCore {
    public static final Property CONTRIBUTOR = null;
    public static final Property COVERAGE = null;
    public static final Property CREATED = null;
    public static final Property CREATOR = null;
    public static final Property DATE = null;
    public static final Property DESCRIPTION = null;
    public static final Property FORMAT = null;
    public static final Property IDENTIFIER = null;
    public static final Property LANGUAGE = null;
    public static final Property MODIFIED = null;
    public static final String NAMESPACE_URI_DC = "http://purl.org/dc/elements/1.1/";
    public static final String NAMESPACE_URI_DC_TERMS = "http://purl.org/dc/terms/";
    public static final String PREFIX_DC = "dc";
    public static final String PREFIX_DC_TERMS = "dcterms";
    public static final Property PUBLISHER;
    public static final Property RELATION;
    public static final Property RIGHTS;
    public static final Property SOURCE;
    public static final Property SUBJECT;
    public static final Property TITLE;
    public static final Property TYPE;

    static {
        DublinCore.FORMAT = Property.internalText("dc:format");
        DublinCore.IDENTIFIER = Property.internalText("dc:identifier");
        DublinCore.MODIFIED = Property.internalDate("dcterms:modified");
        DublinCore.CONTRIBUTOR = Property.internalTextBag("dc:contributor");
        DublinCore.COVERAGE = Property.internalText("dc:coverage");
        DublinCore.CREATOR = Property.internalTextBag("dc:creator");
        DublinCore.CREATED = Property.internalDate("dcterms:created");
        DublinCore.DATE = Property.internalDate("dc:date");
        DublinCore.DESCRIPTION = Property.internalText("dc:description");
        DublinCore.LANGUAGE = Property.internalText("dc:language");
        DublinCore.PUBLISHER = Property.internalText("dc:publisher");
        DublinCore.RELATION = Property.internalText("dc:relation");
        DublinCore.RIGHTS = Property.internalText("dc:rights");
        DublinCore.SOURCE = Property.internalText("dc:source");
        DublinCore.SUBJECT = Property.internalTextBag("dc:subject");
        DublinCore.TITLE = Property.internalText("dc:title");
        DublinCore.TYPE = Property.internalText("dc:type");
    }
}

