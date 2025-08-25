package org.apache.tika.metadata;

public interface Database {
    public static final Property COLUMN_COUNT = null;
    public static final Property COLUMN_NAME = null;
    public static final String PREFIX = "database:";
    public static final Property ROW_COUNT;
    public static final Property TABLE_NAME;

    static {
        Database.TABLE_NAME = Property.externalTextBag("database:table_name");
        Database.ROW_COUNT = Property.externalInteger("database:row_count");
        Database.COLUMN_COUNT = Property.externalInteger("database:column_count");
        Database.COLUMN_NAME = Property.externalTextBag("database:column_name");
    }
}

