package com.dexterous.flutterlocalnotifications.models;

import android.graphics.Color;
import android.os.Build.VERSION;
import com.dexterous.flutterlocalnotifications.models.styles.BigPictureStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.BigTextStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.DefaultStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.InboxStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.MessagingStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.StyleInformation;
import g.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import n1.m;
import w0.b;

@a
public class NotificationDetails implements Serializable {
    private static final String ACTIONS = "actions";
    private static final String ADDITIONAL_FLAGS = "additionalFlags";
    private static final String AUDIO_ATTRIBUTES_USAGE = "audioAttributesUsage";
    private static final String AUTO_CANCEL = "autoCancel";
    private static final String BIG_PICTURE = "bigPicture";
    private static final String BIG_PICTURE_BITMAP_SOURCE = "bigPictureBitmapSource";
    private static final String BIG_TEXT = "bigText";
    private static final String BODY = "body";
    private static final String BOT = "bot";
    private static final String CALLED_AT = "calledAt";
    private static final String CATEGORY = "category";
    private static final String CHANNEL_ACTION = "channelAction";
    private static final String CHANNEL_BYPASS_DND = "channelBypassDnd";
    private static final String CHANNEL_DESCRIPTION = "channelDescription";
    private static final String CHANNEL_ID = "channelId";
    private static final String CHANNEL_NAME = "channelName";
    private static final String CHANNEL_SHOW_BADGE = "channelShowBadge";
    private static final String CHRONOMETER_COUNT_DOWN = "chronometerCountDown";
    private static final String COLORIZED = "colorized";
    private static final String COLOR_ALPHA = "colorAlpha";
    private static final String COLOR_BLUE = "colorBlue";
    private static final String COLOR_GREEN = "colorGreen";
    private static final String COLOR_RED = "colorRed";
    private static final String CONTENT_TITLE = "contentTitle";
    private static final String CONVERSATION_TITLE = "conversationTitle";
    private static final String DATA_MIME_TYPE = "dataMimeType";
    private static final String DATA_URI = "dataUri";
    private static final String DAY = "day";
    private static final String ENABLE_LIGHTS = "enableLights";
    private static final String ENABLE_VIBRATION = "enableVibration";
    private static final String FULL_SCREEN_INTENT = "fullScreenIntent";
    private static final String GROUP_ALERT_BEHAVIOR = "groupAlertBehavior";
    private static final String GROUP_CONVERSATION = "groupConversation";
    private static final String GROUP_KEY = "groupKey";
    private static final String HIDE_EXPANDED_LARGE_ICON = "hideExpandedLargeIcon";
    private static final String HTML_FORMAT_BIG_TEXT = "htmlFormatBigText";
    private static final String HTML_FORMAT_CONTENT = "htmlFormatContent";
    private static final String HTML_FORMAT_CONTENT_TITLE = "htmlFormatContentTitle";
    private static final String HTML_FORMAT_LINES = "htmlFormatLines";
    private static final String HTML_FORMAT_SUMMARY_TEXT = "htmlFormatSummaryText";
    private static final String HTML_FORMAT_TITLE = "htmlFormatTitle";
    private static final String ICON = "icon";
    private static final String ICON_SOURCE = "iconSource";
    private static final String ID = "id";
    private static final String IMPORTANCE = "importance";
    private static final String IMPORTANT = "important";
    private static final String INDETERMINATE = "indeterminate";
    private static final String KEY = "key";
    private static final String LARGE_ICON = "largeIcon";
    private static final String LARGE_ICON_BITMAP_SOURCE = "largeIconBitmapSource";
    private static final String LED_COLOR_ALPHA = "ledColorAlpha";
    private static final String LED_COLOR_BLUE = "ledColorBlue";
    private static final String LED_COLOR_GREEN = "ledColorGreen";
    private static final String LED_COLOR_RED = "ledColorRed";
    private static final String LED_OFF_MS = "ledOffMs";
    private static final String LED_ON_MS = "ledOnMs";
    private static final String LINES = "lines";
    private static final String MATCH_DATE_TIME_COMPONENTS = "matchDateTimeComponents";
    private static final String MAX_PROGRESS = "maxProgress";
    private static final String MESSAGES = "messages";
    private static final String MILLISECONDS_SINCE_EPOCH = "millisecondsSinceEpoch";
    private static final String NAME = "name";
    private static final String NUMBER = "number";
    private static final String ONGOING = "ongoing";
    private static final String ONLY_ALERT_ONCE = "onlyAlertOnce";
    private static final String PAYLOAD = "payload";
    private static final String PERSON = "person";
    private static final String PLATFORM_SPECIFICS = "platformSpecifics";
    private static final String PLAY_SOUND = "playSound";
    private static final String PRIORITY = "priority";
    private static final String PROGRESS = "progress";
    private static final String REPEAT_INTERVAL = "repeatInterval";
    private static final String REPEAT_INTERVAL_MILLISECONDS = "repeatIntervalMilliseconds";
    private static final String REPEAT_TIME = "repeatTime";
    private static final String SCHEDULED_DATE_TIME = "scheduledDateTime";
    private static final String SCHEDULED_NOTIFICATION_REPEAT_FREQUENCY = "scheduledNotificationRepeatFrequency";
    private static final String SCHEDULE_MODE = "scheduleMode";
    private static final String SET_AS_GROUP_SUMMARY = "setAsGroupSummary";
    private static final String SHORTCUT_ID = "shortcutId";
    private static final String SHOW_PROGRESS = "showProgress";
    private static final String SHOW_WHEN = "showWhen";
    private static final String SILENT = "silent";
    private static final String SOUND = "sound";
    private static final String SOUND_SOURCE = "soundSource";
    private static final String STYLE = "style";
    private static final String STYLE_INFORMATION = "styleInformation";
    private static final String SUB_TEXT = "subText";
    private static final String SUMMARY_TEXT = "summaryText";
    private static final String TAG = "tag";
    private static final String TEXT = "text";
    private static final String TICKER = "ticker";
    private static final String TIMEOUT_AFTER = "timeoutAfter";
    private static final String TIMESTAMP = "timestamp";
    private static final String TIME_ZONE_NAME = "timeZoneName";
    private static final String TITLE = "title";
    private static final String URI = "uri";
    private static final String USES_CHRONOMETER = "usesChronometer";
    private static final String VIBRATION_PATTERN = "vibrationPattern";
    private static final String VISIBILITY = "visibility";
    private static final String WHEN = "when";
    public List actions;
    public int[] additionalFlags;
    public Integer audioAttributesUsage;
    public Boolean autoCancel;
    public String body;
    public Long calledAt;
    public String category;
    public NotificationChannelAction channelAction;
    public Boolean channelBypassDnd;
    public String channelDescription;
    public String channelId;
    public String channelName;
    public Boolean channelShowBadge;
    public Boolean chronometerCountDown;
    public Integer color;
    public Boolean colorized;
    public Integer day;
    public Boolean enableLights;
    public Boolean enableVibration;
    public Boolean fullScreenIntent;
    public Integer groupAlertBehavior;
    public String groupKey;
    public String icon;
    public Integer iconResourceId;
    public Integer id;
    public Integer importance;
    public Boolean indeterminate;
    public Object largeIcon;
    public BitmapSource largeIconBitmapSource;
    public Integer ledColor;
    public Integer ledOffMs;
    public Integer ledOnMs;
    public DateTimeComponents matchDateTimeComponents;
    public Integer maxProgress;
    public Long millisecondsSinceEpoch;
    public Integer number;
    public Boolean ongoing;
    public Boolean onlyAlertOnce;
    public String payload;
    public Boolean playSound;
    public Integer priority;
    public Integer progress;
    public RepeatInterval repeatInterval;
    public Integer repeatIntervalMilliseconds;
    public Time repeatTime;
    @b(alternate = {"allowWhileIdle"}, value = "scheduleMode")
    public ScheduleMode scheduleMode;
    public String scheduledDateTime;
    public ScheduledNotificationRepeatFrequency scheduledNotificationRepeatFrequency;
    public Boolean setAsGroupSummary;
    public String shortcutId;
    public Boolean showProgress;
    public Boolean showWhen;
    public Boolean silent;
    public String sound;
    public SoundSource soundSource;
    public NotificationStyle style;
    public StyleInformation styleInformation;
    public String subText;
    public String tag;
    public String ticker;
    public String timeZoneName;
    public Long timeoutAfter;
    public String title;
    public Boolean usesChronometer;
    public long[] vibrationPattern;
    public Integer visibility;
    public Long when;

