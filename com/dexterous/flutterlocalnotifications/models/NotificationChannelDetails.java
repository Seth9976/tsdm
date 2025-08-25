package com.dexterous.flutterlocalnotifications.models;

import android.graphics.Color;
import g.a;
import java.io.Serializable;
import java.util.Map;

@a
public class NotificationChannelDetails implements Serializable {
    private static final String AUDIO_ATTRIBUTES_USAGE = "audioAttributesUsage";
    private static final String BYPASS_DND = "bypassDnd";
    private static final String CHANNEL_ACTION = "channelAction";
    private static final String DESCRIPTION = "description";
    private static final String ENABLE_LIGHTS = "enableLights";
    private static final String ENABLE_VIBRATION = "enableVibration";
    private static final String GROUP_ID = "groupId";
    private static final String ID = "id";
    private static final String IMPORTANCE = "importance";
    private static final String LED_COLOR_ALPHA = "ledColorAlpha";
    private static final String LED_COLOR_BLUE = "ledColorBlue";
    private static final String LED_COLOR_GREEN = "ledColorGreen";
    private static final String LED_COLOR_RED = "ledColorRed";
    private static final String NAME = "name";
    private static final String PLAY_SOUND = "playSound";
    private static final String SHOW_BADGE = "showBadge";
    private static final String SOUND = "sound";
    private static final String SOUND_SOURCE = "soundSource";
    private static final String VIBRATION_PATTERN = "vibrationPattern";
    public Integer audioAttributesUsage;
    public Boolean bypassDnd;
    public NotificationChannelAction channelAction;
    public String description;
    public Boolean enableLights;
    public Boolean enableVibration;
    public String groupId;
    public String id;
    public Integer importance;
    public Integer ledColor;
    public String name;
    public Boolean playSound;
    public Boolean showBadge;
    public String sound;
    public SoundSource soundSource;
    public long[] vibrationPattern;

    public static NotificationChannelDetails from(Map map0) {
        NotificationChannelDetails notificationChannelDetails0 = new NotificationChannelDetails();
        notificationChannelDetails0.id = (String)map0.get("id");
        notificationChannelDetails0.name = (String)map0.get("name");
        notificationChannelDetails0.description = (String)map0.get("description");
        notificationChannelDetails0.groupId = (String)map0.get("groupId");
        notificationChannelDetails0.importance = (Integer)map0.get("importance");
        notificationChannelDetails0.bypassDnd = (Boolean)map0.get("bypassDnd");
        notificationChannelDetails0.showBadge = (Boolean)map0.get("showBadge");
        NotificationChannelAction[] arr_notificationChannelAction = NotificationChannelAction.values();
        notificationChannelDetails0.channelAction = arr_notificationChannelAction[((int)(((Integer)map0.get("channelAction"))))];
        notificationChannelDetails0.enableVibration = (Boolean)map0.get("enableVibration");
        notificationChannelDetails0.vibrationPattern = (long[])map0.get("vibrationPattern");
        notificationChannelDetails0.playSound = (Boolean)map0.get("playSound");
        notificationChannelDetails0.sound = (String)map0.get("sound");
        notificationChannelDetails0.audioAttributesUsage = (Integer)map0.get("audioAttributesUsage");
        Integer integer0 = (Integer)map0.get("soundSource");
        if(integer0 != null) {
            notificationChannelDetails0.soundSource = SoundSource.values()[((int)integer0)];
        }
        Integer integer1 = (Integer)map0.get("ledColorAlpha");
        Integer integer2 = (Integer)map0.get("ledColorRed");
        Integer integer3 = (Integer)map0.get("ledColorGreen");
        Integer integer4 = (Integer)map0.get("ledColorBlue");
        if(integer1 != null && integer2 != null && integer3 != null && integer4 != null) {
            notificationChannelDetails0.ledColor = Color.argb(((int)integer1), ((int)integer2), ((int)integer3), ((int)integer4));
        }
        notificationChannelDetails0.enableLights = (Boolean)map0.get("enableLights");
        return notificationChannelDetails0;
    }

    public static NotificationChannelDetails fromNotificationDetails(NotificationDetails notificationDetails0) {
        NotificationChannelDetails notificationChannelDetails0 = new NotificationChannelDetails();
        notificationChannelDetails0.id = notificationDetails0.channelId;
        notificationChannelDetails0.name = notificationDetails0.channelName;
        notificationChannelDetails0.description = notificationDetails0.channelDescription;
        notificationChannelDetails0.importance = notificationDetails0.importance;
        notificationChannelDetails0.bypassDnd = notificationDetails0.channelBypassDnd;
        notificationChannelDetails0.showBadge = notificationDetails0.channelShowBadge;
        NotificationChannelAction notificationChannelAction0 = notificationDetails0.channelAction;
        notificationChannelDetails0.channelAction = notificationChannelAction0 == null ? NotificationChannelAction.CreateIfNotExists : notificationChannelAction0;
        notificationChannelDetails0.enableVibration = notificationDetails0.enableVibration;
        notificationChannelDetails0.vibrationPattern = notificationDetails0.vibrationPattern;
        notificationChannelDetails0.playSound = notificationDetails0.playSound;
        notificationChannelDetails0.sound = notificationDetails0.sound;
        notificationChannelDetails0.soundSource = notificationDetails0.soundSource;
        notificationChannelDetails0.audioAttributesUsage = notificationDetails0.audioAttributesUsage;
        notificationChannelDetails0.ledColor = notificationDetails0.ledColor;
        notificationChannelDetails0.enableLights = notificationDetails0.enableLights;
        return notificationChannelDetails0;
    }
}

