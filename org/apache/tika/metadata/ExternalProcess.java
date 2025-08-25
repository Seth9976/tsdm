package org.apache.tika.metadata;

public interface ExternalProcess {
    public static final Property EXIT_VALUE = null;
    public static final Property IS_TIMEOUT = null;
    public static final String PREFIX_EXTERNAL_META = "external-process";
    public static final Property STD_ERR;
    public static final Property STD_ERR_IS_TRUNCATED;
    public static final Property STD_ERR_LENGTH;
    public static final Property STD_OUT;
    public static final Property STD_OUT_IS_TRUNCATED;
    public static final Property STD_OUT_LENGTH;

    static {
        ExternalProcess.STD_OUT = Property.externalText("external-process:stdout");
        ExternalProcess.STD_ERR = Property.externalText("external-process:stderr");
        ExternalProcess.STD_OUT_IS_TRUNCATED = Property.externalBoolean("external-process:stdout-truncated");
        ExternalProcess.STD_ERR_IS_TRUNCATED = Property.externalBoolean("external-process:stderr-truncated");
        ExternalProcess.STD_OUT_LENGTH = Property.externalReal("external-process:stdout-length");
        ExternalProcess.STD_ERR_LENGTH = Property.externalReal("external-process:stderr-length");
        ExternalProcess.EXIT_VALUE = Property.externalInteger("external-process:exit-value");
        ExternalProcess.IS_TIMEOUT = Property.externalBoolean("external-process:timeout");
    }
}

