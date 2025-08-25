package org.apache.tika.metadata;

public interface FileSystem {
    public static final Property ACCESSED = null;
    public static final Property CREATED = null;
    public static final Property MODIFIED = null;
    public static final String PREFIX = "fs:";

    static {
        FileSystem.CREATED = Property.externalDate("fs:created");
        FileSystem.MODIFIED = Property.externalDate("fs:modified");
        FileSystem.ACCESSED = Property.externalDate("fs:accessed");
    }
}

