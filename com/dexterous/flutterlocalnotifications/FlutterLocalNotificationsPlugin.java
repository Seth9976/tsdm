package com.dexterous.flutterlocalnotifications;

import Y0.b;
import android.app.Activity;
import android.app.AlarmManager;
import android.app.Notification.Builder;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.media.AudioAttributes.Builder;
import android.media.AudioAttributes;
import android.media.RingtoneManager;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import c1.m;
import c1.n;
import c1.o;
import c1.p;
import c1.r;
import c1.s;
import c1.t;
import com.dexterous.flutterlocalnotifications.models.BitmapSource;
import com.dexterous.flutterlocalnotifications.models.DateTimeComponents;
import com.dexterous.flutterlocalnotifications.models.IconSource;
import com.dexterous.flutterlocalnotifications.models.MessageDetails;
import com.dexterous.flutterlocalnotifications.models.NotificationAction;
import com.dexterous.flutterlocalnotifications.models.NotificationChannelAction;
import com.dexterous.flutterlocalnotifications.models.NotificationChannelDetails;
import com.dexterous.flutterlocalnotifications.models.NotificationChannelGroupDetails;
import com.dexterous.flutterlocalnotifications.models.NotificationDetails;
import com.dexterous.flutterlocalnotifications.models.NotificationStyle;
import com.dexterous.flutterlocalnotifications.models.PersonDetails;
import com.dexterous.flutterlocalnotifications.models.ScheduleMode;
import com.dexterous.flutterlocalnotifications.models.ScheduledNotificationRepeatFrequency;
import com.dexterous.flutterlocalnotifications.models.SoundSource;
import com.dexterous.flutterlocalnotifications.models.styles.BigPictureStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.BigTextStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.DefaultStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.InboxStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.MessagingStyleInformation;
import com.dexterous.flutterlocalnotifications.models.styles.StyleInformation;
import com.dexterous.flutterlocalnotifications.utils.BooleanUtils;
import com.dexterous.flutterlocalnotifications.utils.StringUtils;
import g.a;
import j..time.LocalDateTime;
import j..time.ZoneId;
import j..time.ZonedDateTime;
import j..time.format.DateTimeFormatter;
import j..util.Objects;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o.M0;
import v0.e;
import w.D;
import w.E;
import w.f;
import w.h;
import w.u;
import w.v;
import y0.C;

@a
public class FlutterLocalNotificationsPlugin implements b, Z0.a, n, r, s, t {
    static final boolean $assertionsDisabled = false;
    private static final String ACTION_ID = "actionId";
    private static final String ARE_NOTIFICATIONS_ENABLED_METHOD = "areNotificationsEnabled";
    private static final String CALLBACK_HANDLE = "callback_handle";
    private static final String CANCEL_ALL_METHOD = "cancelAll";
    private static final String CANCEL_ALL_PENDING_NOTIFICATIONS_METHOD = "cancelAllPendingNotifications";
    private static final String CANCEL_ID = "id";
    private static final String CANCEL_METHOD = "cancel";
    static final String CANCEL_NOTIFICATION = "cancelNotification";
    private static final String CANCEL_TAG = "tag";
    private static final String CAN_SCHEDULE_EXACT_NOTIFICATIONS_METHOD = "canScheduleExactNotifications";
    private static final String CREATE_NOTIFICATION_CHANNEL_GROUP_METHOD = "createNotificationChannelGroup";
    private static final String CREATE_NOTIFICATION_CHANNEL_METHOD = "createNotificationChannel";
    private static final String DEFAULT_ICON = "defaultIcon";
    private static final String DELETE_NOTIFICATION_CHANNEL_GROUP_METHOD = "deleteNotificationChannelGroup";
    private static final String DELETE_NOTIFICATION_CHANNEL_METHOD = "deleteNotificationChannel";
    private static final String DISPATCHER_HANDLE = "dispatcher_handle";
    private static final String DRAWABLE = "drawable";
    private static final String EXACT_ALARMS_PERMISSION_ERROR_CODE = "exact_alarms_not_permitted";
    static final int EXACT_ALARM_PERMISSION_REQUEST_CODE = 2;
    static final int FULL_SCREEN_INTENT_PERMISSION_REQUEST_CODE = 3;
    private static final String GET_ACTIVE_NOTIFICATIONS_ERROR_MESSAGE = "Android version must be 6.0 or newer to use getActiveNotifications";
    private static final String GET_ACTIVE_NOTIFICATIONS_METHOD = "getActiveNotifications";
    private static final String GET_ACTIVE_NOTIFICATION_MESSAGING_STYLE_ERROR_CODE = "getActiveNotificationMessagingStyleError";
    private static final String GET_ACTIVE_NOTIFICATION_MESSAGING_STYLE_METHOD = "getActiveNotificationMessagingStyle";
    private static final String GET_CALLBACK_HANDLE_METHOD = "getCallbackHandle";
    private static final String GET_NOTIFICATION_APP_LAUNCH_DETAILS_METHOD = "getNotificationAppLaunchDetails";
    private static final String GET_NOTIFICATION_CHANNELS_ERROR_CODE = "getNotificationChannelsError";
    private static final String GET_NOTIFICATION_CHANNELS_METHOD = "getNotificationChannels";
    private static final String HAS_NOTIFICATION_POLICY_ACCESS_METHOD = "hasNotificationPolicyAccess";
    private static final String INITIALIZE_METHOD = "initialize";
    private static final String INPUT = "input";
    private static final String INPUT_RESULT = "FlutterLocalNotificationsPluginInputResult";
    private static final String INVALID_BIG_PICTURE_ERROR_CODE = "invalid_big_picture";
    private static final String INVALID_DRAWABLE_RESOURCE_ERROR_MESSAGE = "The resource %s could not be found. Please make sure it has been added as a drawable resource to your Android head project.";
    private static final String INVALID_ICON_ERROR_CODE = "invalid_icon";
    private static final String INVALID_LARGE_ICON_ERROR_CODE = "invalid_large_icon";
    private static final String INVALID_LED_DETAILS_ERROR_CODE = "invalid_led_details";
    private static final String INVALID_LED_DETAILS_ERROR_MESSAGE = "Must specify both ledOnMs and ledOffMs to configure the blink cycle on older versions of Android before Oreo";
    private static final String INVALID_RAW_RESOURCE_ERROR_MESSAGE = "The resource %s could not be found. Please make sure it has been added as a raw resource to your Android head project.";
    private static final String INVALID_SOUND_ERROR_CODE = "invalid_sound";
    private static final String METHOD_CHANNEL = "dexterous.com/flutter/local_notifications";
    static String NOTIFICATION_DETAILS = "notificationDetails";
    static final String NOTIFICATION_ID = "notificationId";
    private static final String NOTIFICATION_LAUNCHED_APP = "notificationLaunchedApp";
    static final int NOTIFICATION_PERMISSION_REQUEST_CODE = 1;
    static final int NOTIFICATION_POLICY_ACCESS_REQUEST_CODE = 4;
    private static final String NOTIFICATION_RESPONSE_TYPE = "notificationResponseType";
    static final String NOTIFICATION_TAG = "notificationTag";
    static final String PAYLOAD = "payload";
    private static final String PENDING_NOTIFICATION_REQUESTS_METHOD = "pendingNotificationRequests";
    private static final String PERIODICALLY_SHOW_METHOD = "periodicallyShow";
    private static final String PERIODICALLY_SHOW_WITH_DURATION_METHOD = "periodicallyShowWithDuration";
    private static final String PERMISSION_REQUEST_IN_PROGRESS_ERROR_CODE = "permissionRequestInProgress";
    private static final String PERMISSION_REQUEST_IN_PROGRESS_ERROR_MESSAGE = "Another permission request is already in progress";
    private static final String REQUEST_EXACT_ALARMS_PERMISSION_METHOD = "requestExactAlarmsPermission";
    private static final String REQUEST_FULL_SCREEN_INTENT_PERMISSION_METHOD = "requestFullScreenIntentPermission";
    private static final String REQUEST_NOTIFICATIONS_PERMISSION_METHOD = "requestNotificationsPermission";
    private static final String REQUEST_NOTIFICATION_POLICY_ACCESS_METHOD = "requestNotificationPolicyAccess";
    private static final String SCHEDULED_NOTIFICATIONS = "scheduled_notifications";
    private static final String SELECT_FOREGROUND_NOTIFICATION_ACTION = "SELECT_FOREGROUND_NOTIFICATION";
    private static final String SELECT_NOTIFICATION = "SELECT_NOTIFICATION";
    private static final String SHARED_PREFERENCES_KEY = "notification_plugin_cache";
    private static final String SHOW_METHOD = "show";
    private static final String START_FOREGROUND_SERVICE = "startForegroundService";
    private static final String STOP_FOREGROUND_SERVICE = "stopForegroundService";
    private static final String TAG = "FLTLocalNotifPlugin";
    private static final String UNSUPPORTED_OS_VERSION_ERROR_CODE = "unsupported_os_version";
    private static final String ZONED_SCHEDULE_METHOD = "zonedSchedule";
    private Context applicationContext;
    private g callback;
    private p channel;
    static e gson;
    private Activity mainActivity;
    private d permissionRequestProgress;

    public FlutterLocalNotificationsPlugin() {
        this.permissionRequestProgress = d.i;
    }

    private static void applyGrouping(NotificationDetails notificationDetails0, h h0) {
        if(!StringUtils.isNullOrEmpty(notificationDetails0.groupKey).booleanValue()) {
            h0.s = notificationDetails0.groupKey;
            if(BooleanUtils.getValue(notificationDetails0.setAsGroupSummary)) {
                h0.t = true;
            }
            h0.D = (int)notificationDetails0.groupAlertBehavior;
        }
    }

    private void areNotificationsEnabled(o o0) {
        o0.b(Boolean.valueOf(FlutterLocalNotificationsPlugin.getNotificationManager(this.applicationContext).a()));
    }

    public static e buildGson() {
        if(FlutterLocalNotificationsPlugin.gson == null) {
            RuntimeTypeAdapterFactory runtimeTypeAdapterFactory0 = RuntimeTypeAdapterFactory.of(StyleInformation.class).registerSubtype(DefaultStyleInformation.class).registerSubtype(BigTextStyleInformation.class).registerSubtype(BigPictureStyleInformation.class).registerSubtype(InboxStyleInformation.class).registerSubtype(MessagingStyleInformation.class);
            HashMap hashMap0 = new HashMap();
            ArrayList arrayList0 = new ArrayList();
            ArrayList arrayList1 = new ArrayList();
            ArrayDeque arrayDeque0 = new ArrayDeque();
            com.dexterous.flutterlocalnotifications.models.ScheduleMode.a scheduleMode$a0 = new com.dexterous.flutterlocalnotifications.models.ScheduleMode.a();
            C0.a a0 = new C0.a(ScheduleMode.class);
            arrayList0.add(new C(scheduleMode$a0, a0, a0.b == a0.a));
            Objects.requireNonNull(runtimeTypeAdapterFactory0);
            arrayList0.add(runtimeTypeAdapterFactory0);
            ArrayList arrayList2 = new ArrayList(arrayList1.size() + arrayList0.size() + 3);
            arrayList2.addAll(arrayList0);
            Collections.reverse(arrayList2);
            ArrayList arrayList3 = new ArrayList(arrayList1);
            Collections.reverse(arrayList3);
            arrayList2.addAll(arrayList3);
            HashMap hashMap1 = new HashMap(hashMap0);
            new ArrayList(arrayList0);
            new ArrayList(arrayList1);
            FlutterLocalNotificationsPlugin.gson = new e(x0.h.k, hashMap1, e.h, arrayList2, e.i, e.j, new ArrayList(arrayDeque0));
        }
        return FlutterLocalNotificationsPlugin.gson;
    }

