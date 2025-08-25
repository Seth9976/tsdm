package org.apache.tika.metadata;

import j..util.DesugarCollections;
import j..util.concurrent.ConcurrentHashMap;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeSet;

public final class Property implements Comparable {
    public static enum PropertyType {
        SIMPLE,
        STRUCTURE,
        BAG,
        SEQ,
        ALT,
        COMPOSITE;

    }

    public static enum ValueType {
        BOOLEAN,
        OPEN_CHOICE,
        CLOSED_CHOICE,
        DATE,
        INTEGER,
        LOCALE,
        MIME_TYPE,
        PROPER_NAME,
        RATIONAL,
        REAL,
        TEXT,
        URI,
        URL,
        XPATH,
        PROPERTY;

    }

    private static final Map PROPERTIES;
    private final Set choices;
    private final boolean internal;
    private final String name;
    private final Property primaryProperty;
    private final PropertyType propertyType;
    private final Property[] secondaryExtractProperties;
    private final ValueType valueType;

    static {
        Property.PROPERTIES = new ConcurrentHashMap();
    }

    private Property(String s, boolean z, PropertyType property$PropertyType0, ValueType property$ValueType0) {
        this(s, z, property$PropertyType0, property$ValueType0, null);
    }

    private Property(String s, boolean z, PropertyType property$PropertyType0, ValueType property$ValueType0, String[] arr_s) {
        this(s, z, property$PropertyType0, property$ValueType0, arr_s, null, null);
    }

    private Property(String s, boolean z, PropertyType property$PropertyType0, ValueType property$ValueType0, String[] arr_s, Property property0, Property[] arr_property) {
        this.name = s;
        this.internal = z;
        this.propertyType = property$PropertyType0;
        this.valueType = property$ValueType0;
        this.choices = arr_s == null ? null : DesugarCollections.unmodifiableSet(new HashSet(Arrays.asList(((String[])arr_s.clone()))));
        if(property0 != null) {
            this.primaryProperty = property0;
            this.secondaryExtractProperties = arr_property;
            return;
        }
        this.primaryProperty = this;
        this.secondaryExtractProperties = null;
        synchronized(Property.PROPERTIES) {
            Property.PROPERTIES.put(s, this);
        }
    }

    private Property(String s, boolean z, ValueType property$ValueType0) {
        this(s, z, PropertyType.SIMPLE, property$ValueType0, null);
    }

