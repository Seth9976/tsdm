package com.dexterous.flutterlocalnotifications.models.styles;

import com.dexterous.flutterlocalnotifications.models.PersonDetails;
import g.a;
import java.util.ArrayList;

@a
public class MessagingStyleInformation extends DefaultStyleInformation {
    public String conversationTitle;
    public Boolean groupConversation;
    public ArrayList messages;
    public PersonDetails person;

    public MessagingStyleInformation(PersonDetails personDetails0, String s, Boolean boolean0, ArrayList arrayList0, Boolean boolean1, Boolean boolean2) {
        super(boolean1, boolean2);
        this.person = personDetails0;
        this.conversationTitle = s;
        this.groupConversation = boolean0;
        this.messages = arrayList0;
    }
}

