package org.apache.tika.metadata;

public interface QuattroPro {
    public static final Property BUILD = null;
    public static final Property ID = null;
    public static final Property LOWEST_VERSION = null;
    public static final String QUATTROPRO_METADATA_NAME_PREFIX = "wordperfect";
    public static final Property VERSION;

    static {
        QuattroPro.ID = Property.internalText("wordperfect:Id");
        QuattroPro.VERSION = Property.internalInteger("wordperfect:Version");
        QuattroPro.BUILD = Property.internalInteger("wordperfect:Build");
        QuattroPro.LOWEST_VERSION = Property.internalInteger("wordperfect:LowestVersion");
    }
}