    public NotificationDetails() {
        this.channelId = "Default_Channel_Id";
    }

    public static NotificationDetails from(Map map0) {
        NotificationDetails notificationDetails0 = new NotificationDetails();
        notificationDetails0.payload = (String)map0.get("payload");
        notificationDetails0.id = (Integer)map0.get("id");
        notificationDetails0.title = (String)map0.get("title");
        notificationDetails0.body = (String)map0.get("body");
        notificationDetails0.scheduledDateTime = (String)map0.get("scheduledDateTime");
        notificationDetails0.timeZoneName = (String)map0.get("timeZoneName");
        if(map0.containsKey("scheduledNotificationRepeatFrequency")) {
            ScheduledNotificationRepeatFrequency[] arr_scheduledNotificationRepeatFrequency = ScheduledNotificationRepeatFrequency.values();
            notificationDetails0.scheduledNotificationRepeatFrequency = arr_scheduledNotificationRepeatFrequency[((int)(((Integer)map0.get("scheduledNotificationRepeatFrequency"))))];
        }
        if(map0.containsKey("matchDateTimeComponents")) {
            DateTimeComponents[] arr_dateTimeComponents = DateTimeComponents.values();
            notificationDetails0.matchDateTimeComponents = arr_dateTimeComponents[((int)(((Integer)map0.get("matchDateTimeComponents"))))];
        }
        if(map0.containsKey("millisecondsSinceEpoch")) {
            notificationDetails0.millisecondsSinceEpoch = (Long)map0.get("millisecondsSinceEpoch");
        }
        if(map0.containsKey("calledAt")) {
            notificationDetails0.calledAt = (Long)map0.get("calledAt");
        }
        if(map0.containsKey("repeatInterval")) {
            RepeatInterval[] arr_repeatInterval = RepeatInterval.values();
            notificationDetails0.repeatInterval = arr_repeatInterval[((int)(((Integer)map0.get("repeatInterval"))))];
        }
        if(map0.containsKey("repeatIntervalMilliseconds")) {
            notificationDetails0.repeatIntervalMilliseconds = (Integer)map0.get("repeatIntervalMilliseconds");
        }
        if(map0.containsKey("repeatTime")) {
            notificationDetails0.repeatTime = Time.from(((Map)map0.get("repeatTime")));
        }
        if(map0.containsKey("day")) {
            notificationDetails0.day = (Integer)map0.get("day");
        }
        NotificationDetails.readPlatformSpecifics(map0, notificationDetails0);
        return notificationDetails0;
    }