    private Property(String s, boolean z, ValueType property$ValueType0, String[] arr_s) {
        this(s, z, PropertyType.SIMPLE, property$ValueType0, arr_s);
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((Property)object0));
    }

    public int compareTo(Property property0) {
        return this.name.compareTo(property0.name);
    }

    public static Property composite(Property property0, Property[] arr_property) {
        if(property0 == null) {
            throw new NullPointerException("primaryProperty must not be null");
        }
        if(property0.getPropertyType() == PropertyType.COMPOSITE) {
            throw new PropertyTypeException(property0.getPropertyType());
        }
        if(arr_property != null) {
            for(int v = 0; v < arr_property.length; ++v) {
                Property property1 = arr_property[v];
                if(property1.getPropertyType() == PropertyType.COMPOSITE) {
                    throw new PropertyTypeException(property1.getPropertyType());
                }
            }
        }
        if(property0.getChoices() != null) {
            String[] arr_s = (String[])property0.getChoices().toArray(new String[0]);
            return new Property(property0.getName(), property0.isInternal(), PropertyType.COMPOSITE, ValueType.PROPERTY, arr_s, property0, arr_property);
        }
        return new Property(property0.getName(), property0.isInternal(), PropertyType.COMPOSITE, ValueType.PROPERTY, null, property0, arr_property);
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        return object0 instanceof Property && this.name.equals(((Property)object0).name);
    }

    public static Property externalBoolean(String s) {
        return new Property(s, false, ValueType.BOOLEAN);
    }

    public static Property externalBooleanSeq(String s) {
        return new Property(s, false, PropertyType.SEQ, ValueType.BOOLEAN);
    }

    public static Property externalClosedChoise(String s, String[] arr_s) {
        return new Property(s, false, ValueType.CLOSED_CHOICE, arr_s);
    }

    public static Property externalDate(String s) {
        return new Property(s, false, ValueType.DATE);
    }

    public static Property externalInteger(String s) {
        return new Property(s, false, ValueType.INTEGER);
    }

    public static Property externalOpenChoise(String s, String[] arr_s) {
        return new Property(s, false, ValueType.OPEN_CHOICE, arr_s);
    }

    public static Property externalReal(String s) {
        return new Property(s, false, ValueType.REAL);
    }

    public static Property externalRealSeq(String s) {
        return new Property(s, false, PropertyType.SEQ, ValueType.REAL);
    }

    public static Property externalText(String s) {
        return new Property(s, false, ValueType.TEXT);
    }

    public static Property externalTextBag(String s) {
        return new Property(s, false, PropertyType.BAG, ValueType.TEXT);
    }

    public static Property get(String s) {
        return (Property)Property.PROPERTIES.get(s);
    }

    public Set getChoices() {
        return this.choices;
    }

    public String getName() {
        return this.name;
    }

    public Property getPrimaryProperty() {
        return this.primaryProperty;
    }

    public static SortedSet getProperties(String s) {
        SortedSet sortedSet0 = new TreeSet();
        Map map0 = Property.PROPERTIES;
        synchronized(map0) {
            for(Object object0: map0.entrySet()) {
                Map.Entry map$Entry0 = (Map.Entry)object0;
                if(((String)map$Entry0.getKey()).startsWith(s + ":")) {
                    ((TreeSet)sortedSet0).add(((Property)map$Entry0.getValue()));
                }
            }
            return sortedSet0;
        }
    }

    public static PropertyType getPropertyType(String s) {
        Property property0 = (Property)Property.PROPERTIES.get(s);
        return property0 == null ? null : property0.getPropertyType();
    }

    public PropertyType getPropertyType() {
        return this.propertyType;
    }

    public Property[] getSecondaryExtractProperties() {
        return this.secondaryExtractProperties;
    }

    public ValueType getValueType() {
        return this.valueType;
    }

    @Override
    public int hashCode() {
        return this.name.hashCode();
    }

    public static Property internalBoolean(String s) {
        return new Property(s, true, ValueType.BOOLEAN);
    }

    public static Property internalClosedChoise(String s, String[] arr_s) {
        return new Property(s, true, ValueType.CLOSED_CHOICE, arr_s);
    }

    public static Property internalDate(String s) {
        return new Property(s, true, ValueType.DATE);
    }

    public static Property internalDateBag(String s) {
        return new Property(s, true, PropertyType.BAG, ValueType.DATE);
    }

    public static Property internalInteger(String s) {
        return new Property(s, true, ValueType.INTEGER);
    }

    public static Property internalIntegerSequence(String s) {
        return new Property(s, true, PropertyType.SEQ, ValueType.INTEGER);
    }

    public static Property internalOpenChoise(String s, String[] arr_s) {
        return new Property(s, true, ValueType.OPEN_CHOICE, arr_s);
    }

    public static Property internalRational(String s) {
        return new Property(s, true, ValueType.RATIONAL);
    }

    public static Property internalReal(String s) {
        return new Property(s, true, ValueType.REAL);
    }

    public static Property internalText(String s) {
        return new Property(s, true, ValueType.TEXT);
    }

    public static Property internalTextBag(String s) {
        return new Property(s, true, PropertyType.BAG, ValueType.TEXT);
    }

    public static Property internalURI(String s) {
        return new Property(s, true, ValueType.URI);
    }

    public boolean isExternal() {
        return !this.internal;
    }

    public boolean isInternal() {
        return this.internal;
    }

    public boolean isMultiValuePermitted() {
        PropertyType property$PropertyType0 = this.propertyType;
        if(property$PropertyType0 != PropertyType.BAG && property$PropertyType0 != PropertyType.SEQ && property$PropertyType0 != PropertyType.ALT) {
            return property$PropertyType0 == PropertyType.COMPOSITE ? this.primaryProperty.isMultiValuePermitted() : false;
        }
        return true;
    }
}

