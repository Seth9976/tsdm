package com.dexterous.flutterlocalnotifications.models;

import g.a;
import java.io.Serializable;

@a
public class PersonDetails implements Serializable {
    public Boolean bot;
    public Object icon;
    public IconSource iconBitmapSource;
    public Boolean important;
    public String key;
    public String name;
    public String uri;

    public PersonDetails(Boolean boolean0, Object object0, IconSource iconSource0, Boolean boolean1, String s, String s1, String s2) {
        this.bot = boolean0;
        this.icon = object0;
        this.iconBitmapSource = iconSource0;
        this.important = boolean1;
        this.key = s;
        this.name = s1;
        this.uri = s2;
    }
}