    private static DefaultStyleInformation getDefaultStyleInformation(Map map0) {
        return new DefaultStyleInformation(((Boolean)map0.get("htmlFormatTitle")), ((Boolean)map0.get("htmlFormatContent")));
    }

    private static void readBigPictureStyleInformation(NotificationDetails notificationDetails0, Map map0, DefaultStyleInformation defaultStyleInformation0) {
        Object object0 = map0.get("contentTitle");
        Object object1 = map0.get("htmlFormatContentTitle");
        Object object2 = map0.get("summaryText");
        Object object3 = map0.get("htmlFormatSummaryText");
        Object object4 = map0.get("largeIcon");
        BitmapSource bitmapSource0 = map0.containsKey("largeIconBitmapSource") ? BitmapSource.values()[((int)(((Integer)map0.get("largeIconBitmapSource"))))] : null;
        Object object5 = map0.get("bigPicture");
        BitmapSource bitmapSource1 = BitmapSource.values()[((int)(((Integer)map0.get("bigPictureBitmapSource"))))];
        Object object6 = map0.get("hideExpandedLargeIcon");
        notificationDetails0.styleInformation = new BigPictureStyleInformation(defaultStyleInformation0.htmlFormatTitle, defaultStyleInformation0.htmlFormatBody, ((String)object0), ((Boolean)object1), ((String)object2), ((Boolean)object3), object4, bitmapSource0, object5, bitmapSource1, ((Boolean)object6));
    }

