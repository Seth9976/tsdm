package com.dexterous.flutterlocalnotifications.models.styles;

import g.a;

@a
public class DefaultStyleInformation extends StyleInformation {
    public Boolean htmlFormatBody;
    public Boolean htmlFormatTitle;

    public DefaultStyleInformation(Boolean boolean0, Boolean boolean1) {
        this.htmlFormatTitle = boolean0;
        this.htmlFormatBody = boolean1;
    }
}

