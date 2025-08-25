package org.apache.tika.metadata;

import j..util.Objects;
import java.io.Serializable;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.Map;
import java.util.Properties;
import java.util.TimeZone;
import org.apache.tika.metadata.writefilter.MetadataWriteFilter;
import org.apache.tika.utils.DateUtils;

public class Metadata implements Serializable, ClimateForcast, CreativeCommons, Geographic, HttpHeaders, Message, TIFF, TikaMimeKeys {
    private static final MetadataWriteFilter ACCEPT_ALL = null;
    private static final DateUtils DATE_UTILS = null;
    private Map metadata;
    private static final long serialVersionUID = 0x4E0C33657EEE179EL;
    private MetadataWriteFilter writeFilter;

    static {
        Metadata.ACCEPT_ALL = new MetadataWriteFilter() {
            @Override  // org.apache.tika.metadata.writefilter.MetadataWriteFilter
            public void add(String s, String s1, Map map0) {
                String[] arr_s = (String[])map0.get(s);
                if(arr_s == null) {
                    this.set(s, s1, map0);
                    return;
                }
                map0.put(s, this.appendValues(arr_s, s1));
            }

            private String[] appendValues(String[] arr_s, String s) {
                if(s == null) {
                    return arr_s;
                }
                String[] arr_s1 = new String[arr_s.length + 1];
                System.arraycopy(arr_s, 0, arr_s1, 0, arr_s.length);
                arr_s1[arr_s.length] = s;
                return arr_s1;
            }

            @Override  // org.apache.tika.metadata.writefilter.MetadataWriteFilter
            public void filterExisting(Map map0) {
            }

            @Override  // org.apache.tika.metadata.writefilter.MetadataWriteFilter
            public void set(String s, String s1, Map map0) {
                if(s1 != null) {
                    map0.put(s, new String[]{s1});
                    return;
                }
                map0.remove(s);
            }
        };
        Metadata.DATE_UTILS = new DateUtils();
    }

    public Metadata() {
        this.writeFilter = Metadata.ACCEPT_ALL;
        this.metadata = new HashMap();
    }

    private String[] _getValues(String s) {
        String[] arr_s = (String[])this.metadata.get(s);
        return arr_s == null ? new String[0] : arr_s;
    }

    public void add(String s, String s1) {
        this.writeFilter.add(s, s1, this.metadata);
    }

    public void add(String s, String[] arr_s) {
        if(((String[])this.metadata.get(s)) == null) {
            this.set(s, arr_s);
            return;
        }
        for(int v = 0; v < arr_s.length; ++v) {
            this.add(s, arr_s[v]);
        }
    }

    public void add(Property property0, int v) {
        PropertyType property$PropertyType0 = PropertyType.SEQ;
        if(property0.getPrimaryProperty().getPropertyType() != property$PropertyType0) {
            throw new PropertyTypeException(property$PropertyType0, property0.getPrimaryProperty().getPropertyType());
        }
        ValueType property$ValueType0 = ValueType.INTEGER;
        if(property0.getPrimaryProperty().getValueType() != property$ValueType0) {
            throw new PropertyTypeException(property$ValueType0, property0.getPrimaryProperty().getValueType());
        }
        this.add(property0, Integer.toString(v));
    }

    public void add(Property property0, String s) {
        if(property0 == null) {
            throw new NullPointerException("property must not be null");
        }
        if(property0.getPropertyType() == PropertyType.COMPOSITE) {
            this.add(property0.getPrimaryProperty(), s);
            if(property0.getSecondaryExtractProperties() != null) {
                Property[] arr_property = property0.getSecondaryExtractProperties();
                for(int v = 0; v < arr_property.length; ++v) {
                    this.add(arr_property[v], s);
                }
            }
            return;
        }
        if(((String[])this.metadata.get(property0.getName())) == null) {
            this.set(property0, s);
            return;
        }
        if(!property0.isMultiValuePermitted()) {
            throw new PropertyTypeException(property0.getName() + " : " + property0.getPropertyType());
        }
        this.add(property0.getName(), s);
    }

