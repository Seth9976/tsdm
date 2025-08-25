package com.dexterous.flutterlocalnotifications;

import com.dexterous.flutterlocalnotifications.models.IconSource;
import com.dexterous.flutterlocalnotifications.models.NotificationStyle;
import com.dexterous.flutterlocalnotifications.models.RepeatInterval;

public abstract class b {
    public static final int[] a;
    public static final int[] b;
    public static final int[] c;

    static {
        int[] arr_v = new int[NotificationStyle.values().length];
        b.c = arr_v;
        try {
            arr_v[NotificationStyle.BigPicture.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.c[NotificationStyle.BigText.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.c[NotificationStyle.Inbox.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.c[NotificationStyle.Messaging.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.c[NotificationStyle.Media.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        int[] arr_v1 = new int[IconSource.values().length];
        b.b = arr_v1;
        try {
            arr_v1[IconSource.DrawableResource.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.b[IconSource.BitmapFilePath.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.b[IconSource.ContentUri.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.b[IconSource.FlutterBitmapAsset.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.b[IconSource.ByteArray.ordinal()] = 5;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        int[] arr_v2 = new int[RepeatInterval.values().length];
        b.a = arr_v2;
        try {
            arr_v2[RepeatInterval.EveryMinute.ordinal()] = 1;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.a[RepeatInterval.Hourly.ordinal()] = 2;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.a[RepeatInterval.Daily.ordinal()] = 3;
        }
        catch(NoSuchFieldError unused_ex) {
        }
        try {
            b.a[RepeatInterval.Weekly.ordinal()] = 4;
        }
        catch(NoSuchFieldError unused_ex) {
        }
    }
}