    private static void readBigTextStyleInformation(NotificationDetails notificationDetails0, Map map0, DefaultStyleInformation defaultStyleInformation0) {
        Object object0 = map0.get("bigText");
        Object object1 = map0.get("htmlFormatBigText");
        Object object2 = map0.get("contentTitle");
        Object object3 = map0.get("htmlFormatContentTitle");
        Object object4 = map0.get("summaryText");
        Object object5 = map0.get("htmlFormatSummaryText");
        notificationDetails0.styleInformation = new BigTextStyleInformation(defaultStyleInformation0.htmlFormatTitle, defaultStyleInformation0.htmlFormatBody, ((String)object0), ((Boolean)object1), ((String)object2), ((Boolean)object3), ((String)object4), ((Boolean)object5));
    }

    private static void readChannelInformation(NotificationDetails notificationDetails0, Map map0) {
        if(Build.VERSION.SDK_INT >= 26) {
            notificationDetails0.channelId = (String)map0.get("channelId");
            notificationDetails0.channelName = (String)map0.get("channelName");
            notificationDetails0.channelDescription = (String)map0.get("channelDescription");
            notificationDetails0.importance = (Integer)map0.get("importance");
            notificationDetails0.channelBypassDnd = (Boolean)map0.get("channelBypassDnd");
            notificationDetails0.channelShowBadge = (Boolean)map0.get("channelShowBadge");
            NotificationChannelAction[] arr_notificationChannelAction = NotificationChannelAction.values();
            notificationDetails0.channelAction = arr_notificationChannelAction[((int)(((Integer)map0.get("channelAction"))))];
        }
    }

    private static void readColor(NotificationDetails notificationDetails0, Map map0) {
        Integer integer0 = (Integer)map0.get("colorAlpha");
        Integer integer1 = (Integer)map0.get("colorRed");
        Integer integer2 = (Integer)map0.get("colorGreen");
        Integer integer3 = (Integer)map0.get("colorBlue");
        if(integer0 != null && integer1 != null && integer2 != null && integer3 != null) {
            notificationDetails0.color = Color.argb(((int)integer0), ((int)integer1), ((int)integer2), ((int)integer3));
        }
    }

    private static void readGroupingInformation(NotificationDetails notificationDetails0, Map map0) {
        notificationDetails0.groupKey = (String)map0.get("groupKey");
        notificationDetails0.setAsGroupSummary = (Boolean)map0.get("setAsGroupSummary");
        notificationDetails0.groupAlertBehavior = (Integer)map0.get("groupAlertBehavior");
    }

    private static void readInboxStyleInformation(NotificationDetails notificationDetails0, Map map0, DefaultStyleInformation defaultStyleInformation0) {
        Object object0 = map0.get("contentTitle");
        Object object1 = map0.get("htmlFormatContentTitle");
        Object object2 = map0.get("summaryText");
        Object object3 = map0.get("htmlFormatSummaryText");
        Object object4 = map0.get("lines");
        Object object5 = map0.get("htmlFormatLines");
        notificationDetails0.styleInformation = new InboxStyleInformation(defaultStyleInformation0.htmlFormatTitle, defaultStyleInformation0.htmlFormatBody, ((String)object0), ((Boolean)object1), ((String)object2), ((Boolean)object3), ((ArrayList)object4), ((Boolean)object5));
    }

    private static void readLargeIconInformation(NotificationDetails notificationDetails0, Map map0) {
        notificationDetails0.largeIcon = map0.get("largeIcon");
        if(map0.containsKey("largeIconBitmapSource")) {
            Integer integer0 = (Integer)map0.get("largeIconBitmapSource");
            if(integer0 != null) {
                notificationDetails0.largeIconBitmapSource = BitmapSource.values()[((int)integer0)];
            }
        }
    }

