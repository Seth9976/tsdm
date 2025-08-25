package org.apache.tika.metadata;

public interface PST {
    public static final Property DESCRIPTOR_NODE_ID = null;
    public static final Property IS_VALID = null;
    public static final Property PST_FOLDER_PATH = null;
    public static final String PST_PREFIX = "pst:";

    static {
        PST.PST_FOLDER_PATH = Property.internalText("pst:folderPath");
        PST.DESCRIPTOR_NODE_ID = Property.internalText("pst:discriptorNodeId");
        PST.IS_VALID = Property.internalBoolean("pst:isValid");
    }
}

