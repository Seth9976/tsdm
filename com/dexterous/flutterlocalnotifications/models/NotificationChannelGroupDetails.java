package com.dexterous.flutterlocalnotifications.models;

import g.a;
import java.io.Serializable;
import java.util.Map;

@a
public class NotificationChannelGroupDetails implements Serializable {
    private static final String DESCRIPTION = "description";
    private static final String ID = "id";
    private static final String NAME = "name";
    public String description;
    public String id;
    public String name;

    public static NotificationChannelGroupDetails from(Map map0) {
        NotificationChannelGroupDetails notificationChannelGroupDetails0 = new NotificationChannelGroupDetails();
        notificationChannelGroupDetails0.id = (String)map0.get("id");
        notificationChannelGroupDetails0.name = (String)map0.get("name");
        notificationChannelGroupDetails0.description = (String)map0.get("description");
        return notificationChannelGroupDetails0;
    }
}

