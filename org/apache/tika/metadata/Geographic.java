package org.apache.tika.metadata;

public interface Geographic {
    public static final Property ALTITUDE;
    public static final Property LATITUDE;
    public static final Property LONGITUDE;

    static {
        Geographic.LATITUDE = Property.internalReal("geo:lat");
        Geographic.LONGITUDE = Property.internalReal("geo:long");
        Geographic.ALTITUDE = Property.internalReal("geo:alt");
    }
}