    private static D buildPerson(Context context0, PersonDetails personDetails0) {
        IconCompat iconCompat0;
        String s = null;
        if(personDetails0 == null) {
            return null;
        }
        boolean z = BooleanUtils.getValue(personDetails0.bot);
        Object object0 = personDetails0.icon;
        if(object0 == null) {
            iconCompat0 = null;
        }
        else {
            IconSource iconSource0 = personDetails0.iconBitmapSource;
            iconCompat0 = iconSource0 == null ? null : FlutterLocalNotificationsPlugin.getIconFromSource(context0, object0, iconSource0);
        }
        boolean z1 = BooleanUtils.getValue(personDetails0.important);
        String s1 = personDetails0.key == null ? null : personDetails0.key;
        String s2 = personDetails0.name == null ? null : personDetails0.name;
        String s3 = personDetails0.uri;
        if(s3 != null) {
            s = s3;
        }
        D d0 = new D();  // 初始化器: Ljava/lang/Object;-><init>()V
        d0.a = s2;
        d0.b = iconCompat0;
        d0.c = s;
        d0.d = s1;
        d0.e = z;
        d0.f = z1;
        return d0;
    }

    private static long calculateNextNotificationTrigger(long v, long v1) {
        long v2 = System.currentTimeMillis();
        while(v < v2) {
            v += v1;
        }
        return v;
    }

    private static long calculateRepeatIntervalMilliseconds(NotificationDetails notificationDetails0) {
        Integer integer0 = notificationDetails0.repeatIntervalMilliseconds;
        if(integer0 != null) {
            return (long)(((int)integer0));
        }
        switch(notificationDetails0.repeatInterval) {
            case 1: {
                return 60000L;
            }
            case 2: {
                return 3600000L;
            }
            case 3: {
                return 86400000L;
            }
            case 4: {
                return 604800000L;
            }
            default: {
                return 0L;
            }
        }
    }

    private static Boolean canCreateNotificationChannel(Context context0, NotificationChannelDetails notificationChannelDetails0) {
        if(Build.VERSION.SDK_INT >= 26) {
            NotificationChannel notificationChannel0 = ((NotificationManager)context0.getSystemService("notification")).getNotificationChannel(notificationChannelDetails0.id);
            return (notificationChannel0 != null || notificationChannelDetails0.channelAction != null && notificationChannelDetails0.channelAction != NotificationChannelAction.CreateIfNotExists) && (notificationChannel0 == null || notificationChannelDetails0.channelAction != NotificationChannelAction.Update) ? false : true;
        }
        return false;
    }

    private void cancel(m m0, o o0) {
        this.cancelNotification(((Integer)((Map)m0.b).get("id")), ((String)((Map)m0.b).get("tag")));
        o0.b(null);
    }

    private void cancelAllNotifications(o o0) {
        FlutterLocalNotificationsPlugin.getNotificationManager(this.applicationContext).b.cancelAll();
        ArrayList arrayList0 = FlutterLocalNotificationsPlugin.loadScheduledNotifications(this.applicationContext);
        if(arrayList0 != null && !arrayList0.isEmpty()) {
            Intent intent0 = new Intent(this.applicationContext, ScheduledNotificationReceiver.class);
            for(Object object0: arrayList0) {
                PendingIntent pendingIntent0 = FlutterLocalNotificationsPlugin.getBroadcastPendingIntent(this.applicationContext, ((int)((NotificationDetails)object0).id), intent0);
                FlutterLocalNotificationsPlugin.getAlarmManager(this.applicationContext).cancel(pendingIntent0);
            }
            FlutterLocalNotificationsPlugin.saveScheduledNotifications(this.applicationContext, new ArrayList());
            o0.b(null);
            return;
        }
        o0.b(null);
    }

    private void cancelAllPendingNotifications(o o0) {
        ArrayList arrayList0 = FlutterLocalNotificationsPlugin.loadScheduledNotifications(this.applicationContext);
        if(arrayList0 != null && !arrayList0.isEmpty()) {
            AlarmManager alarmManager0 = FlutterLocalNotificationsPlugin.getAlarmManager(this.applicationContext);
            Intent intent0 = new Intent(this.applicationContext, ScheduledNotificationReceiver.class);
            for(Object object0: arrayList0) {
                alarmManager0.cancel(FlutterLocalNotificationsPlugin.getBroadcastPendingIntent(this.applicationContext, ((int)((NotificationDetails)object0).id), intent0));
            }
            FlutterLocalNotificationsPlugin.saveScheduledNotifications(this.applicationContext, new ArrayList());
            o0.b(null);
            return;
        }
        o0.b(null);
    }

    private void cancelNotification(Integer integer0, String s) {
        Intent intent0 = new Intent(this.applicationContext, ScheduledNotificationReceiver.class);
        PendingIntent pendingIntent0 = FlutterLocalNotificationsPlugin.getBroadcastPendingIntent(this.applicationContext, ((int)integer0), intent0);
        FlutterLocalNotificationsPlugin.getAlarmManager(this.applicationContext).cancel(pendingIntent0);
        w.C c0 = FlutterLocalNotificationsPlugin.getNotificationManager(this.applicationContext);
        if(s == null) {
            c0.b(((int)integer0), null);
        }
        else {
            c0.b(((int)integer0), s);
        }
        FlutterLocalNotificationsPlugin.removeNotificationFromCache(this.applicationContext, integer0);
    }

    private static byte[] castObjectToByteArray(Object object0) {
        if(object0 instanceof ArrayList) {
            byte[] arr_b = new byte[((ArrayList)object0).size()];
            for(int v = 0; v < ((ArrayList)object0).size(); ++v) {
                arr_b[v] = (byte)((Double)((ArrayList)object0).get(v)).intValue();
            }
            return arr_b;
        }
        return (byte[])object0;
    }

    private static void checkCanScheduleExactAlarms(AlarmManager alarmManager0) {
        if(Build.VERSION.SDK_INT >= 0x1F && !alarmManager0.canScheduleExactAlarms()) {
            throw new c();
        }
    }

    private static w.t createMessage(Context context0, MessageDetails messageDetails0) {
        w.t t0 = new w.t(messageDetails0.text, ((long)messageDetails0.timestamp), FlutterLocalNotificationsPlugin.buildPerson(context0, messageDetails0.person));
        String s = messageDetails0.dataUri;
        if(s != null) {
            String s1 = messageDetails0.dataMimeType;
            if(s1 != null) {
                Uri uri0 = Uri.parse(s);
                t0.e = s1;
                t0.f = uri0;
            }
        }
        return t0;
    }

