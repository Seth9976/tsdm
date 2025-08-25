package org.apache.tika.metadata;

public interface TikaCoreProperties {
    public static enum EmbeddedResourceType {
        INLINE,
        ATTACHMENT,
        MACRO,
        METADATA,
        FONT,
        THUMBNAIL,
        RENDERING,
        VERSION,
        ALTERNATE_FORMAT_CHUNK;

    }

    public static final Property ALTITUDE = null;
    public static final Property COMMENTS = null;
    public static final Property CONTAINER_EXCEPTION = null;
    public static final Property CONTENT_TYPE_HINT = null;
    public static final Property CONTENT_TYPE_PARSER_OVERRIDE = null;
    public static final Property CONTENT_TYPE_USER_OVERRIDE = null;
    public static final Property CONTRIBUTOR = null;
    public static final Property COVERAGE = null;
    public static final Property CREATED = null;
    public static final Property CREATOR = null;
    public static final Property CREATOR_TOOL = null;
    public static final Property DESCRIPTION = null;
    public static final Property DETECTED_ENCODING = null;
    public static final Property EMBEDDED_BYTES_EXCEPTION = null;
    public static final Property EMBEDDED_DEPTH = null;
    public static final Property EMBEDDED_EXCEPTION = null;
    public static final Property EMBEDDED_ID = null;
    public static final Property EMBEDDED_ID_PATH = null;
    public static final String EMBEDDED_RELATIONSHIP_ID = "embeddedRelationshipId";
    public static final Property EMBEDDED_RESOURCE_PATH = null;
    public static final Property EMBEDDED_RESOURCE_TYPE = null;
    public static final String EMBEDDED_RESOURCE_TYPE_KEY = "embeddedResourceType";
    public static final String EMBEDDED_STORAGE_CLASS_ID = "embeddedStorageClassId";
    public static final Property EMBEDDED_WARNING = null;
    public static final Property ENCODING_DETECTOR = null;
    public static final Property FINAL_EMBEDDED_RESOURCE_PATH = null;
    public static final Property FORMAT = null;
    public static final Property HAS_SIGNATURE = null;
    public static final Property IDENTIFIER = null;
    public static final Property IS_ENCRYPTED = null;
    public static final Property LANGUAGE = null;
    public static final Property LATITUDE = null;
    public static final Property LONGITUDE = null;
    public static final Property METADATA_DATE = null;
    public static final Property MODIFIED = null;
    public static final Property MODIFIER = null;
    public static final String NAMESPACE_PREFIX_DELIMITER = ":";
    public static final Property NUM_IMAGES = null;
    public static final Property ORIGINAL_RESOURCE_NAME = null;
    public static final Property PARSE_TIME_MILLIS = null;
    public static final Property PIPES_RESULT = null;
    public static final Property PRINT_DATE = null;
    public static final String PROTECTED = "protected";
    public static final Property PUBLISHER = null;
    public static final Property RATING = null;
    public static final Property RELATION = null;
    public static final String RESOURCE_NAME_KEY = "resourceName";
    public static final Property RIGHTS = null;
    public static final Property SIGNATURE_CONTACT_INFO = null;
    public static final Property SIGNATURE_DATE = null;
    public static final Property SIGNATURE_FILTER = null;
    public static final Property SIGNATURE_LOCATION = null;
    public static final Property SIGNATURE_NAME = null;
    public static final Property SIGNATURE_REASON = null;
    public static final Property SOURCE = null;
    public static final Property SOURCE_PATH = null;
    public static final Property SUBJECT = null;
    public static final Property TIKA_CONTENT = null;
    public static final Property TIKA_CONTENT_HANDLER = null;
    public static final Property TIKA_DETECTED_LANGUAGE = null;
    public static final Property TIKA_DETECTED_LANGUAGE_CONFIDENCE = null;
    public static final Property TIKA_DETECTED_LANGUAGE_CONFIDENCE_RAW = null;
    public static final Property TIKA_META_EXCEPTION_EMBEDDED_STREAM = null;
    public static final String TIKA_META_EXCEPTION_PREFIX = "X-TIKA:EXCEPTION:";
    public static final Property TIKA_META_EXCEPTION_WARNING = null;
    public static final String TIKA_META_PREFIX = "X-TIKA:";
    public static final String TIKA_META_WARN_PREFIX = "X-TIKA:WARN:";
    public static final Property TIKA_PARSED_BY;
    public static final Property TIKA_PARSED_BY_FULL_SET;
    public static final Property TITLE;
    public static final Property TRUNCATED_METADATA;
    public static final Property TYPE;
    public static final Property VERSION_COUNT;
    public static final Property VERSION_NUMBER;
    public static final Property WRITE_LIMIT_REACHED;