    public void add(Property property0, Calendar calendar0) {
        ValueType property$ValueType0 = ValueType.DATE;
        if(property0.getPrimaryProperty().getValueType() != property$ValueType0) {
            throw new PropertyTypeException(property$ValueType0, property0.getPrimaryProperty().getValueType());
        }
        this.add(property0, (calendar0 == null ? null : DateUtils.formatDate(calendar0)));
    }

    private static DateFormat createDateFormat(String s, TimeZone timeZone0) {
        DateFormat dateFormat0 = new SimpleDateFormat(s, new DateFormatSymbols(Locale.US));
        if(timeZone0 != null) {
            dateFormat0.setTimeZone(timeZone0);
        }
        return dateFormat0;
    }

    @Override
    public boolean equals(Object object0) {
        if(!(object0 instanceof Metadata)) {
            return false;
        }
        if(((Metadata)object0).size() != this.size()) {
            return false;
        }
        String[] arr_s = this.names();
        for(int v = 0; v < arr_s.length; ++v) {
            String s = arr_s[v];
            String[] arr_s1 = ((Metadata)object0)._getValues(s);
            String[] arr_s2 = this._getValues(s);
            if(arr_s1.length != arr_s2.length) {
                return false;
            }
            for(int v1 = 0; v1 < arr_s1.length; ++v1) {
                if(!arr_s1[v1].equals(arr_s2[v1])) {
                    return false;
                }
            }
        }
        return true;
    }

    public String get(String s) {
        String[] arr_s = (String[])this.metadata.get(s);
        return arr_s == null ? null : arr_s[0];
    }

    public String get(Property property0) {
        return this.get(property0.getName());
    }

    public Date getDate(Property property0) {
        if(property0.getPrimaryProperty().getPropertyType() != PropertyType.SIMPLE) {
            return null;
        }
        if(property0.getPrimaryProperty().getValueType() != ValueType.DATE) {
            return null;
        }
        String s = this.get(property0);
        return s == null ? null : Metadata.parseDate(s);
    }

    public Integer getInt(Property property0) {
        if(property0.getPrimaryProperty().getPropertyType() != PropertyType.SIMPLE) {
            return null;
        }
        if(property0.getPrimaryProperty().getValueType() != ValueType.INTEGER) {
            return null;
        }
        String s = this.get(property0);
        if(s == null) {
            return null;
        }
        try {
            return Integer.valueOf(s);
        }
        catch(NumberFormatException unused_ex) {
            return null;
        }
    }

    public int[] getIntValues(Property property0) {
        PropertyType property$PropertyType0 = PropertyType.SEQ;
        if(property0.getPrimaryProperty().getPropertyType() != property$PropertyType0) {
            throw new PropertyTypeException(property$PropertyType0, property0.getPrimaryProperty().getPropertyType());
        }
        ValueType property$ValueType0 = ValueType.INTEGER;
        if(property0.getPrimaryProperty().getValueType() != property$ValueType0) {
            throw new PropertyTypeException(property$ValueType0, property0.getPrimaryProperty().getValueType());
        }
        String[] arr_s = this.getValues(property0);
        int[] arr_v = new int[arr_s.length];
        for(int v = 0; v < arr_s.length; ++v) {
            arr_v[v] = Integer.parseInt(arr_s[v]);
        }
        return arr_v;
    }

    public long[] getLongValues(Property property0) {
        PropertyType property$PropertyType0 = PropertyType.SEQ;
        if(property0.getPrimaryProperty().getPropertyType() != property$PropertyType0) {
            throw new PropertyTypeException(property$PropertyType0, property0.getPrimaryProperty().getPropertyType());
        }
        ValueType property$ValueType0 = ValueType.REAL;
        if(property0.getPrimaryProperty().getValueType() != property$ValueType0) {
            throw new PropertyTypeException(property$ValueType0, property0.getPrimaryProperty().getValueType());
        }
        String[] arr_s = this.getValues(property0);
        long[] arr_v = new long[arr_s.length];
        for(int v = 0; v < arr_s.length; ++v) {
            arr_v[v] = Long.parseLong(arr_s[v]);
        }
        return arr_v;
    }

