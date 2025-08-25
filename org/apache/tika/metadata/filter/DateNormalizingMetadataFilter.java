package org.apache.tika.metadata.filter;

import j..time.ZoneId;
import j..util.DesugarTimeZone;
import j..util.TimeZoneRetargetClass;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.TimeZone;
import org.apache.tika.config.Field;
import org.apache.tika.metadata.Metadata;
import org.apache.tika.metadata.Property.ValueType;
import org.apache.tika.metadata.Property;
import q3.b;
import q3.d;

public class DateNormalizingMetadataFilter extends MetadataFilter {
    private static final b LOGGER;
    private static TimeZone UTC;
    private TimeZone defaultTimeZone;

    static {
        DateNormalizingMetadataFilter.UTC = DesugarTimeZone.getTimeZone("UTC");
        DateNormalizingMetadataFilter.LOGGER = d.b(DateNormalizingMetadataFilter.class);
    }

    public DateNormalizingMetadataFilter() {
        this.defaultTimeZone = DateNormalizingMetadataFilter.UTC;
    }

    @Override  // org.apache.tika.metadata.filter.MetadataFilter
    public void filter(Metadata metadata0) {
        String[] arr_s = metadata0.names();
        SimpleDateFormat simpleDateFormat0 = null;
        SimpleDateFormat simpleDateFormat1 = null;
        for(int v = 0; v < arr_s.length; ++v) {
            Property property0 = Property.get(arr_s[v]);
            if(property0 != null && property0.getValueType().equals(ValueType.DATE)) {
                String s = metadata0.get(property0);
                if(!s.endsWith("Z")) {
                    if(simpleDateFormat0 == null) {
                        Locale locale0 = Locale.US;
                        simpleDateFormat0 = new SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss", locale0);
                        simpleDateFormat0.setTimeZone(this.defaultTimeZone);
                        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat("yyyy-MM-dd\'T\'HH:mm:ss\'Z\'", locale0);
                        simpleDateFormat2.setTimeZone(DateNormalizingMetadataFilter.UTC);
                        simpleDateFormat1 = simpleDateFormat2;
                    }
                    try {
                        metadata0.set(property0, simpleDateFormat1.format(simpleDateFormat0.parse(s)));
                    }
                    catch(ParseException unused_ex) {
                        DateNormalizingMetadataFilter.LOGGER.t("Couldn\'t convert date to default time zone: >" + s + "<");
                    }
                }
            }
        }
    }

    public String getDefaultTimeZone() {
        return TimeZoneRetargetClass.toZoneId(this.defaultTimeZone).toString();
    }

    @Field
    public void setDefaultTimeZone(String s) {
        this.defaultTimeZone = DesugarTimeZone.getTimeZone(ZoneId.of(s));
    }
}