    private static void readLedInformation(NotificationDetails notificationDetails0, Map map0) {
        Integer integer0 = (Integer)map0.get("ledColorAlpha");
        Integer integer1 = (Integer)map0.get("ledColorRed");
        Integer integer2 = (Integer)map0.get("ledColorGreen");
        Integer integer3 = (Integer)map0.get("ledColorBlue");
        if(integer0 != null && integer1 != null && integer2 != null && integer3 != null) {
            notificationDetails0.ledColor = Color.argb(((int)integer0), ((int)integer1), ((int)integer2), ((int)integer3));
        }
        notificationDetails0.enableLights = (Boolean)map0.get("enableLights");
        notificationDetails0.ledOnMs = (Integer)map0.get("ledOnMs");
        notificationDetails0.ledOffMs = (Integer)map0.get("ledOffMs");
    }

    private static ArrayList readMessages(ArrayList arrayList0) {
        ArrayList arrayList1 = new ArrayList();
        if(arrayList0 != null) {
            for(Object object0: arrayList0) {
                arrayList1.add(new MessageDetails(((String)((Map)object0).get("text")), m.l(((Map)object0).get("timestamp")), NotificationDetails.readPersonDetails(((Map)((Map)object0).get("person"))), ((String)((Map)object0).get("dataMimeType")), ((String)((Map)object0).get("dataUri"))));
            }
        }
        return arrayList1;
    }

    private static void readMessagingStyleInformation(NotificationDetails notificationDetails0, Map map0, DefaultStyleInformation defaultStyleInformation0) {
        Object object0 = map0.get("conversationTitle");
        Object object1 = map0.get("groupConversation");
        notificationDetails0.styleInformation = new MessagingStyleInformation(NotificationDetails.readPersonDetails(((Map)map0.get("person"))), ((String)object0), ((Boolean)object1), NotificationDetails.readMessages(((ArrayList)map0.get("messages"))), defaultStyleInformation0.htmlFormatTitle, defaultStyleInformation0.htmlFormatBody);
    }

    private static PersonDetails readPersonDetails(Map map0) {
        if(map0 == null) {
            return null;
        }
        Object object0 = map0.get("bot");
        Object object1 = map0.get("icon");
        Integer integer0 = (Integer)map0.get("iconSource");
        return integer0 == null ? new PersonDetails(((Boolean)object0), object1, null, ((Boolean)map0.get("important")), ((String)map0.get("key")), ((String)map0.get("name")), ((String)map0.get("uri"))) : new PersonDetails(((Boolean)object0), object1, IconSource.values()[((int)integer0)], ((Boolean)map0.get("important")), ((String)map0.get("key")), ((String)map0.get("name")), ((String)map0.get("uri")));
    }

