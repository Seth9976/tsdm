package org.apache.tika.metadata;

public interface MAPI {
    public static final Property ATTACH_CONTENT_ID = null;
    public static final Property ATTACH_CONTENT_LOCATION = null;
    public static final Property ATTACH_DISPLAY_NAME = null;
    public static final Property ATTACH_EXTENSION = null;
    public static final Property ATTACH_FILE_NAME = null;
    public static final Property ATTACH_LANGUAGE = null;
    public static final Property ATTACH_LONG_FILE_NAME = null;
    public static final Property ATTACH_LONG_PATH_NAME = null;
    public static final Property ATTACH_MIME = null;
    public static final Property BODY_TYPES_PROCESSED = null;
    public static final Property CONVERSATION_INDEX = null;
    public static final Property CONVERSATION_TOPIC = null;
    public static final Property FROM_REPRESENTING_EMAIL = null;
    public static final Property FROM_REPRESENTING_NAME = null;
    public static final Property IMPORTANCE = null;
    public static final Property INTERNET_MESSAGE_ID = null;
    public static final Property INTERNET_REFERENCES = null;
    public static final Property IN_REPLY_TO_ID = null;
    public static final Property IS_FLAGGED = null;
    public static final Property MESSAGE_CLASS = null;
    public static final Property MESSAGE_CLASS_RAW = null;
    public static final String PREFIX_MAPI_ATTACH_META = "mapi:attach:";
    public static final String PREFIX_MAPI_META = "mapi:";
    public static final String PREFIX_MAPI_PROPERTY = "mapi:property:";
    public static final Property PRIORTY;
    public static final Property RECIPIENTS_STRING;
    public static final Property SENT_BY_SERVER_TYPE;
    public static final Property SUBMISSION_ACCEPTED_AT_TIME;
    public static final Property SUBMISSION_ID;

    static {
        MAPI.MESSAGE_CLASS = Property.internalText("mapi:message-class");
        MAPI.MESSAGE_CLASS_RAW = Property.internalText("mapi:message-class-raw");
        MAPI.SENT_BY_SERVER_TYPE = Property.internalText("mapi:sent-by-server-type");
        MAPI.FROM_REPRESENTING_NAME = Property.internalText("mapi:from-representing-name");
        MAPI.FROM_REPRESENTING_EMAIL = Property.internalText("mapi:from-representing-email");
        MAPI.SUBMISSION_ACCEPTED_AT_TIME = Property.internalDate("mapi:msg-submission-accepted-at-time");
        MAPI.SUBMISSION_ID = Property.internalText("mapi:msg-submission-id");
        MAPI.INTERNET_MESSAGE_ID = Property.internalText("mapi:internet-message-id");
        MAPI.INTERNET_REFERENCES = Property.internalTextBag("mapi:internet-references");
        MAPI.CONVERSATION_TOPIC = Property.internalText("mapi:conversation-topic");
        MAPI.CONVERSATION_INDEX = Property.internalText("mapi:conversation-index");
        MAPI.IN_REPLY_TO_ID = Property.internalText("mapi:in-reply-to-id");
        MAPI.RECIPIENTS_STRING = Property.internalText("mapi:recipients-string");
        MAPI.IMPORTANCE = Property.internalInteger("mapi:importance");
        MAPI.PRIORTY = Property.internalInteger("mapi:priority");
        MAPI.IS_FLAGGED = Property.internalBoolean("mapi:is-flagged");
        MAPI.BODY_TYPES_PROCESSED = Property.internalTextBag("mapi:body-types-processed");
        MAPI.ATTACH_LONG_PATH_NAME = Property.internalText("mapi:attach:long-path-name");
        MAPI.ATTACH_LONG_FILE_NAME = Property.internalText("mapi:attach:long-file-name");
        MAPI.ATTACH_FILE_NAME = Property.internalText("mapi:attach:file-name");
        MAPI.ATTACH_CONTENT_ID = Property.internalText("mapi:attach:content-id");
        MAPI.ATTACH_CONTENT_LOCATION = Property.internalText("mapi:attach:content-location");
        MAPI.ATTACH_DISPLAY_NAME = Property.internalText("mapi:attach:display-name");
        MAPI.ATTACH_EXTENSION = Property.internalText("mapi:attach:extension");
        MAPI.ATTACH_MIME = Property.internalText("mapi:attach:mime");
        MAPI.ATTACH_LANGUAGE = Property.internalText("mapi:attach:language");
    }
}