    private int getMetadataEntryHashCode(Map.Entry map$Entry0) {
        int v = Objects.hashCode(map$Entry0.getKey());
        return Arrays.hashCode(((Object[])map$Entry0.getValue())) ^ v;
    }

    public String[] getValues(String s) {
        return this._getValues(s);
    }

    public String[] getValues(Property property0) {
        return this._getValues(property0.getName());
    }

    @Override
    public int hashCode() {
        int v = 0;
        for(Object object0: this.metadata.entrySet()) {
            v += this.getMetadataEntryHashCode(((Map.Entry)object0));
        }
        return v;
    }

    public boolean isMultiValued(String s) {
        return this.metadata.get(s) != null && ((String[])this.metadata.get(s)).length > 1;
    }

    public boolean isMultiValued(Property property0) {
        return this.metadata.get(property0.getName()) != null && ((String[])this.metadata.get(property0.getName())).length > 1;
    }

    public String[] names() {
        return (String[])this.metadata.keySet().toArray(new String[0]);
    }

    private static Date parseDate(String s) {
        synchronized(Metadata.class) {
            return Metadata.DATE_UTILS.tryToParse(s);
        }
    }

    public void remove(String s) {
        this.metadata.remove(s);
    }

    public void set(String s, String s1) {
        this.writeFilter.set(s, s1, this.metadata);
    }

    public void set(String s, String[] arr_s) {
        if(arr_s != null) {
            this.metadata.remove(s);
            for(int v = 0; v < arr_s.length; ++v) {
                this.add(s, arr_s[v]);
            }
            return;
        }
        this.metadata.remove(s);
    }

    public void set(Property property0, double f) {
        ValueType property$ValueType0 = ValueType.REAL;
        if(property0.getPrimaryProperty().getValueType() != property$ValueType0 && property0.getPrimaryProperty().getValueType() != ValueType.RATIONAL) {
            throw new PropertyTypeException(property$ValueType0, property0.getPrimaryProperty().getValueType());
        }
        this.set(property0, Double.toString(f));
    }

    public void set(Property property0, int v) {
        PropertyType property$PropertyType0 = PropertyType.SIMPLE;
        if(property0.getPrimaryProperty().getPropertyType() != property$PropertyType0) {
            throw new PropertyTypeException(property$PropertyType0, property0.getPrimaryProperty().getPropertyType());
        }
        ValueType property$ValueType0 = ValueType.INTEGER;
        if(property0.getPrimaryProperty().getValueType() != property$ValueType0) {
            throw new PropertyTypeException(property$ValueType0, property0.getPrimaryProperty().getValueType());
        }
        this.set(property0, Integer.toString(v));
    }

    public void set(Property property0, long v) {
        PropertyType property$PropertyType0 = PropertyType.SIMPLE;
        if(property0.getPrimaryProperty().getPropertyType() != property$PropertyType0) {
            throw new PropertyTypeException(property$PropertyType0, property0.getPrimaryProperty().getPropertyType());
        }
        ValueType property$ValueType0 = ValueType.REAL;
        if(property0.getPrimaryProperty().getValueType() != property$ValueType0) {
            throw new PropertyTypeException(property$ValueType0, property0.getPrimaryProperty().getValueType());
        }
        this.set(property0, Long.toString(v));
    }

    public void set(Property property0, String s) {
        if(property0 == null) {
            throw new NullPointerException("property must not be null");
        }
        if(property0.getPropertyType() == PropertyType.COMPOSITE) {
            this.set(property0.getPrimaryProperty(), s);
            if(property0.getSecondaryExtractProperties() != null) {
                Property[] arr_property = property0.getSecondaryExtractProperties();
                for(int v = 0; v < arr_property.length; ++v) {
                    this.set(arr_property[v], s);
                }
            }
            return;
        }
        this.set(property0.getName(), s);
    }

