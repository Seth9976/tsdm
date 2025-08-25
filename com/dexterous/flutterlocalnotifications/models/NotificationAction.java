package com.dexterous.flutterlocalnotifications.models;

import android.graphics.Color;
import g.a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;

@a
public class NotificationAction implements Serializable {
    private static final String ALLOW_GENERATED_REPLIES = "allowGeneratedReplies";
    private static final String CANCEL_NOTIFICATION = "cancelNotification";
    private static final String CONTEXTUAL = "contextual";
    private static final String ICON = "icon";
    private static final String ICON_SOURCE = "iconBitmapSource";
    private static final String ID = "id";
    private static final String INPUTS = "inputs";
    private static final String INVISIBLE = "invisible";
    private static final String SEMANTIC_ACTION = "semanticAction";
    private static final String SHOWS_USER_INTERFACE = "showsUserInterface";
    private static final String TITLE = "title";
    private static final String TITLE_COLOR_ALPHA = "titleColorAlpha";
    private static final String TITLE_COLOR_BLUE = "titleColorBlue";
    private static final String TITLE_COLOR_GREEN = "titleColorGreen";
    private static final String TITLE_COLOR_RED = "titleColorRed";
    public final List actionInputs;
    public final Boolean allowGeneratedReplies;
    public final Boolean cancelNotification;
    public final Boolean contextual;
    public final String icon;
    public final IconSource iconSource;
    public final String id;
    public final Boolean invisible;
    public final Integer semanticAction;
    public final Boolean showsUserInterface;
    public final String title;
    public final Integer titleColor;

    public NotificationAction(Map map0) {
        this.actionInputs = new ArrayList();
        this.id = (String)map0.get("id");
        this.cancelNotification = (Boolean)map0.get("cancelNotification");
        this.title = (String)map0.get("title");
        Integer integer0 = (Integer)map0.get("titleColorAlpha");
        Integer integer1 = (Integer)map0.get("titleColorRed");
        Integer integer2 = (Integer)map0.get("titleColorGreen");
        Integer integer3 = (Integer)map0.get("titleColorBlue");
        this.titleColor = integer0 == null || integer1 == null || integer2 == null || integer3 == null ? null : Color.argb(((int)integer0), ((int)integer1), ((int)integer2), ((int)integer3));
        this.icon = (String)map0.get("icon");
        this.contextual = (Boolean)map0.get("contextual");
        this.showsUserInterface = (Boolean)map0.get("showsUserInterface");
        this.allowGeneratedReplies = (Boolean)map0.get("allowGeneratedReplies");
        this.semanticAction = (Integer)map0.get("semanticAction");
        this.invisible = (Boolean)map0.get("invisible");
        Integer integer4 = (Integer)map0.get("iconBitmapSource");
        this.iconSource = integer4 == null ? null : IconSource.values()[((int)integer4)];
        if(map0.get("inputs") != null) {
            List list0 = (List)map0.get("inputs");
            if(list0 != null) {
                for(Object object0: list0) {
                    Collection collection0 = (Collection)((Map)object0).get("choices");
                    List list1 = NotificationAction.castList(String.class, collection0);
                    Boolean boolean0 = (Boolean)((Map)object0).get("allowFreeFormInput");
                    String s = (String)((Map)object0).get("label");
                    Collection collection1 = (Collection)((Map)object0).get("allowedMimeTypes");
                    r0.a a0 = new r0.a(list1, boolean0, s, NotificationAction.castList(String.class, collection1));
                    this.actionInputs.add(a0);
                }
            }
        }
    }

    public static List castList(Class class0, Collection collection0) {
        if(collection0 == null) {
            return Collections.EMPTY_LIST;
        }
        List list0 = new ArrayList(collection0.size());
        for(Object object0: collection0) {
            try {
                ((ArrayList)list0).add(class0.cast(object0));
            }
            catch(ClassCastException unused_ex) {
            }
        }
        return list0;
    }
}

