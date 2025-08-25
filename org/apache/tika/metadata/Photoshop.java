package org.apache.tika.metadata;

public interface Photoshop {
    public static final Property AUTHORS_POSITION = null;
    public static final Property CAPTION_WRITER = null;
    public static final Property CATEGORY = null;
    public static final Property CITY = null;
    public static final Property COLOR_MODE = null;
    public static final Property COUNTRY = null;
    public static final Property CREDIT = null;
    public static final Property DATE_CREATED = null;
    public static final Property HEADLINE = null;
    public static final Property INSTRUCTIONS = null;
    public static final String NAMESPACE_URI_PHOTOSHOP = "http://ns.adobe.com/photoshop/1.0/";
    public static final String PREFIX_PHOTOSHOP = "photoshop";
    public static final Property SOURCE;
    public static final Property STATE;
    public static final Property SUPPLEMENTAL_CATEGORIES;
    public static final Property TRANSMISSION_REFERENCE;
    public static final Property URGENCY;
    public static final String[] _COLOR_MODE_CHOICES_INDEXED;

    static {
        Photoshop.AUTHORS_POSITION = Property.internalText("photoshop:AuthorsPosition");
        String[] arr_s = {"Bitmap", "Greyscale", "Indexed Colour", "RGB Color", "CMYK Colour", "Multi-Channel", "Duotone", "LAB Colour", "reserved", "reserved", "YCbCr Colour", "YCgCo Colour", "YCbCrK Colour"};
        Photoshop._COLOR_MODE_CHOICES_INDEXED = arr_s;
        Photoshop.COLOR_MODE = Property.internalClosedChoise("photoshop:ColorMode", arr_s);
        Photoshop.CAPTION_WRITER = Property.internalText("photoshop:CaptionWriter");
        Photoshop.CATEGORY = Property.internalText("photoshop:Category");
        Photoshop.CITY = Property.internalText("photoshop:City");
        Photoshop.COUNTRY = Property.internalText("photoshop:Country");
        Photoshop.CREDIT = Property.internalText("photoshop:Credit");
        Photoshop.DATE_CREATED = Property.internalDate("photoshop:DateCreated");
        Photoshop.HEADLINE = Property.internalText("photoshop:Headline");
        Photoshop.INSTRUCTIONS = Property.internalText("photoshop:Instructions");
        Photoshop.SOURCE = Property.internalText("photoshop:Source");
        Photoshop.STATE = Property.internalText("photoshop:State");
        Photoshop.SUPPLEMENTAL_CATEGORIES = Property.internalTextBag("photoshop:SupplementalCategories");
        Photoshop.TRANSMISSION_REFERENCE = Property.internalText("photoshop:TransmissionReference");
        Photoshop.URGENCY = Property.internalText("photoshop:Urgency");
    }
}