    private static void readPlatformSpecifics(Map map0, NotificationDetails notificationDetails0) {
        Map map1 = (Map)map0.get("platformSpecifics");
        if(map1 != null) {
            notificationDetails0.autoCancel = (Boolean)map1.get("autoCancel");
            notificationDetails0.ongoing = (Boolean)map1.get("ongoing");
            notificationDetails0.silent = (Boolean)map1.get("silent");
            NotificationStyle[] arr_notificationStyle = NotificationStyle.values();
            notificationDetails0.style = arr_notificationStyle[((int)(((Integer)map1.get("style"))))];
            NotificationDetails.readStyleInformation(notificationDetails0, map1);
            notificationDetails0.icon = (String)map1.get("icon");
            notificationDetails0.priority = (Integer)map1.get("priority");
            NotificationDetails.readSoundInformation(notificationDetails0, map1);
            notificationDetails0.enableVibration = (Boolean)map1.get("enableVibration");
            notificationDetails0.vibrationPattern = (long[])map1.get("vibrationPattern");
            NotificationDetails.readGroupingInformation(notificationDetails0, map1);
            notificationDetails0.onlyAlertOnce = (Boolean)map1.get("onlyAlertOnce");
            notificationDetails0.showWhen = (Boolean)map1.get("showWhen");
            notificationDetails0.when = m.l(map1.get("when"));
            notificationDetails0.usesChronometer = (Boolean)map1.get("usesChronometer");
            notificationDetails0.chronometerCountDown = (Boolean)map1.get("chronometerCountDown");
            NotificationDetails.readProgressInformation(notificationDetails0, map1);
            NotificationDetails.readColor(notificationDetails0, map1);
            NotificationDetails.readChannelInformation(notificationDetails0, map1);
            NotificationDetails.readLedInformation(notificationDetails0, map1);
            NotificationDetails.readLargeIconInformation(notificationDetails0, map1);
            notificationDetails0.ticker = (String)map1.get("ticker");
            notificationDetails0.visibility = (Integer)map1.get("visibility");
            if(map1.containsKey("scheduleMode")) {
                notificationDetails0.scheduleMode = ScheduleMode.valueOf(((String)map1.get("scheduleMode")));
            }
            notificationDetails0.timeoutAfter = m.l(map1.get("timeoutAfter"));
            notificationDetails0.category = (String)map1.get("category");
            notificationDetails0.fullScreenIntent = (Boolean)map1.get("fullScreenIntent");
            notificationDetails0.shortcutId = (String)map1.get("shortcutId");
            notificationDetails0.additionalFlags = (int[])map1.get("additionalFlags");
            notificationDetails0.subText = (String)map1.get("subText");
            notificationDetails0.tag = (String)map1.get("tag");
            notificationDetails0.colorized = (Boolean)map1.get("colorized");
            notificationDetails0.number = (Integer)map1.get("number");
            notificationDetails0.audioAttributesUsage = (Integer)map1.get("audioAttributesUsage");
            if(map1.containsKey("actions")) {
                List list0 = (List)map1.get("actions");
                if(list0 != null && !list0.isEmpty()) {
                    notificationDetails0.actions = new ArrayList();
                    for(Object object0: list0) {
                        NotificationAction notificationAction0 = new NotificationAction(((Map)object0));
                        notificationDetails0.actions.add(notificationAction0);
                    }
                }
            }
        }
    }

    private static void readProgressInformation(NotificationDetails notificationDetails0, Map map0) {
        notificationDetails0.showProgress = (Boolean)map0.get("showProgress");
        if(map0.containsKey("maxProgress")) {
            notificationDetails0.maxProgress = (Integer)map0.get("maxProgress");
        }
        if(map0.containsKey("progress")) {
            notificationDetails0.progress = (Integer)map0.get("progress");
        }
        if(map0.containsKey("indeterminate")) {
            notificationDetails0.indeterminate = (Boolean)map0.get("indeterminate");
        }
    }

    private static void readSoundInformation(NotificationDetails notificationDetails0, Map map0) {
        notificationDetails0.playSound = (Boolean)map0.get("playSound");
        notificationDetails0.sound = (String)map0.get("sound");
        Integer integer0 = (Integer)map0.get("soundSource");
        if(integer0 != null) {
            notificationDetails0.soundSource = SoundSource.values()[((int)integer0)];
        }
    }

    private static void readStyleInformation(NotificationDetails notificationDetails0, Map map0) {
        Map map1 = (Map)map0.get("styleInformation");
        DefaultStyleInformation defaultStyleInformation0 = NotificationDetails.getDefaultStyleInformation(map1);
        NotificationStyle notificationStyle0 = notificationDetails0.style;
        if(notificationStyle0 == NotificationStyle.Default) {
            notificationDetails0.styleInformation = defaultStyleInformation0;
            return;
        }
        if(notificationStyle0 == NotificationStyle.BigPicture) {
            NotificationDetails.readBigPictureStyleInformation(notificationDetails0, map1, defaultStyleInformation0);
            return;
        }
        if(notificationStyle0 == NotificationStyle.BigText) {
            NotificationDetails.readBigTextStyleInformation(notificationDetails0, map1, defaultStyleInformation0);
            return;
        }
        if(notificationStyle0 == NotificationStyle.Inbox) {
            NotificationDetails.readInboxStyleInformation(notificationDetails0, map1, defaultStyleInformation0);
            return;
        }
        if(notificationStyle0 == NotificationStyle.Messaging) {
            NotificationDetails.readMessagingStyleInformation(notificationDetails0, map1, defaultStyleInformation0);
            return;
        }
        if(notificationStyle0 == NotificationStyle.Media) {
            notificationDetails0.styleInformation = defaultStyleInformation0;
        }
    }
}

