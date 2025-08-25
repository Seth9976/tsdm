package org.apache.tika.metadata;

public interface WordPerfect {
    public static final Property ENCRYPTED = null;
    public static final Property FILE_ID = null;
    public static final Property FILE_SIZE = null;
    public static final Property FILE_TYPE = null;
    public static final Property MAJOR_VERSION = null;
    public static final Property MINOR_VERSION = null;
    public static final Property PRODUCT_TYPE = null;
    public static final String WORDPERFECT_METADATA_NAME_PREFIX = "wordperfect";

    static {
        WordPerfect.FILE_SIZE = Property.internalText("wordperfect:FileSize");
        WordPerfect.FILE_ID = Property.internalText("wordperfect:FileId");
        WordPerfect.PRODUCT_TYPE = Property.internalInteger("wordperfect:ProductType");
        WordPerfect.FILE_TYPE = Property.internalInteger("wordperfect:FileType");
        WordPerfect.MAJOR_VERSION = Property.internalInteger("wordperfect:MajorVersion");
        WordPerfect.MINOR_VERSION = Property.internalInteger("wordperfect:MinorVersion");
        WordPerfect.ENCRYPTED = Property.internalBoolean("wordperfect:Encrypted");
    }
}