    public static Notification createNotification(Context context0, NotificationDetails notificationDetails0) {
        Notification notification1;
        IconCompat iconCompat1;
        PendingIntent pendingIntent1;
        int v2;
        int v1;
        Intent intent1;
        IconCompat iconCompat0;
        NotificationChannelDetails notificationChannelDetails0 = NotificationChannelDetails.fromNotificationDetails(notificationDetails0);
        if(FlutterLocalNotificationsPlugin.canCreateNotificationChannel(context0, notificationChannelDetails0).booleanValue()) {
            FlutterLocalNotificationsPlugin.setupNotificationChannel(context0, notificationChannelDetails0);
        }
        Intent intent0 = FlutterLocalNotificationsPlugin.getLaunchIntent(context0);
        intent0.setAction("SELECT_NOTIFICATION");
        intent0.putExtra("notificationId", notificationDetails0.id);
        intent0.putExtra("payload", notificationDetails0.payload);
        PendingIntent pendingIntent0 = PendingIntent.getActivity(context0, ((int)notificationDetails0.id), intent0, (Build.VERSION.SDK_INT < 23 ? 0x8000000 : 0xC000000));
        DefaultStyleInformation defaultStyleInformation0 = (DefaultStyleInformation)notificationDetails0.styleInformation;
        String s = notificationDetails0.channelId;
        h h0 = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
        h0.b = new ArrayList();
        h0.c = new ArrayList();
        h0.d = new ArrayList();
        h0.l = true;
        h0.y = 0;
        h0.z = 0;
        h0.D = 0;
        Notification notification0 = new Notification();
        h0.F = notification0;
        h0.a = context0;
        h0.A = s;
        notification0.when = System.currentTimeMillis();
        notification0.audioStreamType = -1;
        h0.k = 0;
        h0.H = new ArrayList();
        h0.E = true;
        Spanned spanned0 = defaultStyleInformation0.htmlFormatTitle.booleanValue() ? FlutterLocalNotificationsPlugin.fromHtml(notificationDetails0.title) : notificationDetails0.title;
        h0.e = h.a(spanned0);
        Spanned spanned1 = defaultStyleInformation0.htmlFormatBody.booleanValue() ? FlutterLocalNotificationsPlugin.fromHtml(notificationDetails0.body) : notificationDetails0.body;
        h0.f = h.a(spanned1);
        notification0.tickerText = h.a(notificationDetails0.ticker);
        h0.b(16, BooleanUtils.getValue(notificationDetails0.autoCancel));
        h0.g = pendingIntent0;
        h0.k = (int)notificationDetails0.priority;
        h0.b(2, BooleanUtils.getValue(notificationDetails0.ongoing));
        h0.G = BooleanUtils.getValue(notificationDetails0.silent);
        h0.b(8, BooleanUtils.getValue(notificationDetails0.onlyAlertOnce));
        if(notificationDetails0.actions != null) {
            int v = ((int)notificationDetails0.id) * 16;
            for(Object object0: notificationDetails0.actions) {
                NotificationAction notificationAction0 = (NotificationAction)object0;
                if(TextUtils.isEmpty(notificationAction0.icon)) {
                    iconCompat0 = null;
                }
                else {
                    IconSource iconSource0 = notificationAction0.iconSource;
                    if(iconSource0 != null) {
                        iconCompat0 = FlutterLocalNotificationsPlugin.getIconFromSource(context0, notificationAction0.icon, iconSource0);
                    }
                }
                if(notificationAction0.showsUserInterface == null || !notificationAction0.showsUserInterface.booleanValue()) {
                    intent1 = new Intent(context0, ActionBroadcastReceiver.class);
                    intent1.setAction("com.dexterous.flutterlocalnotifications.ActionBroadcastReceiver.ACTION_TAPPED");
                }
                else {
                    intent1 = FlutterLocalNotificationsPlugin.getLaunchIntent(context0);
                    intent1.setAction("SELECT_FOREGROUND_NOTIFICATION");
                }
                intent1.putExtra("notificationId", notificationDetails0.id).putExtra("notificationTag", notificationDetails0.tag).putExtra("actionId", notificationAction0.id).putExtra("cancelNotification", notificationAction0.cancelNotification).putExtra("payload", notificationDetails0.payload);
                if(notificationAction0.actionInputs == null || notificationAction0.actionInputs.isEmpty()) {
                    if(Build.VERSION.SDK_INT >= 23) {
                        v1 = 0xC000000;
                    }
                }
                else if(Build.VERSION.SDK_INT >= 0x1F) {
                    v1 = 0xA000000;
                }
                else {
                    v1 = 0x8000000;
                }
                if(notificationAction0.showsUserInterface == null || !notificationAction0.showsUserInterface.booleanValue()) {
                    v2 = v + 1;
                    pendingIntent1 = PendingIntent.getBroadcast(context0, v, intent1, v1);
                }
                else {
                    v2 = v + 1;
                    pendingIntent1 = PendingIntent.getActivity(context0, v, intent1, v1);
                }
                SpannableString spannableString0 = new SpannableString(notificationAction0.title);
                if(notificationAction0.titleColor != null) {
                    spannableString0.setSpan(new ForegroundColorSpan(((int)notificationAction0.titleColor)), 0, spannableString0.length(), 0);
                }
                w.a a0 = new w.a(iconCompat0, spannableString0, pendingIntent1);
                Boolean boolean0 = notificationAction0.contextual;
                if(boolean0 != null) {
                    a0.i = boolean0.booleanValue();
                }
                Boolean boolean1 = notificationAction0.showsUserInterface;
                if(boolean1 != null) {
                    a0.h = boolean1.booleanValue();
                }
                Boolean boolean2 = notificationAction0.allowGeneratedReplies;
                if(boolean2 != null) {
                    a0.d = boolean2.booleanValue();
                }
                Integer integer0 = notificationAction0.semanticAction;
                if(integer0 != null) {
                    a0.g = (int)integer0;
                }
                List list0 = notificationAction0.actionInputs;
                if(list0 != null) {
                    for(Object object1: list0) {
                        HashSet hashSet0 = new HashSet();
                        Bundle bundle0 = new Bundle();
                        String s1 = ((r0.a)object1).k;
                        Boolean boolean3 = ((r0.a)object1).j;
                        boolean z = boolean3 == null ? true : boolean3.booleanValue();
                        List list1 = ((r0.a)object1).l;
                        if(list1 != null) {
                            for(Object object2: list1) {
                                hashSet0.add(((String)object2));
                            }
                        }
                        List list2 = ((r0.a)object1).i;
                        E e0 = new E(s1, (list2 == null ? null : ((CharSequence[])list2.toArray(new CharSequence[0]))), z, bundle0, hashSet0);
                        if(a0.f == null) {
                            a0.f = new ArrayList();
                        }
                        a0.f.add(e0);
                    }
                }
                if(notificationAction0.invisible.booleanValue()) {
                    w.b b0 = a0.a();
                    h0.d.add(b0);
                }
                else {
                    w.b b1 = a0.a();
                    h0.b.add(b1);
                }
                v = v2;
            }
        }
        FlutterLocalNotificationsPlugin.setSmallIcon(context0, notificationDetails0, h0);
        Bitmap bitmap0 = FlutterLocalNotificationsPlugin.getBitmapFromSource(context0, notificationDetails0.largeIcon, notificationDetails0.largeIconBitmapSource);
        if(bitmap0 == null) {
            iconCompat1 = null;
        }
        else {
            if(Build.VERSION.SDK_INT < 27) {
                Resources resources0 = h0.a.getResources();
                int v3 = resources0.getDimensionPixelSize(0x7F060059);  // dimen:compat_notification_large_icon_max_width
                int v4 = resources0.getDimensionPixelSize(0x7F060058);  // dimen:compat_notification_large_icon_max_height
                if(bitmap0.getWidth() > v3 || bitmap0.getHeight() > v4) {
                    double f = Math.min(((double)v3) / ((double)Math.max(1, bitmap0.getWidth())), ((double)v4) / ((double)Math.max(1, bitmap0.getHeight())));
                    bitmap0 = Bitmap.createScaledBitmap(bitmap0, ((int)Math.ceil(((double)bitmap0.getWidth()) * f)), ((int)Math.ceil(((double)bitmap0.getHeight()) * f)), true);
                }
            }
            iconCompat1 = IconCompat.d(bitmap0);
        }
        h0.i = iconCompat1;
        Integer integer1 = notificationDetails0.color;
        if(integer1 != null) {
            h0.y = (int)integer1;
        }
        Boolean boolean4 = notificationDetails0.colorized;
        if(boolean4 != null) {
            h0.u = boolean4.booleanValue();
            h0.v = true;
        }
        Boolean boolean5 = notificationDetails0.showWhen;
        if(boolean5 != null) {
            h0.l = BooleanUtils.getValue(boolean5);
        }
        Long long0 = notificationDetails0.when;
        if(long0 != null) {
            h0.F.when = (long)long0;
        }
        Boolean boolean6 = notificationDetails0.usesChronometer;
        if(boolean6 != null) {
            h0.m = boolean6.booleanValue();
        }
        Boolean boolean7 = notificationDetails0.chronometerCountDown;
        if(boolean7 != null && Build.VERSION.SDK_INT >= 24) {
            boolean z1 = boolean7.booleanValue();
            if(h0.x == null) {
                h0.x = new Bundle();
            }
            h0.x.putBoolean("android.chronometerCountDown", z1);
        }
        if(BooleanUtils.getValue(notificationDetails0.fullScreenIntent)) {
            h0.h = pendingIntent0;
            h0.b(0x80, true);
        }
        if(!StringUtils.isNullOrEmpty(notificationDetails0.shortcutId).booleanValue()) {
            h0.B = notificationDetails0.shortcutId;
        }
        if(!StringUtils.isNullOrEmpty(notificationDetails0.subText).booleanValue()) {
            h0.o = h.a(notificationDetails0.subText);
        }
        Integer integer2 = notificationDetails0.number;
        if(integer2 != null) {
            h0.j = (int)integer2;
        }
        FlutterLocalNotificationsPlugin.setVisibility(notificationDetails0, h0);
        FlutterLocalNotificationsPlugin.applyGrouping(notificationDetails0, h0);
        FlutterLocalNotificationsPlugin.setSound(context0, notificationDetails0, h0);
        FlutterLocalNotificationsPlugin.setVibrationPattern(notificationDetails0, h0);
        FlutterLocalNotificationsPlugin.setLights(notificationDetails0, h0);
        FlutterLocalNotificationsPlugin.setStyle(context0, notificationDetails0, h0);
        FlutterLocalNotificationsPlugin.setProgress(notificationDetails0, h0);
        FlutterLocalNotificationsPlugin.setCategory(notificationDetails0, h0);
        FlutterLocalNotificationsPlugin.setTimeoutAfter(notificationDetails0, h0);
        Z1.e e1 = new Z1.e(h0);
        h h1 = (h)e1.d;
        v v5 = h1.n;
        if(v5 != null) {
            v5.b(e1);
        }
        if(v5 != null) {
            v5.e();
        }
        int v6 = Build.VERSION.SDK_INT;
        Notification.Builder notification$Builder0 = (Notification.Builder)e1.c;
        if(v6 >= 26) {
            notification1 = notification$Builder0.build();
        }
        else {
            int v7 = e1.a;
            if(v6 >= 24) {
                notification1 = notification$Builder0.build();
                if(v7 != 0) {
                    if(notification1.getGroup() != null && (notification1.flags & 0x200) != 0 && v7 == 2) {
                        Z1.e.c(notification1);
                    }
                    if(notification1.getGroup() != null && (notification1.flags & 0x200) == 0 && v7 == 1) {
                        Z1.e.c(notification1);
                    }
                }
            }
            else {
                notification$Builder0.setExtras(((Bundle)e1.e));
                notification1 = notification$Builder0.build();
                if(v7 != 0) {
                    if(notification1.getGroup() != null && (notification1.flags & 0x200) != 0 && v7 == 2) {
                        Z1.e.c(notification1);
                    }
                    if(notification1.getGroup() != null && (notification1.flags & 0x200) == 0 && v7 == 1) {
                        Z1.e.c(notification1);
                    }
                }
            }
        }
        if(v5 != null) {
            v5.d();
        }
        if(v5 != null) {
            h1.n.f();
        }
        if(v5 != null) {
            Bundle bundle1 = notification1.extras;
            if(bundle1 != null) {
                v5.a(bundle1);
            }
        }
        int[] arr_v = notificationDetails0.additionalFlags;
        if(arr_v != null && arr_v.length > 0) {
            for(int v8 = 0; v8 < arr_v.length; ++v8) {
                notification1.flags |= arr_v[v8];
            }
        }
        return notification1;
    }

    private void createNotificationChannel(m m0, o o0) {
        NotificationChannelDetails notificationChannelDetails0 = NotificationChannelDetails.from(((Map)m0.b));
        FlutterLocalNotificationsPlugin.setupNotificationChannel(this.applicationContext, notificationChannelDetails0);
        o0.b(null);
    }

    private void createNotificationChannelGroup(m m0, o o0) {
        int v = Build.VERSION.SDK_INT;
        if(v >= 26) {
            NotificationChannelGroupDetails notificationChannelGroupDetails0 = NotificationChannelGroupDetails.from(((Map)m0.b));
            NotificationManager notificationManager0 = (NotificationManager)this.applicationContext.getSystemService("notification");
            NotificationChannelGroup notificationChannelGroup0 = com.dexterous.flutterlocalnotifications.a.e(notificationChannelGroupDetails0.id, notificationChannelGroupDetails0.name);
            if(v >= 28) {
                notificationChannelGroup0.setDescription(notificationChannelGroupDetails0.description);
            }
            notificationManager0.createNotificationChannelGroup(notificationChannelGroup0);
        }
        o0.b(null);
    }

    private void deleteNotificationChannel(m m0, o o0) {
        if(Build.VERSION.SDK_INT >= 26) {
            ((NotificationManager)this.applicationContext.getSystemService("notification")).deleteNotificationChannel(((String)m0.b));
        }
        o0.b(null);
    }

    private void deleteNotificationChannelGroup(m m0, o o0) {
        if(Build.VERSION.SDK_INT >= 26) {
            ((NotificationManager)this.applicationContext.getSystemService("notification")).deleteNotificationChannelGroup(((String)m0.b));
        }
        o0.b(null);
    }

    private Map describeIcon(IconCompat iconCompat0) {
        String s;
        IconSource iconSource0;
        if(iconCompat0 == null) {
            return null;
        }
        switch(iconCompat0.h()) {
            case 2: {
                iconSource0 = IconSource.DrawableResource;
                int v = iconCompat0.g();
                s = this.applicationContext.getResources().getResourceEntryName(v);
                break;
            }
            case 4: {
                iconSource0 = IconSource.ContentUri;
                s = iconCompat0.i().toString();
                break;
            }
            default: {
                return null;
            }
        }
        Map map0 = new HashMap();
        ((HashMap)map0).put("source", iconSource0.ordinal());
        ((HashMap)map0).put("data", s);
        return map0;
    }

    private Map describePerson(D d0) {
        if(d0 == null) {
            return null;
        }
        Map map0 = new HashMap();
        ((HashMap)map0).put("key", d0.d);
        ((HashMap)map0).put("name", d0.a);
        ((HashMap)map0).put("uri", d0.c);
        ((HashMap)map0).put("bot", Boolean.valueOf(d0.e));
        ((HashMap)map0).put("important", Boolean.valueOf(d0.f));
        ((HashMap)map0).put("icon", this.describeIcon(d0.b));
        return map0;
    }

    // 去混淆评级： 低(25)
    private NotificationDetails extractNotificationDetails(o o0, Map map0) {
        NotificationDetails notificationDetails0 = NotificationDetails.from(map0);
        return this.hasInvalidIcon(o0, notificationDetails0.icon) || this.hasInvalidLargeIcon(o0, notificationDetails0.largeIcon, notificationDetails0.largeIconBitmapSource) || this.hasInvalidBigPictureResources(o0, notificationDetails0) || this.hasInvalidRawSoundResource(o0, notificationDetails0) || this.hasInvalidLedDetails(o0, notificationDetails0) ? null : notificationDetails0;
    }

    public static Map extractNotificationResponseMap(Intent intent0) {
        int v = intent0.getIntExtra("notificationId", 0);
        Map map0 = new HashMap();
        ((HashMap)map0).put("notificationId", v);
        ((HashMap)map0).put("notificationTag", intent0.getStringExtra("notificationTag"));
        ((HashMap)map0).put("actionId", intent0.getStringExtra("actionId"));
        ((HashMap)map0).put("payload", intent0.getStringExtra("payload"));
        Bundle bundle0 = RemoteInput.getResultsFromIntent(intent0);
        if(bundle0 != null) {
            ((HashMap)map0).put("input", bundle0.getString("FlutterLocalNotificationsPluginInputResult"));
        }
        if("SELECT_NOTIFICATION".equals(intent0.getAction())) {
            ((HashMap)map0).put("notificationResponseType", 0);
        }
        if("SELECT_FOREGROUND_NOTIFICATION".equals(intent0.getAction())) {
            ((HashMap)map0).put("notificationResponseType", 1);
        }
        return map0;
    }

    private static Spanned fromHtml(String s) {
        if(s == null) {
            return null;
        }
        return Build.VERSION.SDK_INT < 24 ? Html.fromHtml(s) : E.c.h(s);
    }

