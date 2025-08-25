package com.dexterous.flutterlocalnotifications.models;

import g.a;
import java.io.Serializable;

@a
public class MessageDetails implements Serializable {
    public String dataMimeType;
    public String dataUri;
    public PersonDetails person;
    public String text;
    public Long timestamp;

    public MessageDetails(String s, Long long0, PersonDetails personDetails0, String s1, String s2) {
        this.text = s;
        this.timestamp = long0;
        this.person = personDetails0;
        this.dataMimeType = s1;
        this.dataUri = s2;
    }
}

