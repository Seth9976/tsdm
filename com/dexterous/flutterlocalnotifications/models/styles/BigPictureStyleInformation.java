package com.dexterous.flutterlocalnotifications.models.styles;

import com.dexterous.flutterlocalnotifications.models.BitmapSource;
import g.a;

@a
public class BigPictureStyleInformation extends DefaultStyleInformation {
    public Object bigPicture;
    public BitmapSource bigPictureBitmapSource;
    public String contentTitle;
    public Boolean hideExpandedLargeIcon;
    public Boolean htmlFormatContentTitle;
    public Boolean htmlFormatSummaryText;
    public Object largeIcon;
    public BitmapSource largeIconBitmapSource;
    public String summaryText;

    public BigPictureStyleInformation(Boolean boolean0, Boolean boolean1, String s, Boolean boolean2, String s1, Boolean boolean3, Object object0, BitmapSource bitmapSource0, Object object1, BitmapSource bitmapSource1, Boolean boolean4) {
        super(boolean0, boolean1);
        this.contentTitle = s;
        this.htmlFormatContentTitle = boolean2;
        this.summaryText = s1;
        this.htmlFormatSummaryText = boolean3;
        this.largeIcon = object0;
        this.largeIconBitmapSource = bitmapSource0;
        this.bigPicture = object1;
        this.bigPictureBitmapSource = bitmapSource1;
        this.hideExpandedLargeIcon = boolean4;
    }
}