    private void getActiveNotificationMessagingStyle(m m0, o o0) {
        Notification notification0;
        if(Build.VERSION.SDK_INT < 23) {
            o0.a("unsupported_os_version", "Android version must be 6.0 or newer to use getActiveNotificationMessagingStyle", null);
            return;
        }
        NotificationManager notificationManager0 = (NotificationManager)this.applicationContext.getSystemService("notification");
        try {
            int v = (int)(((Integer)((Map)m0.b).get("id")));
            String s = (String)((Map)m0.b).get("tag");
            StatusBarNotification[] arr_statusBarNotification = notificationManager0.getActiveNotifications();
            for(int v1 = 0; true; ++v1) {
                notification0 = null;
                if(v1 >= arr_statusBarNotification.length) {
                    break;
                }
                StatusBarNotification statusBarNotification0 = arr_statusBarNotification[v1];
                if(statusBarNotification0.getId() == v && (s == null || s.equals(statusBarNotification0.getTag()))) {
                    notification0 = statusBarNotification0.getNotification();
                    break;
                }
            }
            if(notification0 == null) {
                o0.b(null);
                return;
            }
            u u0 = u.h(notification0);
            if(u0 == null) {
                o0.b(null);
                return;
            }
            HashMap hashMap0 = new HashMap();
            hashMap0.put("groupConversation", Boolean.valueOf(u0.i()));
            hashMap0.put("person", this.describePerson(u0.g));
            hashMap0.put("conversationTitle", u0.h);
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: u0.e) {
                HashMap hashMap1 = new HashMap();
                hashMap1.put("text", ((w.t)object0).a);
                hashMap1.put("timestamp", ((w.t)object0).b);
                hashMap1.put("person", this.describePerson(((w.t)object0).c));
                Uri uri0 = ((w.t)object0).f;
                if(uri0 != null) {
                    hashMap1.put("dataUri", uri0.toString());
                }
                String s1 = ((w.t)object0).e;
                if(s1 != null) {
                    hashMap1.put("dataMimeType", s1);
                }
                arrayList0.add(hashMap1);
            }
            hashMap0.put("messages", arrayList0);
            o0.b(hashMap0);
            return;
        }
        catch(Throwable throwable0) {
        }
        o0.a("getActiveNotificationMessagingStyleError", throwable0.getMessage(), Log.getStackTraceString(throwable0));
    }

    private void getActiveNotifications(o o0) {
        if(Build.VERSION.SDK_INT < 23) {
            o0.a("unsupported_os_version", "Android version must be 6.0 or newer to use getActiveNotifications", null);
            return;
        }
        NotificationManager notificationManager0 = (NotificationManager)this.applicationContext.getSystemService("notification");
        try {
            StatusBarNotification[] arr_statusBarNotification = notificationManager0.getActiveNotifications();
            ArrayList arrayList0 = new ArrayList();
            for(int v = 0; v < arr_statusBarNotification.length; ++v) {
                StatusBarNotification statusBarNotification0 = arr_statusBarNotification[v];
                HashMap hashMap0 = new HashMap();
                hashMap0.put("id", statusBarNotification0.getId());
                Notification notification0 = statusBarNotification0.getNotification();
                if(Build.VERSION.SDK_INT >= 26) {
                    hashMap0.put("channelId", notification0.getChannelId());
                }
                hashMap0.put("tag", statusBarNotification0.getTag());
                hashMap0.put("groupKey", notification0.getGroup());
                hashMap0.put("title", notification0.extras.getCharSequence("android.title"));
                hashMap0.put("body", notification0.extras.getCharSequence("android.text"));
                hashMap0.put("bigText", notification0.extras.getCharSequence("android.bigText"));
                arrayList0.add(hashMap0);
            }
            o0.b(arrayList0);
            return;
        }
        catch(Throwable throwable0) {
        }
        o0.a("unsupported_os_version", throwable0.getMessage(), Log.getStackTraceString(throwable0));
    }

    private static AlarmManager getAlarmManager(Context context0) {
        return (AlarmManager)context0.getSystemService("alarm");
    }

    private static Bitmap getBitmapFromSource(Context context0, Object object0, BitmapSource bitmapSource0) {
        if(bitmapSource0 == BitmapSource.DrawableResource) {
            return BitmapFactory.decodeResource(context0.getResources(), FlutterLocalNotificationsPlugin.getDrawableResourceId(context0, ((String)object0)));
        }
        if(bitmapSource0 == BitmapSource.FilePath) {
            return BitmapFactory.decodeFile(((String)object0));
        }
        if(bitmapSource0 == BitmapSource.ByteArray) {
            byte[] arr_b = FlutterLocalNotificationsPlugin.castObjectToByteArray(object0);
            return BitmapFactory.decodeByteArray(arr_b, 0, arr_b.length);
        }
        return null;
    }

    private static PendingIntent getBroadcastPendingIntent(Context context0, int v, Intent intent0) {
        return Build.VERSION.SDK_INT < 23 ? PendingIntent.getBroadcast(context0, v, intent0, 0x8000000) : PendingIntent.getBroadcast(context0, v, intent0, 0xC000000);
    }

    private void getCallbackHandle(o o0) {
        o0.b(this.applicationContext.getSharedPreferences("flutter_local_notifications_plugin", 0).getLong("com.dexterous.flutterlocalnotifications.CALLBACK_HANDLE_KEY", -1L));
    }

    private static int getDrawableResourceId(Context context0, String s) {
        return context0.getResources().getIdentifier(s, "drawable", "kzs.th000.tsdm_client");
    }

    private static IconCompat getIconFromSource(Context context0, Object object0, IconSource iconSource0) {
        int v = com.dexterous.flutterlocalnotifications.b.b[iconSource0.ordinal()];
        switch(v) {
            case 1: {
                int v1 = FlutterLocalNotificationsPlugin.getDrawableResourceId(context0, ((String)object0));
                context0.getClass();
                return IconCompat.e(context0.getResources(), "kzs.th000.tsdm_client", v1);
            }
            case 2: {
                return IconCompat.d(BitmapFactory.decodeFile(((String)object0)));
            }
            case 3: {
                ((String)object0).getClass();
                IconCompat iconCompat1 = new IconCompat(4);
                iconCompat1.b = (String)object0;
                return iconCompat1;
            }
            case 4: {
                try {
                    W0.e e0 = (W0.e)I1.u.H().j;
                    AssetFileDescriptor assetFileDescriptor0 = context0.getAssets().openFd(e0.d.b + "/" + ((String)object0));
                    FileInputStream fileInputStream0 = assetFileDescriptor0.createInputStream();
                    IconCompat iconCompat2 = IconCompat.d(BitmapFactory.decodeStream(fileInputStream0));
                    fileInputStream0.close();
                    assetFileDescriptor0.close();
                    return iconCompat2;
                }
                catch(IOException iOException0) {
                    throw new RuntimeException(iOException0);
                }
            }
            default: {
                if(v != 5) {
                    return null;
                }
                byte[] arr_b = FlutterLocalNotificationsPlugin.castObjectToByteArray(object0);
                IconCompat iconCompat0 = new IconCompat(3);
                iconCompat0.b = arr_b;
                iconCompat0.e = 0;
                iconCompat0.f = arr_b.length;
                return iconCompat0;
            }
        }
    }

    private static Intent getLaunchIntent(Context context0) {
        return context0.getPackageManager().getLaunchIntentForPackage("kzs.th000.tsdm_client");
    }

    private HashMap getMappedNotificationChannel(NotificationChannel notificationChannel0) {
        HashMap hashMap0 = new HashMap();
        if(Build.VERSION.SDK_INT >= 26) {
            hashMap0.put("id", notificationChannel0.getId());
            hashMap0.put("name", notificationChannel0.getName());
            hashMap0.put("description", notificationChannel0.getDescription());
            hashMap0.put("groupId", notificationChannel0.getGroup());
            hashMap0.put("showBadge", Boolean.valueOf(notificationChannel0.canShowBadge()));
            hashMap0.put("importance", notificationChannel0.getImportance());
            Uri uri0 = notificationChannel0.getSound();
            if(uri0 == null) {
                hashMap0.put("sound", null);
                hashMap0.put("playSound", Boolean.FALSE);
            }
            else {
                hashMap0.put("playSound", Boolean.TRUE);
                List list0 = Arrays.asList(SoundSource.values());
                if(uri0.getScheme().equals("android.resource")) {
                    String[] arr_s = uri0.toString().split("/");
                    String s = arr_s[arr_s.length - 1];
                    Integer integer0 = this.tryParseInt(s);
                    if(integer0 == null) {
                        hashMap0.put("soundSource", list0.indexOf(SoundSource.RawResource));
                        hashMap0.put("sound", s);
                    }
                    else {
                        try {
                            String s1 = this.applicationContext.getResources().getResourceEntryName(((int)integer0));
                            if(s1 != null) {
                                hashMap0.put("soundSource", list0.indexOf(SoundSource.RawResource));
                                hashMap0.put("sound", s1);
                            }
                        }
                        catch(Exception unused_ex) {
                            hashMap0.put("sound", null);
                            hashMap0.put("playSound", Boolean.FALSE);
                        }
                    }
                }
                else {
                    hashMap0.put("soundSource", list0.indexOf(SoundSource.Uri));
                    hashMap0.put("sound", uri0.toString());
                }
            }
            hashMap0.put("bypassDnd", Boolean.valueOf(notificationChannel0.canBypassDnd()));
            hashMap0.put("enableVibration", Boolean.valueOf(notificationChannel0.shouldVibrate()));
            hashMap0.put("vibrationPattern", notificationChannel0.getVibrationPattern());
            hashMap0.put("enableLights", Boolean.valueOf(notificationChannel0.shouldShowLights()));
            hashMap0.put("ledColor", notificationChannel0.getLightColor());
            AudioAttributes audioAttributes0 = notificationChannel0.getAudioAttributes();
            hashMap0.put("audioAttributesUsage", ((int)(audioAttributes0 == null ? 5 : audioAttributes0.getUsage())));
        }
        return hashMap0;
    }

    private static String getNextFireDate(NotificationDetails notificationDetails0) {
        ScheduledNotificationRepeatFrequency scheduledNotificationRepeatFrequency0 = notificationDetails0.scheduledNotificationRepeatFrequency;
        if(scheduledNotificationRepeatFrequency0 == ScheduledNotificationRepeatFrequency.Daily) {
            LocalDateTime localDateTime0 = LocalDateTime.parse(notificationDetails0.scheduledDateTime).plusDays(1L);
            return DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(localDateTime0);
        }
        if(scheduledNotificationRepeatFrequency0 == ScheduledNotificationRepeatFrequency.Weekly) {
            LocalDateTime localDateTime1 = LocalDateTime.parse(notificationDetails0.scheduledDateTime).plusWeeks(1L);
            return DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(localDateTime1);
        }
        return null;
    }

    private static String getNextFireDateMatchingDateTimeComponents(NotificationDetails notificationDetails0) {
        ZoneId zoneId0 = ZoneId.of(notificationDetails0.timeZoneName);
        ZonedDateTime zonedDateTime0 = ZonedDateTime.of(LocalDateTime.parse(notificationDetails0.scheduledDateTime), zoneId0);
        ZonedDateTime zonedDateTime1 = ZonedDateTime.now(zoneId0);
        ZonedDateTime zonedDateTime2;
        for(zonedDateTime2 = ZonedDateTime.of(zonedDateTime1.getYear(), zonedDateTime1.getMonthValue(), zonedDateTime1.getDayOfMonth(), zonedDateTime0.getHour(), zonedDateTime0.getMinute(), zonedDateTime0.getSecond(), zonedDateTime0.getNano(), zoneId0); zonedDateTime2.isBefore(zonedDateTime1); zonedDateTime2 = zonedDateTime2.plusDays(1L)) {
        }
        DateTimeComponents dateTimeComponents0 = notificationDetails0.matchDateTimeComponents;
        if(dateTimeComponents0 == DateTimeComponents.Time) {
            return DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(zonedDateTime2);
        }
        if(dateTimeComponents0 == DateTimeComponents.DayOfWeekAndTime) {
            while(zonedDateTime2.getDayOfWeek() != zonedDateTime0.getDayOfWeek()) {
                zonedDateTime2 = zonedDateTime2.plusDays(1L);
            }
            return DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(zonedDateTime2);
        }
        if(dateTimeComponents0 == DateTimeComponents.DayOfMonthAndTime) {
            while(zonedDateTime2.getDayOfMonth() != zonedDateTime0.getDayOfMonth()) {
                zonedDateTime2 = zonedDateTime2.plusDays(1L);
            }
            return DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(zonedDateTime2);
        }
        if(dateTimeComponents0 == DateTimeComponents.DateAndTime) {
            while(zonedDateTime2.getMonthValue() != zonedDateTime0.getMonthValue() || zonedDateTime2.getDayOfMonth() != zonedDateTime0.getDayOfMonth()) {
                zonedDateTime2 = zonedDateTime2.plusDays(1L);
            }
            return DateTimeFormatter.ISO_LOCAL_DATE_TIME.format(zonedDateTime2);
        }
        return null;
    }

    private void getNotificationAppLaunchDetails(o o0) {
        HashMap hashMap0 = new HashMap();
        Boolean boolean0 = Boolean.FALSE;
        Activity activity0 = this.mainActivity;
        if(activity0 != null) {
            Intent intent0 = activity0.getIntent();
            boolean z = intent0 != null && ("SELECT_NOTIFICATION".equals(intent0.getAction()) || "SELECT_FOREGROUND_NOTIFICATION".equals(intent0.getAction())) && !FlutterLocalNotificationsPlugin.launchedActivityFromHistory(intent0);
            Boolean boolean1 = Boolean.valueOf(z);
            if(z) {
                hashMap0.put("notificationResponse", FlutterLocalNotificationsPlugin.extractNotificationResponseMap(intent0));
            }
            boolean0 = boolean1;
        }
        hashMap0.put("notificationLaunchedApp", boolean0);
        o0.b(hashMap0);
    }

    private void getNotificationChannels(o o0) {
        List list0;
        try {
            w.C c0 = FlutterLocalNotificationsPlugin.getNotificationManager(this.applicationContext);
            if(Build.VERSION.SDK_INT >= 26) {
                list0 = A.b.c(c0.b);
            }
            else {
                c0.getClass();
                list0 = Collections.EMPTY_LIST;
            }
            ArrayList arrayList0 = new ArrayList();
            for(Object object0: list0) {
                arrayList0.add(this.getMappedNotificationChannel(((NotificationChannel)object0)));
            }
            o0.b(arrayList0);
            return;
        }
        catch(Throwable throwable0) {
        }
        o0.a("getNotificationChannelsError", throwable0.getMessage(), Log.getStackTraceString(throwable0));
    }

    private static w.C getNotificationManager(Context context0) {
        return new w.C(context0);
    }

    private boolean hasInvalidBigPictureResources(o o0, NotificationDetails notificationDetails0) {
        if(notificationDetails0.style == NotificationStyle.BigPicture) {
            BigPictureStyleInformation bigPictureStyleInformation0 = (BigPictureStyleInformation)notificationDetails0.styleInformation;
            if(this.hasInvalidLargeIcon(o0, bigPictureStyleInformation0.largeIcon, bigPictureStyleInformation0.largeIconBitmapSource)) {
                return true;
            }
            BitmapSource bitmapSource0 = bigPictureStyleInformation0.bigPictureBitmapSource;
            if(bitmapSource0 == BitmapSource.DrawableResource) {
                String s = (String)bigPictureStyleInformation0.bigPicture;
                return StringUtils.isNullOrEmpty(s).booleanValue() && !FlutterLocalNotificationsPlugin.isValidDrawableResource(this.applicationContext, s, o0, "invalid_big_picture");
            }
            if(bitmapSource0 == BitmapSource.FilePath) {
                return StringUtils.isNullOrEmpty(((String)bigPictureStyleInformation0.bigPicture)).booleanValue();
            }
            if(bitmapSource0 == BitmapSource.ByteArray) {
                byte[] arr_b = (byte[])bigPictureStyleInformation0.bigPicture;
                return arr_b == null || arr_b.length == 0;
            }
        }
        return false;
    }

    // 去混淆评级： 低(20)
    private boolean hasInvalidIcon(o o0, String s) {
        return !StringUtils.isNullOrEmpty(s).booleanValue() && !FlutterLocalNotificationsPlugin.isValidDrawableResource(this.applicationContext, s, o0, "invalid_icon");
    }

    // 去混淆评级： 低(20)
    private boolean hasInvalidLargeIcon(o o0, Object object0, BitmapSource bitmapSource0) {
        return bitmapSource0 == BitmapSource.DrawableResource || bitmapSource0 == BitmapSource.FilePath ? !StringUtils.isNullOrEmpty(((String)object0)).booleanValue() && bitmapSource0 == BitmapSource.DrawableResource && !FlutterLocalNotificationsPlugin.isValidDrawableResource(this.applicationContext, ((String)object0), o0, "invalid_large_icon") : bitmapSource0 == BitmapSource.ByteArray && ((byte[])object0).length == 0;
    }

    private boolean hasInvalidLedDetails(o o0, NotificationDetails notificationDetails0) {
        if(notificationDetails0.ledColor != null && (notificationDetails0.ledOnMs == null || notificationDetails0.ledOffMs == null)) {
            o0.a("invalid_led_details", "Must specify both ledOnMs and ledOffMs to configure the blink cycle on older versions of Android before Oreo", null);
            return true;
        }
        return false;
    }

    private boolean hasInvalidRawSoundResource(o o0, NotificationDetails notificationDetails0) {
        if(!StringUtils.isNullOrEmpty(notificationDetails0.sound).booleanValue() && ((notificationDetails0.soundSource == null || notificationDetails0.soundSource == SoundSource.RawResource) && this.applicationContext.getResources().getIdentifier(notificationDetails0.sound, "raw", "kzs.th000.tsdm_client") == 0)) {
            o0.a("invalid_sound", "The resource " + notificationDetails0.sound + " could not be found. Please make sure it has been added as a raw resource to your Android head project.", null);
            return true;
        }
        return false;
    }

    public void hasNotificationPolicyAccess(o o0) {
        if(Build.VERSION.SDK_INT < 23) {
            o0.b(Boolean.FALSE);
            return;
        }
        o0.b(Boolean.valueOf(((NotificationManager)this.applicationContext.getSystemService("notification")).isNotificationPolicyAccessGranted()));
    }

    private void initialize(m m0, o o0) {
        String s = (String)((Map)m0.b).get("defaultIcon");
        if(!FlutterLocalNotificationsPlugin.isValidDrawableResource(this.applicationContext, s, o0, "invalid_icon")) {
            return;
        }
        Long long0 = n1.m.l(m0.a("dispatcher_handle"));
        Long long1 = n1.m.l(m0.a("callback_handle"));
        if(long0 != null && long1 != null) {
            Context context0 = this.applicationContext;
            context0.getSharedPreferences("flutter_local_notifications_plugin", 0).edit().putLong("com.dexterous.flutterlocalnotifications.CALLBACK_DISPATCHER_HANDLE_KEY", ((long)long0)).apply();
            context0.getSharedPreferences("flutter_local_notifications_plugin", 0).edit().putLong("com.dexterous.flutterlocalnotifications.CALLBACK_HANDLE_KEY", ((long)long1)).apply();
        }
        this.applicationContext.getSharedPreferences("notification_plugin_cache", 0).edit().putString("defaultIcon", s).apply();
        o0.b(Boolean.TRUE);
    }

    private static boolean isValidDrawableResource(Context context0, String s, o o0, String s1) {
        if(context0.getResources().getIdentifier(s, "drawable", "kzs.th000.tsdm_client") == 0) {
            o0.a(s1, "The resource " + s + " could not be found. Please make sure it has been added as a drawable resource to your Android head project.", null);
            return false;
        }
        return true;
    }

    private static boolean launchedActivityFromHistory(Intent intent0) {
        return intent0 != null && (intent0.getFlags() & 0x100000) == 0x100000;
    }

    private static ArrayList loadScheduledNotifications(Context context0) {
        class com.dexterous.flutterlocalnotifications.FlutterLocalNotificationsPlugin.a extends C0.a {
            public com.dexterous.flutterlocalnotifications.FlutterLocalNotificationsPlugin.a() {
                super();
            }
        }

        ArrayList arrayList0 = new ArrayList();
        String s = context0.getSharedPreferences("scheduled_notifications", 0).getString("scheduled_notifications", null);
        return s == null ? arrayList0 : ((ArrayList)FlutterLocalNotificationsPlugin.buildGson().b(s, new com.dexterous.flutterlocalnotifications.FlutterLocalNotificationsPlugin.a().b));
    }

    @Override  // c1.r
    public boolean onActivityResult(int v, int v1, Intent intent0) {
        if(v != 1 && v != 2 && v != 3 && v != 4) {
            return false;
        }
        d d0 = d.i;
        if(this.permissionRequestProgress == d.l && v == 2 && Build.VERSION.SDK_INT >= 0x1F) {
            AlarmManager alarmManager0 = FlutterLocalNotificationsPlugin.getAlarmManager(this.applicationContext);
            this.callback.b(alarmManager0.canScheduleExactAlarms());
            this.permissionRequestProgress = d0;
        }
        if(this.permissionRequestProgress == d.m && v == 3 && Build.VERSION.SDK_INT >= 34) {
            NotificationManager notificationManager0 = (NotificationManager)this.applicationContext.getSystemService("notification");
            this.callback.b(notificationManager0.canUseFullScreenIntent());
            this.permissionRequestProgress = d0;
        }
        if(this.permissionRequestProgress == d.k && v == 4 && Build.VERSION.SDK_INT >= 23) {
            NotificationManager notificationManager1 = (NotificationManager)this.applicationContext.getSystemService("notification");
            this.callback.b(notificationManager1.isNotificationPolicyAccessGranted());
            this.permissionRequestProgress = d0;
        }
        return true;
    }

    @Override  // Z0.a
    public void onAttachedToActivity(Z0.b b0) {
        ((HashSet)((M0)b0).n).add(this);
        ((HashSet)((M0)b0).l).add(this);
        ((M0)b0).a(this);
        this.mainActivity = (S0.d)((M0)b0).j;
        Intent intent0 = ((S0.d)((M0)b0).j).getIntent();
        if(!FlutterLocalNotificationsPlugin.launchedActivityFromHistory(intent0) && "SELECT_FOREGROUND_NOTIFICATION".equals(intent0.getAction())) {
            this.processForegroundNotificationAction(intent0, FlutterLocalNotificationsPlugin.extractNotificationResponseMap(intent0));
        }
    }

    @Override  // Y0.b
    public void onAttachedToEngine(Y0.a a0) {
        this.applicationContext = a0.a;
        p p0 = new p(a0.b, "dexterous.com/flutter/local_notifications");
        this.channel = p0;
        p0.b(this);
    }

    @Override  // Z0.a
    public void onDetachedFromActivity() {
        this.mainActivity = null;
    }

    @Override  // Z0.a
    public void onDetachedFromActivityForConfigChanges() {
        this.mainActivity = null;
    }

    @Override  // Y0.b
    public void onDetachedFromEngine(Y0.a a0) {
        this.channel.b(null);
        this.channel = null;
        this.applicationContext = null;
    }

    @Override  // c1.n
    public void onMethodCall(m m0, o o0) {
        m0.a.getClass();
        switch(m0.a) {
            case "areNotificationsEnabled": {
                this.areNotificationsEnabled(o0);
                return;
            }
            case "canScheduleExactNotifications": {
                this.setCanScheduleExactNotifications(o0);
                return;
            }
            case "cancel": {
                this.cancel(m0, o0);
                return;
            }
            case "cancelAll": {
                this.cancelAllNotifications(o0);
                return;
            }
            case "cancelAllPendingNotifications": {
                this.cancelAllPendingNotifications(o0);
                return;
            }
            case "createNotificationChannel": {
                this.createNotificationChannel(m0, o0);
                return;
            }
            case "createNotificationChannelGroup": {
                this.createNotificationChannelGroup(m0, o0);
                return;
            }
            case "deleteNotificationChannel": {
                this.deleteNotificationChannel(m0, o0);
                return;
            }
            case "deleteNotificationChannelGroup": {
                this.deleteNotificationChannelGroup(m0, o0);
                return;
            }
            case "getActiveNotificationMessagingStyle": {
                this.getActiveNotificationMessagingStyle(m0, o0);
                return;
            }
            case "getActiveNotifications": {
                this.getActiveNotifications(o0);
                return;
            }
            case "getCallbackHandle": {
                this.getCallbackHandle(o0);
                return;
            }
            case "getNotificationAppLaunchDetails": {
                this.getNotificationAppLaunchDetails(o0);
                return;
            }
            case "getNotificationChannels": {
                this.getNotificationChannels(o0);
                return;
            }
            case "hasNotificationPolicyAccess": {
                this.hasNotificationPolicyAccess(o0);
                return;
            }
            case "initialize": {
                this.initialize(m0, o0);
                return;
            }
            case "pendingNotificationRequests": {
                this.pendingNotificationRequests(o0);
                return;
            }
            case "periodicallyShow": {
                this.repeat(m0, o0);
                return;
            }
            case "periodicallyShowWithDuration": {
                this.repeat(m0, o0);
                return;
            }
            case "requestExactAlarmsPermission": {
                this.requestExactAlarmsPermission(new H0.b(o0, 2));
                return;
            }
            case "requestFullScreenIntentPermission": {
                this.requestFullScreenIntentPermission(new H0.b(o0, 3));
                return;
            }
            case "requestNotificationPolicyAccess": {
                this.requestNotificationPolicyAccess(new H0.b(o0, 4));
                return;
            }
            case "requestNotificationsPermission": {
                this.requestNotificationsPermission(new H0.b(o0, 1));
                return;
            }
            case "show": {
                this.show(m0, o0);
                return;
            }
            case "startForegroundService": {
                this.startForegroundService(m0, o0);
                return;
            }
            case "stopForegroundService": {
                this.stopForegroundService(o0);
                return;
            }
            case "zonedSchedule": {
                this.zonedSchedule(m0, o0);
                return;
            }
            default: {
                o0.c();
            }
        }
    }

    @Override  // c1.s
    public boolean onNewIntent(Intent intent0) {
        boolean z = this.sendNotificationPayloadMessage(intent0).booleanValue();
        if(z) {
            Activity activity0 = this.mainActivity;
            if(activity0 != null) {
                activity0.setIntent(intent0);
            }
        }
        return z;
    }

    @Override  // Z0.a
    public void onReattachedToActivityForConfigChanges(Z0.b b0) {
        ((HashSet)((M0)b0).n).add(this);
        ((HashSet)((M0)b0).l).add(this);
        ((M0)b0).a(this);
        this.mainActivity = (S0.d)((M0)b0).j;
    }

    @Override  // c1.t
    public boolean onRequestPermissionsResult(int v, String[] arr_s, int[] arr_v) {
        boolean z = false;
        if(this.permissionRequestProgress == d.j && v == 1) {
            if(arr_v.length > 0 && arr_v[0] == 0) {
                z = true;
            }
            this.callback.b(z);
            this.permissionRequestProgress = d.i;
        }
        return z;
    }

    private void pendingNotificationRequests(o o0) {
        ArrayList arrayList0 = FlutterLocalNotificationsPlugin.loadScheduledNotifications(this.applicationContext);
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: arrayList0) {
            HashMap hashMap0 = new HashMap();
            hashMap0.put("id", ((NotificationDetails)object0).id);
            hashMap0.put("title", ((NotificationDetails)object0).title);
            hashMap0.put("body", ((NotificationDetails)object0).body);
            hashMap0.put("payload", ((NotificationDetails)object0).payload);
            arrayList1.add(hashMap0);
        }
        o0.b(arrayList1);
    }

    private void processForegroundNotificationAction(Intent intent0, Map map0) {
        if(intent0.getBooleanExtra("cancelNotification", false)) {
            new w.C(this.applicationContext).b(((int)(((Integer)map0.get("notificationId")))), null);
        }
    }

    public static void removeNotificationFromCache(Context context0, Integer integer0) {
        ArrayList arrayList0 = FlutterLocalNotificationsPlugin.loadScheduledNotifications(context0);
        Iterator iterator0 = arrayList0.iterator();
        while(iterator0.hasNext()) {
            Object object0 = iterator0.next();
            if(((NotificationDetails)object0).id.equals(integer0)) {
                iterator0.remove();
                break;
            }
            if(false) {
                break;
            }
        }
        FlutterLocalNotificationsPlugin.saveScheduledNotifications(context0, arrayList0);
    }

    private void repeat(m m0, o o0) {
        NotificationDetails notificationDetails0 = this.extractNotificationDetails(o0, ((Map)m0.b));
        if(notificationDetails0 != null) {
            try {
                FlutterLocalNotificationsPlugin.repeatNotification(this.applicationContext, notificationDetails0, Boolean.TRUE);
                o0.b(null);
            }
            catch(c c0) {
                o0.a(c0.i, c0.getMessage(), null);
            }
        }
    }

    private static void repeatNotification(Context context0, NotificationDetails notificationDetails0, Boolean boolean0) {
        long v = FlutterLocalNotificationsPlugin.calculateRepeatIntervalMilliseconds(notificationDetails0);
        long v1 = (long)notificationDetails0.calledAt;
        if(notificationDetails0.repeatTime != null) {
            Calendar calendar0 = Calendar.getInstance();
            calendar0.setTimeInMillis(System.currentTimeMillis());
            calendar0.set(11, ((int)notificationDetails0.repeatTime.hour));
            calendar0.set(12, ((int)notificationDetails0.repeatTime.minute));
            calendar0.set(13, ((int)notificationDetails0.repeatTime.second));
            Integer integer0 = notificationDetails0.day;
            if(integer0 != null) {
                calendar0.set(7, ((int)integer0));
            }
            v1 = calendar0.getTimeInMillis();
        }
        long v2 = FlutterLocalNotificationsPlugin.calculateNextNotificationTrigger(v1, v);
        String s = FlutterLocalNotificationsPlugin.buildGson().f(notificationDetails0);
        Intent intent0 = new Intent(context0, ScheduledNotificationReceiver.class);
        intent0.putExtra("notificationDetails", s);
        PendingIntent pendingIntent0 = FlutterLocalNotificationsPlugin.getBroadcastPendingIntent(context0, ((int)notificationDetails0.id), intent0);
        AlarmManager alarmManager0 = FlutterLocalNotificationsPlugin.getAlarmManager(context0);
        if(notificationDetails0.scheduleMode == null) {
            notificationDetails0.scheduleMode = ScheduleMode.inexact;
        }
        alarmManager0.setInexactRepeating(0, v2, v, pendingIntent0);
        if(boolean0.booleanValue()) {
            FlutterLocalNotificationsPlugin.saveScheduledNotification(context0, notificationDetails0);
        }
    }

    public void requestExactAlarmsPermission(g g0) {
        d d0 = d.i;
        if(this.permissionRequestProgress != d0) {
            g0.c();
            return;
        }
        this.callback = g0;
        if(Build.VERSION.SDK_INT >= 0x1F) {
            if(!FlutterLocalNotificationsPlugin.getAlarmManager(this.applicationContext).canScheduleExactAlarms()) {
                this.permissionRequestProgress = d.l;
                this.mainActivity.startActivityForResult(new Intent("android.settings.REQUEST_SCHEDULE_EXACT_ALARM", Uri.parse("package:kzs.th000.tsdm_client")), 2);
                return;
            }
            this.callback.b(true);
            this.permissionRequestProgress = d0;
            return;
        }
        g0.b(true);
    }

    public void requestFullScreenIntentPermission(g g0) {
        d d0 = d.i;
        if(this.permissionRequestProgress != d0) {
            g0.c();
            return;
        }
        this.callback = g0;
        if(Build.VERSION.SDK_INT >= 34) {
            NotificationManager notificationManager0 = (NotificationManager)this.applicationContext.getSystemService("notification");
            FlutterLocalNotificationsPlugin.getAlarmManager(this.applicationContext);
            if(!notificationManager0.canUseFullScreenIntent()) {
                this.permissionRequestProgress = d.m;
                this.mainActivity.startActivityForResult(new Intent("android.settings.MANAGE_APP_USE_FULL_SCREEN_INTENT", Uri.parse("package:kzs.th000.tsdm_client")), 3);
                return;
            }
            this.callback.b(true);
            this.permissionRequestProgress = d0;
            return;
        }
        g0.b(true);
    }

    public void requestNotificationPolicyAccess(g g0) {
        if(Build.VERSION.SDK_INT < 23) {
            g0.b(false);
            return;
        }
        d d0 = d.i;
        if(this.permissionRequestProgress != d0) {
            g0.c();
            return;
        }
        this.callback = g0;
        if(((NotificationManager)this.applicationContext.getSystemService("notification")).isNotificationPolicyAccessGranted()) {
            this.callback.b(true);
            this.permissionRequestProgress = d0;
            return;
        }
        this.permissionRequestProgress = d.k;
        this.mainActivity.startActivityForResult(new Intent("android.settings.NOTIFICATION_POLICY_ACCESS_SETTINGS"), 4);
    }

    public void requestNotificationsPermission(g g0) {
        d d0 = d.i;
        if(this.permissionRequestProgress != d0) {
            g0.c();
            return;
        }
        this.callback = g0;
        if(Build.VERSION.SDK_INT >= 33) {
            if(n1.m.a(this.mainActivity, "android.permission.POST_NOTIFICATIONS") == 0) {
                this.callback.b(true);
                this.permissionRequestProgress = d0;
                return;
            }
            this.permissionRequestProgress = d.j;
            n1.m.m(this.mainActivity, new String[]{"android.permission.POST_NOTIFICATIONS"}, 1);
            return;
        }
        w.C c0 = new w.C(this.mainActivity);
        this.callback.b(c0.a());
    }

    public static void rescheduleNotifications(Context context0) {
        for(Object object0: FlutterLocalNotificationsPlugin.loadScheduledNotifications(context0)) {
            NotificationDetails notificationDetails0 = (NotificationDetails)object0;
            try {
                if(notificationDetails0.repeatInterval == null && notificationDetails0.repeatIntervalMilliseconds == null) {
                    if(notificationDetails0.timeZoneName == null) {
                        FlutterLocalNotificationsPlugin.scheduleNotification(context0, notificationDetails0, Boolean.FALSE);
                    }
                    else {
                        FlutterLocalNotificationsPlugin.zonedScheduleNotification(context0, notificationDetails0, Boolean.FALSE);
                    }
                    continue;
                }
                FlutterLocalNotificationsPlugin.repeatNotification(context0, notificationDetails0, Boolean.FALSE);
                continue;
            }
            catch(c c0) {
            }
            Log.e("FLTLocalNotifPlugin", c0.getMessage());
            FlutterLocalNotificationsPlugin.removeNotificationFromCache(context0, notificationDetails0.id);
        }
    }

    private static Uri retrieveSoundResourceUri(Context context0, String s, SoundSource soundSource0) {
        if(StringUtils.isNullOrEmpty(s).booleanValue()) {
            return RingtoneManager.getDefaultUri(2);
        }
        if(soundSource0 != null && soundSource0 != SoundSource.RawResource) {
            return soundSource0 == SoundSource.Uri ? Uri.parse(s) : null;
        }
        return Uri.parse(("android.resource://kzs.th000.tsdm_client/raw/" + s));
    }

    private static void saveScheduledNotification(Context context0, NotificationDetails notificationDetails0) {
        ArrayList arrayList0 = FlutterLocalNotificationsPlugin.loadScheduledNotifications(context0);
        ArrayList arrayList1 = new ArrayList();
        for(Object object0: arrayList0) {
            NotificationDetails notificationDetails1 = (NotificationDetails)object0;
            if(!notificationDetails1.id.equals(notificationDetails0.id)) {
                arrayList1.add(notificationDetails1);
            }
        }
        arrayList1.add(notificationDetails0);
        FlutterLocalNotificationsPlugin.saveScheduledNotifications(context0, arrayList1);
    }

    private static void saveScheduledNotifications(Context context0, ArrayList arrayList0) {
        String s = FlutterLocalNotificationsPlugin.buildGson().f(arrayList0);
        context0.getSharedPreferences("scheduled_notifications", 0).edit().putString("scheduled_notifications", s).apply();
    }

    public static void scheduleNextNotification(Context context0, NotificationDetails notificationDetails0) {
        try {
            if(notificationDetails0.scheduledNotificationRepeatFrequency != null) {
                FlutterLocalNotificationsPlugin.zonedScheduleNextNotification(context0, notificationDetails0);
                return;
            }
            if(notificationDetails0.matchDateTimeComponents != null) {
                FlutterLocalNotificationsPlugin.zonedScheduleNextNotificationMatchingDateComponents(context0, notificationDetails0);
                return;
            }
            if(notificationDetails0.repeatInterval == null && notificationDetails0.repeatIntervalMilliseconds == null) {
                FlutterLocalNotificationsPlugin.removeNotificationFromCache(context0, notificationDetails0.id);
                return;
            }
            FlutterLocalNotificationsPlugin.scheduleNextRepeatingNotification(context0, notificationDetails0);
            return;
        }
        catch(c c0) {
        }
        Log.e("FLTLocalNotifPlugin", c0.getMessage());
        FlutterLocalNotificationsPlugin.removeNotificationFromCache(context0, notificationDetails0.id);
    }

    private static void scheduleNextRepeatingNotification(Context context0, NotificationDetails notificationDetails0) {
        long v = FlutterLocalNotificationsPlugin.calculateRepeatIntervalMilliseconds(notificationDetails0);
        long v1 = FlutterLocalNotificationsPlugin.calculateNextNotificationTrigger(((long)notificationDetails0.calledAt), v);
        String s = FlutterLocalNotificationsPlugin.buildGson().f(notificationDetails0);
        Intent intent0 = new Intent(context0, ScheduledNotificationReceiver.class);
        intent0.putExtra("notificationDetails", s);
        PendingIntent pendingIntent0 = FlutterLocalNotificationsPlugin.getBroadcastPendingIntent(context0, ((int)notificationDetails0.id), intent0);
        AlarmManager alarmManager0 = FlutterLocalNotificationsPlugin.getAlarmManager(context0);
        if(notificationDetails0.scheduleMode == null) {
            notificationDetails0.scheduleMode = ScheduleMode.exactAllowWhileIdle;
        }
        FlutterLocalNotificationsPlugin.setupAllowWhileIdleAlarm(notificationDetails0, alarmManager0, v1, pendingIntent0);
        FlutterLocalNotificationsPlugin.saveScheduledNotification(context0, notificationDetails0);
    }

    private static void scheduleNotification(Context context0, NotificationDetails notificationDetails0, Boolean boolean0) {
        String s = FlutterLocalNotificationsPlugin.buildGson().f(notificationDetails0);
        Intent intent0 = new Intent(context0, ScheduledNotificationReceiver.class);
        intent0.putExtra("notificationDetails", s);
        PendingIntent pendingIntent0 = FlutterLocalNotificationsPlugin.getBroadcastPendingIntent(context0, ((int)notificationDetails0.id), intent0);
        FlutterLocalNotificationsPlugin.setupAlarm(notificationDetails0, FlutterLocalNotificationsPlugin.getAlarmManager(context0), ((long)notificationDetails0.millisecondsSinceEpoch), pendingIntent0);
        if(boolean0.booleanValue()) {
            FlutterLocalNotificationsPlugin.saveScheduledNotification(context0, notificationDetails0);
        }
    }

    private Boolean sendNotificationPayloadMessage(Intent intent0) {
        if(!"SELECT_NOTIFICATION".equals(intent0.getAction()) && !"SELECT_FOREGROUND_NOTIFICATION".equals(intent0.getAction())) {
            return false;
        }
        Map map0 = FlutterLocalNotificationsPlugin.extractNotificationResponseMap(intent0);
        if("SELECT_FOREGROUND_NOTIFICATION".equals(intent0.getAction())) {
            this.processForegroundNotificationAction(intent0, map0);
        }
        this.channel.a("didReceiveNotificationResponse", map0, null);
        return true;
    }

    private void setActivity(Activity activity0) {
        this.mainActivity = activity0;
    }

    private static void setBigPictureStyle(Context context0, NotificationDetails notificationDetails0, h h0) {
        BigPictureStyleInformation bigPictureStyleInformation0 = (BigPictureStyleInformation)notificationDetails0.styleInformation;
        w.e e0 = new w.e();  // 初始化器: Lw/v;-><init>()V
        if(bigPictureStyleInformation0.contentTitle != null) {
            Spanned spanned0 = bigPictureStyleInformation0.htmlFormatContentTitle.booleanValue() ? FlutterLocalNotificationsPlugin.fromHtml(bigPictureStyleInformation0.contentTitle) : bigPictureStyleInformation0.contentTitle;
            e0.b = h.a(spanned0);
        }
        if(bigPictureStyleInformation0.summaryText != null) {
            Spanned spanned1 = bigPictureStyleInformation0.htmlFormatSummaryText.booleanValue() ? FlutterLocalNotificationsPlugin.fromHtml(bigPictureStyleInformation0.summaryText) : bigPictureStyleInformation0.summaryText;
            e0.c = h.a(spanned1);
            e0.d = true;
        }
        IconCompat iconCompat0 = null;
        if(bigPictureStyleInformation0.hideExpandedLargeIcon.booleanValue()) {
            e0.f = null;
            e0.g = true;
        }
        else {
            Object object0 = bigPictureStyleInformation0.largeIcon;
            if(object0 != null) {
                Bitmap bitmap0 = FlutterLocalNotificationsPlugin.getBitmapFromSource(context0, object0, bigPictureStyleInformation0.largeIconBitmapSource);
                e0.f = bitmap0 == null ? null : IconCompat.d(bitmap0);
                e0.g = true;
            }
        }
        Bitmap bitmap1 = FlutterLocalNotificationsPlugin.getBitmapFromSource(context0, bigPictureStyleInformation0.bigPicture, bigPictureStyleInformation0.bigPictureBitmapSource);
        if(bitmap1 != null) {
            iconCompat0 = IconCompat.d(bitmap1);
        }
        e0.e = iconCompat0;
        h0.c(e0);
    }

    private static void setBigTextStyle(NotificationDetails notificationDetails0, h h0) {
        BigTextStyleInformation bigTextStyleInformation0 = (BigTextStyleInformation)notificationDetails0.styleInformation;
        f f0 = new f(0);
        if(bigTextStyleInformation0.bigText != null) {
            Spanned spanned0 = bigTextStyleInformation0.htmlFormatBigText.booleanValue() ? FlutterLocalNotificationsPlugin.fromHtml(bigTextStyleInformation0.bigText) : bigTextStyleInformation0.bigText;
            f0.f = h.a(spanned0);
        }
        if(bigTextStyleInformation0.contentTitle != null) {
            Spanned spanned1 = bigTextStyleInformation0.htmlFormatContentTitle.booleanValue() ? FlutterLocalNotificationsPlugin.fromHtml(bigTextStyleInformation0.contentTitle) : bigTextStyleInformation0.contentTitle;
            f0.b = h.a(spanned1);
        }
        if(bigTextStyleInformation0.summaryText != null) {
            Spanned spanned2 = bigTextStyleInformation0.htmlFormatSummaryText.booleanValue() ? FlutterLocalNotificationsPlugin.fromHtml(bigTextStyleInformation0.summaryText) : bigTextStyleInformation0.summaryText;
            f0.c = h.a(spanned2);
            f0.d = true;
        }
        h0.c(f0);
    }

    private void setCanScheduleExactNotifications(o o0) {
        if(Build.VERSION.SDK_INT < 0x1F) {
            o0.b(Boolean.TRUE);
            return;
        }
        o0.b(Boolean.valueOf(FlutterLocalNotificationsPlugin.getAlarmManager(this.applicationContext).canScheduleExactAlarms()));
    }

    private static void setCategory(NotificationDetails notificationDetails0, h h0) {
        String s = notificationDetails0.category;
        if(s == null) {
            return;
        }
        h0.w = s;
    }

    private static void setInboxStyle(NotificationDetails notificationDetails0, h h0) {
        InboxStyleInformation inboxStyleInformation0 = (InboxStyleInformation)notificationDetails0.styleInformation;
        f f0 = new f(1);
        if(inboxStyleInformation0.contentTitle != null) {
            Spanned spanned0 = inboxStyleInformation0.htmlFormatContentTitle.booleanValue() ? FlutterLocalNotificationsPlugin.fromHtml(inboxStyleInformation0.contentTitle) : inboxStyleInformation0.contentTitle;
            f0.b = h.a(spanned0);
        }
        if(inboxStyleInformation0.summaryText != null) {
            Spanned spanned1 = inboxStyleInformation0.htmlFormatSummaryText.booleanValue() ? FlutterLocalNotificationsPlugin.fromHtml(inboxStyleInformation0.summaryText) : inboxStyleInformation0.summaryText;
            f0.c = h.a(spanned1);
            f0.d = true;
        }
        ArrayList arrayList0 = inboxStyleInformation0.lines;
        if(arrayList0 != null) {
            for(Object object0: arrayList0) {
                String s = (String)object0;
                if(inboxStyleInformation0.htmlFormatLines.booleanValue()) {
                    s = FlutterLocalNotificationsPlugin.fromHtml(s);
                }
                if(s != null) {
                    ((ArrayList)f0.f).add(h.a(s));
                }
            }
        }
        h0.c(f0);
    }

    private static void setLights(NotificationDetails notificationDetails0, h h0) {
        if(BooleanUtils.getValue(notificationDetails0.enableLights) && notificationDetails0.ledOnMs != null && notificationDetails0.ledOffMs != null) {
            int v = (int)notificationDetails0.ledColor;
            int v1 = (int)notificationDetails0.ledOnMs;
            int v2 = (int)notificationDetails0.ledOffMs;
            h0.F.ledARGB = v;
            h0.F.ledOnMS = v1;
            h0.F.ledOffMS = v2;
            h0.F.flags = (v1 == 0 || v2 == 0 ? 0 : 1) | h0.F.flags & -2;
        }
    }

    private static void setMediaStyle(h h0) {
        h0.c(new V.a(0));
    }

    private static void setMessagingStyle(Context context0, NotificationDetails notificationDetails0, h h0) {
        MessagingStyleInformation messagingStyleInformation0 = (MessagingStyleInformation)notificationDetails0.styleInformation;
        u u0 = new u(FlutterLocalNotificationsPlugin.buildPerson(context0, messagingStyleInformation0.person));
        u0.i = Boolean.valueOf(BooleanUtils.getValue(messagingStyleInformation0.groupConversation));
        String s = messagingStyleInformation0.conversationTitle;
        if(s != null) {
            u0.h = s;
        }
        if(messagingStyleInformation0.messages != null && !messagingStyleInformation0.messages.isEmpty()) {
            for(Object object0: messagingStyleInformation0.messages) {
                w.t t0 = FlutterLocalNotificationsPlugin.createMessage(context0, ((MessageDetails)object0));
                if(t0 != null) {
                    ArrayList arrayList0 = u0.e;
                    arrayList0.add(t0);
                    if(arrayList0.size() > 25) {
                        arrayList0.remove(0);
                    }
                }
            }
        }
        h0.c(u0);
    }

    private static void setProgress(NotificationDetails notificationDetails0, h h0) {
        if(BooleanUtils.getValue(notificationDetails0.showProgress)) {
            h0.p = (int)notificationDetails0.maxProgress;
            h0.q = (int)notificationDetails0.progress;
            h0.r = notificationDetails0.indeterminate.booleanValue();
        }
    }

    private static void setSmallIcon(Context context0, NotificationDetails notificationDetails0, h h0) {
        if(!StringUtils.isNullOrEmpty(notificationDetails0.icon).booleanValue()) {
            h0.F.icon = FlutterLocalNotificationsPlugin.getDrawableResourceId(context0, notificationDetails0.icon);
            return;
        }
        String s = context0.getSharedPreferences("notification_plugin_cache", 0).getString("defaultIcon", null);
        if(StringUtils.isNullOrEmpty(s).booleanValue()) {
            h0.F.icon = (int)notificationDetails0.iconResourceId;
            return;
        }
        h0.F.icon = FlutterLocalNotificationsPlugin.getDrawableResourceId(context0, s);
    }

    private static void setSound(Context context0, NotificationDetails notificationDetails0, h h0) {
        if(BooleanUtils.getValue(notificationDetails0.playSound)) {
            Uri uri0 = FlutterLocalNotificationsPlugin.retrieveSoundResourceUri(context0, notificationDetails0.sound, notificationDetails0.soundSource);
            Notification notification0 = h0.F;
            notification0.sound = uri0;
            notification0.audioStreamType = -1;
            notification0.audioAttributes = w.g.a(w.g.d(w.g.c(w.g.b(), 4), 5));
            return;
        }
        Notification notification1 = h0.F;
        notification1.sound = null;
        notification1.audioStreamType = -1;
        notification1.audioAttributes = w.g.a(w.g.d(w.g.c(w.g.b(), 4), 5));
    }

    private static void setStyle(Context context0, NotificationDetails notificationDetails0, h h0) {
        switch(notificationDetails0.style) {
            case 1: {
                FlutterLocalNotificationsPlugin.setBigPictureStyle(context0, notificationDetails0, h0);
                return;
            }
            case 2: {
                FlutterLocalNotificationsPlugin.setBigTextStyle(notificationDetails0, h0);
                return;
            }
            case 3: {
                FlutterLocalNotificationsPlugin.setInboxStyle(notificationDetails0, h0);
                return;
            }
            case 4: {
                FlutterLocalNotificationsPlugin.setMessagingStyle(context0, notificationDetails0, h0);
                return;
            }
            case 5: {
                FlutterLocalNotificationsPlugin.setMediaStyle(h0);
            }
        }
    }

    private static void setTimeoutAfter(NotificationDetails notificationDetails0, h h0) {
        Long long0 = notificationDetails0.timeoutAfter;
        if(long0 == null) {
            return;
        }
        h0.C = (long)long0;
    }

    private static void setVibrationPattern(NotificationDetails notificationDetails0, h h0) {
        if(BooleanUtils.getValue(notificationDetails0.enableVibration)) {
            long[] arr_v = notificationDetails0.vibrationPattern;
            if(arr_v != null && arr_v.length > 0) {
                h0.F.vibrate = arr_v;
            }
            return;
        }
        h0.F.vibrate = new long[]{0L};
    }

    private static void setVisibility(NotificationDetails notificationDetails0, h h0) {
        Integer integer0 = notificationDetails0.visibility;
        if(integer0 == null) {
            return;
        }
        int v = 1;
        switch(((int)integer0)) {
            case 0: {
                v = 0;
                break;
            }
            case 1: {
                break;
            }
            case 2: {
                v = -1;
                break;
            }
            default: {
                throw new IllegalArgumentException("Unknown index: " + notificationDetails0.visibility);
            }
        }
        h0.z = v;
    }

    // 去混淆评级： 低(22)
    private static void setupAlarm(NotificationDetails notificationDetails0, AlarmManager alarmManager0, long v, PendingIntent pendingIntent0) {
        if(notificationDetails0.scheduleMode == null) {
            notificationDetails0.scheduleMode = ScheduleMode.exact;
        }
        alarmManager0.set(0, v, pendingIntent0);
    }

    private static void setupAllowWhileIdleAlarm(NotificationDetails notificationDetails0, AlarmManager alarmManager0, long v, PendingIntent pendingIntent0) {
        if(Build.VERSION.SDK_INT >= 23) {
            A.a.l(alarmManager0, v, pendingIntent0);
            return;
        }
        alarmManager0.set(0, v, pendingIntent0);
    }

    private static void setupNotificationChannel(Context context0, NotificationChannelDetails notificationChannelDetails0) {
        if(Build.VERSION.SDK_INT >= 26) {
            NotificationManager notificationManager0 = (NotificationManager)context0.getSystemService("notification");
            NotificationChannel notificationChannel0 = com.dexterous.flutterlocalnotifications.a.d(notificationChannelDetails0.id, notificationChannelDetails0.name, ((int)notificationChannelDetails0.importance));
            notificationChannel0.setDescription(notificationChannelDetails0.description);
            notificationChannel0.setGroup(notificationChannelDetails0.groupId);
            if(notificationChannelDetails0.playSound.booleanValue()) {
                int v = notificationChannelDetails0.audioAttributesUsage == null ? 5 : ((int)notificationChannelDetails0.audioAttributesUsage);
                AudioAttributes audioAttributes0 = new AudioAttributes.Builder().setUsage(v).build();
                notificationChannel0.setSound(FlutterLocalNotificationsPlugin.retrieveSoundResourceUri(context0, notificationChannelDetails0.sound, notificationChannelDetails0.soundSource), audioAttributes0);
            }
            else {
                E.e.o(notificationChannel0);
            }
            if(BooleanUtils.getValue(notificationChannelDetails0.bypassDnd)) {
                if(notificationManager0.isNotificationPolicyAccessGranted()) {
                    E.e.z(notificationChannel0);
                }
                else {
                    Log.w("FLTLocalNotifPlugin", "Channel \'" + notificationChannelDetails0.name + "\' was set to bypass Do Not Disturb but the OS prevents it.");
                }
            }
            notificationChannel0.enableVibration(BooleanUtils.getValue(notificationChannelDetails0.enableVibration));
            long[] arr_v = notificationChannelDetails0.vibrationPattern;
            if(arr_v != null && arr_v.length > 0) {
                notificationChannel0.setVibrationPattern(arr_v);
            }
            boolean z = BooleanUtils.getValue(notificationChannelDetails0.enableLights);
            notificationChannel0.enableLights(z);
            if(z) {
                Integer integer0 = notificationChannelDetails0.ledColor;
                if(integer0 != null) {
                    notificationChannel0.setLightColor(((int)integer0));
                }
            }
            notificationChannel0.setShowBadge(BooleanUtils.getValue(notificationChannelDetails0.showBadge));
            notificationManager0.createNotificationChannel(notificationChannel0);
        }
    }

    private void show(m m0, o o0) {
        NotificationDetails notificationDetails0 = this.extractNotificationDetails(o0, ((Map)m0.b));
        if(notificationDetails0 != null) {
            FlutterLocalNotificationsPlugin.showNotification(this.applicationContext, notificationDetails0);
            o0.b(null);
        }
    }

    public static void showNotification(Context context0, NotificationDetails notificationDetails0) {
        Notification notification0 = FlutterLocalNotificationsPlugin.createNotification(context0, notificationDetails0);
        w.C c0 = FlutterLocalNotificationsPlugin.getNotificationManager(context0);
        String s = notificationDetails0.tag;
        if(s != null) {
            c0.c(s, ((int)notificationDetails0.id), notification0);
            return;
        }
        c0.c(null, ((int)notificationDetails0.id), notification0);
    }

    private void startForegroundService(m m0, o o0) {
        Map map0 = (Map)m0.a("notificationData");
        Integer integer0 = (Integer)m0.a("startType");
        ArrayList arrayList0 = (ArrayList)m0.a("foregroundServiceTypes");
        if(arrayList0 != null && arrayList0.size() == 0) {
            o0.a("ARGUMENT_ERROR", "If foregroundServiceTypes is non-null it must not be empty!", null);
            return;
        }
        if(map0 != null && integer0 != null) {
            NotificationDetails notificationDetails0 = this.extractNotificationDetails(o0, map0);
            if(notificationDetails0 != null) {
                if(((int)notificationDetails0.id) != 0) {
                    com.dexterous.flutterlocalnotifications.f f0 = new com.dexterous.flutterlocalnotifications.f(notificationDetails0, ((int)integer0), arrayList0);
                    Intent intent0 = new Intent(this.applicationContext, com.dexterous.flutterlocalnotifications.e.class);
                    intent0.putExtra("com.dexterous.flutterlocalnotifications.ForegroundServiceStartParameter", f0);
                    Context context0 = this.applicationContext;
                    if(Build.VERSION.SDK_INT >= 26) {
                        A.b.u(context0, intent0);
                    }
                    else {
                        context0.startService(intent0);
                    }
                    o0.b(null);
                    return;
                }
                o0.a("ARGUMENT_ERROR", "The id of the notification for a foreground service must not be 0!", null);
            }
            return;
        }
        o0.a("ARGUMENT_ERROR", "An argument passed to startForegroundService was null!", null);
    }

    private void stopForegroundService(o o0) {
        this.applicationContext.stopService(new Intent(this.applicationContext, com.dexterous.flutterlocalnotifications.e.class));
        o0.b(null);
    }

    private Integer tryParseInt(String s) {
        try {
            return Integer.parseInt(s);
        }
        catch(NumberFormatException unused_ex) {
            return null;
        }
    }

    private void zonedSchedule(m m0, o o0) {
        NotificationDetails notificationDetails0 = this.extractNotificationDetails(o0, ((Map)m0.b));
        if(notificationDetails0 != null) {
            if(notificationDetails0.matchDateTimeComponents != null) {
                notificationDetails0.scheduledDateTime = FlutterLocalNotificationsPlugin.getNextFireDateMatchingDateTimeComponents(notificationDetails0);
            }
            try {
                FlutterLocalNotificationsPlugin.zonedScheduleNotification(this.applicationContext, notificationDetails0, Boolean.TRUE);
                o0.b(null);
            }
            catch(c c0) {
                o0.a(c0.i, c0.getMessage(), null);
            }
        }
    }

    private static void zonedScheduleNextNotification(Context context0, NotificationDetails notificationDetails0) {
        String s = FlutterLocalNotificationsPlugin.getNextFireDate(notificationDetails0);
        if(s == null) {
            return;
        }
        notificationDetails0.scheduledDateTime = s;
        FlutterLocalNotificationsPlugin.zonedScheduleNotification(context0, notificationDetails0, Boolean.TRUE);
    }

    private static void zonedScheduleNextNotificationMatchingDateComponents(Context context0, NotificationDetails notificationDetails0) {
        String s = FlutterLocalNotificationsPlugin.getNextFireDateMatchingDateTimeComponents(notificationDetails0);
        if(s == null) {
            return;
        }
        notificationDetails0.scheduledDateTime = s;
        FlutterLocalNotificationsPlugin.zonedScheduleNotification(context0, notificationDetails0, Boolean.TRUE);
    }

    private static void zonedScheduleNotification(Context context0, NotificationDetails notificationDetails0, Boolean boolean0) {
        String s = FlutterLocalNotificationsPlugin.buildGson().f(notificationDetails0);
        Intent intent0 = new Intent(context0, ScheduledNotificationReceiver.class);
        intent0.putExtra("notificationDetails", s);
        PendingIntent pendingIntent0 = FlutterLocalNotificationsPlugin.getBroadcastPendingIntent(context0, ((int)notificationDetails0.id), intent0);
        FlutterLocalNotificationsPlugin.setupAlarm(notificationDetails0, FlutterLocalNotificationsPlugin.getAlarmManager(context0), ZonedDateTime.of(LocalDateTime.parse(notificationDetails0.scheduledDateTime), ZoneId.of(notificationDetails0.timeZoneName)).toInstant().toEpochMilli(), pendingIntent0);
        if(boolean0.booleanValue()) {
            FlutterLocalNotificationsPlugin.saveScheduledNotification(context0, notificationDetails0);
        }
    }
}