    public void set(Property property0, Calendar calendar0) {
        PropertyType property$PropertyType0 = PropertyType.SIMPLE;
        if(property0.getPrimaryProperty().getPropertyType() != property$PropertyType0) {
            throw new PropertyTypeException(property$PropertyType0, property0.getPrimaryProperty().getPropertyType());
        }
        ValueType property$ValueType0 = ValueType.DATE;
        if(property0.getPrimaryProperty().getValueType() != property$ValueType0) {
            throw new PropertyTypeException(property$ValueType0, property0.getPrimaryProperty().getValueType());
        }
        this.set(property0, (calendar0 == null ? null : DateUtils.formatDate(calendar0)));
    }

    public void set(Property property0, Date date0) {
        PropertyType property$PropertyType0 = PropertyType.SIMPLE;
        if(property0.getPrimaryProperty().getPropertyType() != property$PropertyType0) {
            throw new PropertyTypeException(property$PropertyType0, property0.getPrimaryProperty().getPropertyType());
        }
        ValueType property$ValueType0 = ValueType.DATE;
        if(property0.getPrimaryProperty().getValueType() != property$ValueType0) {
            throw new PropertyTypeException(property$ValueType0, property0.getPrimaryProperty().getValueType());
        }
        this.set(property0, (date0 == null ? null : DateUtils.formatDate(date0)));
    }

    public void set(Property property0, boolean z) {
        PropertyType property$PropertyType0 = PropertyType.SIMPLE;
        if(property0.getPrimaryProperty().getPropertyType() != property$PropertyType0) {
            throw new PropertyTypeException(property$PropertyType0, property0.getPrimaryProperty().getPropertyType());
        }
        ValueType property$ValueType0 = ValueType.BOOLEAN;
        if(property0.getPrimaryProperty().getValueType() != property$ValueType0) {
            throw new PropertyTypeException(property$ValueType0, property0.getPrimaryProperty().getValueType());
        }
        this.set(property0, Boolean.toString(z));
    }

    public void set(Property property0, String[] arr_s) {
        if(property0 == null) {
            throw new NullPointerException("property must not be null");
        }
        if(property0.getPropertyType() == PropertyType.COMPOSITE) {
            this.set(property0.getPrimaryProperty(), arr_s);
            if(property0.getSecondaryExtractProperties() != null) {
                Property[] arr_property = property0.getSecondaryExtractProperties();
                for(int v = 0; v < arr_property.length; ++v) {
                    this.set(arr_property[v], arr_s);
                }
            }
            return;
        }
        this.set(property0.getName(), arr_s);
    }

    public void setAll(Properties properties0) {
        Enumeration enumeration0 = properties0.propertyNames();
        while(enumeration0.hasMoreElements()) {
            String s = (String)enumeration0.nextElement();
            this.metadata.put(s, new String[]{properties0.getProperty(s)});
        }
    }

    public void setMetadataWriteFilter(MetadataWriteFilter metadataWriteFilter0) {
        this.writeFilter = metadataWriteFilter0;
        metadataWriteFilter0.filterExisting(this.metadata);
    }

    public int size() {
        return this.metadata.size();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        String[] arr_s = this.names();
        for(int v = 0; v < arr_s.length; ++v) {
            String s = arr_s[v];
            String[] arr_s1 = this._getValues(s);
            for(int v1 = 0; v1 < arr_s1.length; ++v1) {
                String s1 = arr_s1[v1];
                if(stringBuilder0.length() > 0) {
                    stringBuilder0.append(" ");
                }
                stringBuilder0.append(s);
                stringBuilder0.append("=");
                stringBuilder0.append(s1);
            }
        }
        return stringBuilder0.toString();
    }
}

