package org.apache.tika.metadata;

public final class PropertyTypeException extends IllegalArgumentException {
    public PropertyTypeException(String s) {
        super(s);
    }

    public PropertyTypeException(PropertyType property$PropertyType0) {
        super((property$PropertyType0 == PropertyType.COMPOSITE ? "Composite Properties must not include other Composite Properties as either Primary or Secondary" : property$PropertyType0 + " is not supported"));
    }

    public PropertyTypeException(PropertyType property$PropertyType0, PropertyType property$PropertyType1) {
        super("Expected a property of type " + property$PropertyType0 + ", but received " + property$PropertyType1);
    }

    public PropertyTypeException(ValueType property$ValueType0, ValueType property$ValueType1) {
        super("Expected a property with a " + property$ValueType0 + " value, but received a " + property$ValueType1);
    }
}

