package org.apache.tika.metadata;

public interface TIFF {
    public static final Property BITS_PER_SAMPLE;
    public static final Property EQUIPMENT_MAKE;
    public static final Property EQUIPMENT_MODEL;
    public static final Property EXIF_PAGE_COUNT;
    public static final Property EXPOSURE_TIME;
    public static final Property FLASH_FIRED;
    public static final Property FOCAL_LENGTH;
    public static final Property F_NUMBER;
    public static final Property IMAGE_LENGTH;
    public static final Property IMAGE_WIDTH;
    public static final Property ISO_SPEED_RATINGS;
    public static final Property ORIENTATION;
    public static final Property ORIGINAL_DATE;
    public static final Property RESOLUTION_HORIZONTAL;
    public static final Property RESOLUTION_UNIT;
    public static final Property RESOLUTION_VERTICAL;
    public static final Property SAMPLES_PER_PIXEL;
    public static final Property SOFTWARE;

    static {
        TIFF.BITS_PER_SAMPLE = Property.internalIntegerSequence("tiff:BitsPerSample");
        TIFF.IMAGE_LENGTH = Property.internalInteger("tiff:ImageLength");
        TIFF.IMAGE_WIDTH = Property.internalInteger("tiff:ImageWidth");
        TIFF.SAMPLES_PER_PIXEL = Property.internalInteger("tiff:SamplesPerPixel");
        TIFF.FLASH_FIRED = Property.internalBoolean("exif:Flash");
        TIFF.EXPOSURE_TIME = Property.internalRational("exif:ExposureTime");
        TIFF.F_NUMBER = Property.internalRational("exif:FNumber");
        TIFF.FOCAL_LENGTH = Property.internalRational("exif:FocalLength");
        TIFF.ISO_SPEED_RATINGS = Property.internalIntegerSequence("exif:IsoSpeedRatings");
        TIFF.EQUIPMENT_MAKE = Property.internalText("tiff:Make");
        TIFF.EQUIPMENT_MODEL = Property.internalText("tiff:Model");
        TIFF.SOFTWARE = Property.internalText("tiff:Software");
        TIFF.ORIENTATION = Property.internalClosedChoise("tiff:Orientation", new String[]{"1", "2", "3", "4", "5", "6", "7", "8"});
        TIFF.RESOLUTION_HORIZONTAL = Property.internalRational("tiff:XResolution");
        TIFF.RESOLUTION_VERTICAL = Property.internalRational("tiff:YResolution");
        TIFF.RESOLUTION_UNIT = Property.internalClosedChoise("tiff:ResolutionUnit", new String[]{"Inch", "cm"});
        TIFF.ORIGINAL_DATE = Property.internalDate("exif:DateTimeOriginal");
        TIFF.EXIF_PAGE_COUNT = Property.externalInteger("exif:PageCount");
    }
}

