package org.apache.tika.metadata;

public interface AccessPermissions {
    public static final Property ASSEMBLE_DOCUMENT = null;
    public static final Property CAN_MODIFY = null;
    public static final Property CAN_MODIFY_ANNOTATIONS = null;
    public static final Property CAN_PRINT = null;
    public static final Property CAN_PRINT_FAITHFUL = null;
    public static final Property EXTRACT_CONTENT = null;
    public static final Property EXTRACT_FOR_ACCESSIBILITY = null;
    public static final Property FILL_IN_FORM = null;
    public static final String PREFIX = "access_permission:";

    static {
        AccessPermissions.CAN_MODIFY = Property.externalTextBag("access_permission:can_modify");
        AccessPermissions.EXTRACT_CONTENT = Property.externalText("access_permission:extract_content");
        AccessPermissions.EXTRACT_FOR_ACCESSIBILITY = Property.externalText("access_permission:extract_for_accessibility");
        AccessPermissions.ASSEMBLE_DOCUMENT = Property.externalText("access_permission:assemble_document");
        AccessPermissions.FILL_IN_FORM = Property.externalText("access_permission:fill_in_form");
        AccessPermissions.CAN_MODIFY_ANNOTATIONS = Property.externalText("access_permission:modify_annotations");
        AccessPermissions.CAN_PRINT = Property.externalText("access_permission:can_print");
        AccessPermissions.CAN_PRINT_FAITHFUL = Property.externalText("access_permission:can_print_faithful");
    }
}