    static {
        TikaCoreProperties.EMBEDDED_DEPTH = Property.internalInteger("X-TIKA:embedded_depth");
        TikaCoreProperties.EMBEDDED_RESOURCE_PATH = Property.internalText("X-TIKA:embedded_resource_path");
        TikaCoreProperties.FINAL_EMBEDDED_RESOURCE_PATH = Property.internalText("X-TIKA:final_embedded_resource_path");
        TikaCoreProperties.EMBEDDED_ID_PATH = Property.internalText("X-TIKA:embedded_id_path");
        TikaCoreProperties.EMBEDDED_ID = Property.internalInteger("X-TIKA:embedded_id");
        TikaCoreProperties.PARSE_TIME_MILLIS = Property.internalText("X-TIKA:parse_time_millis");
        TikaCoreProperties.TIKA_CONTENT_HANDLER = Property.internalText("X-TIKA:content_handler");
        TikaCoreProperties.TIKA_CONTENT = Property.internalText("X-TIKA:content");
        TikaCoreProperties.CONTAINER_EXCEPTION = Property.internalText("X-TIKA:EXCEPTION:container_exception");
        TikaCoreProperties.EMBEDDED_EXCEPTION = Property.internalTextBag("X-TIKA:EXCEPTION:embedded_exception");
        TikaCoreProperties.EMBEDDED_BYTES_EXCEPTION = Property.internalTextBag("X-TIKA:EXCEPTION:embedded_bytes_exception");
        TikaCoreProperties.EMBEDDED_WARNING = Property.internalTextBag("X-TIKA:EXCEPTION:embedded_warning");
        TikaCoreProperties.WRITE_LIMIT_REACHED = Property.internalBoolean("X-TIKA:EXCEPTION:write_limit_reached");
        TikaCoreProperties.TIKA_META_EXCEPTION_WARNING = Property.internalTextBag("X-TIKA:EXCEPTION:warn");
        TikaCoreProperties.TRUNCATED_METADATA = Property.internalBoolean("X-TIKA:WARN:truncated_metadata");
        TikaCoreProperties.TIKA_META_EXCEPTION_EMBEDDED_STREAM = Property.internalTextBag("X-TIKA:EXCEPTION:embedded_stream_exception");
        TikaCoreProperties.TIKA_PARSED_BY = Property.internalTextBag("X-TIKA:Parsed-By");
        TikaCoreProperties.TIKA_PARSED_BY_FULL_SET = Property.internalTextBag("X-TIKA:Parsed-By-Full-Set");
        TikaCoreProperties.TIKA_DETECTED_LANGUAGE = Property.externalTextBag("X-TIKA:detected_language");
        TikaCoreProperties.TIKA_DETECTED_LANGUAGE_CONFIDENCE = Property.externalTextBag("X-TIKA:detected_language_confidence");
        TikaCoreProperties.TIKA_DETECTED_LANGUAGE_CONFIDENCE_RAW = Property.externalRealSeq("X-TIKA:detected_language_confidence_raw");
        TikaCoreProperties.ORIGINAL_RESOURCE_NAME = Property.internalTextBag("X-TIKA:origResourceName");
        TikaCoreProperties.SOURCE_PATH = Property.internalText("X-TIKA:sourcePath");
        TikaCoreProperties.CONTENT_TYPE_HINT = Property.internalText("Content-Type-Hint");
        TikaCoreProperties.CONTENT_TYPE_USER_OVERRIDE = Property.internalText("Content-Type-Override");
        TikaCoreProperties.CONTENT_TYPE_PARSER_OVERRIDE = Property.internalText("Content-Type-Parser-Override");
        TikaCoreProperties.FORMAT = DublinCore.FORMAT;
        TikaCoreProperties.IDENTIFIER = DublinCore.IDENTIFIER;
        TikaCoreProperties.CONTRIBUTOR = DublinCore.CONTRIBUTOR;
        TikaCoreProperties.COVERAGE = DublinCore.COVERAGE;
        TikaCoreProperties.CREATOR = DublinCore.CREATOR;
        TikaCoreProperties.MODIFIER = Office.LAST_AUTHOR;
        TikaCoreProperties.CREATOR_TOOL = XMP.CREATOR_TOOL;
        TikaCoreProperties.LANGUAGE = DublinCore.LANGUAGE;
        TikaCoreProperties.PUBLISHER = DublinCore.PUBLISHER;
        TikaCoreProperties.RELATION = DublinCore.RELATION;
        TikaCoreProperties.RIGHTS = DublinCore.RIGHTS;
        TikaCoreProperties.SOURCE = DublinCore.SOURCE;
        TikaCoreProperties.TYPE = DublinCore.TYPE;
        TikaCoreProperties.TITLE = DublinCore.TITLE;
        TikaCoreProperties.DESCRIPTION = DublinCore.DESCRIPTION;
        TikaCoreProperties.SUBJECT = DublinCore.SUBJECT;
        TikaCoreProperties.CREATED = DublinCore.CREATED;
        TikaCoreProperties.MODIFIED = DublinCore.MODIFIED;
        TikaCoreProperties.PRINT_DATE = Office.PRINT_DATE;
        TikaCoreProperties.METADATA_DATE = XMP.METADATA_DATE;
        TikaCoreProperties.LATITUDE = Geographic.LATITUDE;
        TikaCoreProperties.LONGITUDE = Geographic.LONGITUDE;
        TikaCoreProperties.ALTITUDE = Geographic.ALTITUDE;
        TikaCoreProperties.RATING = XMP.RATING;
        TikaCoreProperties.NUM_IMAGES = Property.internalInteger("imagereader:NumImages");
        TikaCoreProperties.COMMENTS = OfficeOpenXMLExtended.COMMENTS;
        TikaCoreProperties.EMBEDDED_RESOURCE_TYPE = Property.internalClosedChoise("embeddedResourceType", new String[]{"ATTACHMENT", "INLINE", "METADATA", "MACRO", "THUMBNAIL", "RENDERING"});
        TikaCoreProperties.HAS_SIGNATURE = Property.internalBoolean("hasSignature");
        TikaCoreProperties.SIGNATURE_NAME = Property.internalTextBag("signature:name");
        TikaCoreProperties.SIGNATURE_DATE = Property.internalDateBag("signature:date");
        TikaCoreProperties.SIGNATURE_LOCATION = Property.internalTextBag("signature:location");
        TikaCoreProperties.SIGNATURE_REASON = Property.internalTextBag("signature:reason");
        TikaCoreProperties.SIGNATURE_FILTER = Property.internalTextBag("signature:filter");
        TikaCoreProperties.SIGNATURE_CONTACT_INFO = Property.internalTextBag("signature:contact-info");
        TikaCoreProperties.IS_ENCRYPTED = Property.internalBoolean("X-TIKA:encrypted");
        TikaCoreProperties.DETECTED_ENCODING = Property.externalText("X-TIKA:detectedEncoding");
        TikaCoreProperties.ENCODING_DETECTOR = Property.externalText("X-TIKA:encodingDetector");
        TikaCoreProperties.VERSION_COUNT = Property.externalInteger("X-TIKA:versionCount");
        TikaCoreProperties.VERSION_NUMBER = Property.externalInteger("X-TIKA:versionNumber");
        TikaCoreProperties.PIPES_RESULT = Property.externalText("X-TIKA:pipes_result");
    }
}

