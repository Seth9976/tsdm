package b1;

import A2.m;
import P.i;
import android.os.Build.VERSION;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public final class n {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final o g;
    public final Integer h;
    public final String i;
    public final m j;
    public final String[] k;
    public final n[] l;

    public n(boolean z, boolean z1, boolean z2, boolean z3, boolean z4, int v, o o0, Integer integer0, String s, m m0, String[] arr_s, n[] arr_n) {
        this.a = z;
        this.b = z1;
        this.c = z2;
        this.d = z3;
        this.e = z4;
        this.f = v;
        this.g = o0;
        this.h = integer0;
        this.i = s;
        this.j = m0;
        this.k = arr_s;
        this.l = arr_n;
    }

    public static n a(JSONObject jSONObject0) {
        String s5;
        String s3;
        Integer integer1;
        n[] arr_n1;
        String s = null;
        String s1 = jSONObject0.getString("inputAction");
        if(s1 == null) {
            throw new JSONException("Configuration JSON missing \'inputAction\' property.");
        }
        if(jSONObject0.isNull("fields")) {
            arr_n1 = null;
        }
        else {
            JSONArray jSONArray0 = jSONObject0.getJSONArray("fields");
            int v = jSONArray0.length();
            n[] arr_n = new n[v];
            for(int v1 = 0; v1 < v; ++v1) {
                arr_n[v1] = n.a(jSONArray0.getJSONObject(v1));
            }
            arr_n1 = arr_n;
        }
        Integer integer0 = 1;
        switch(s1) {
            case "TextInputAction.done": {
                integer0 = 6;
                integer1 = integer0;
                break;
            }
            case "TextInputAction.go": {
                integer0 = 2;
                integer1 = integer0;
                break;
            }
            case "TextInputAction.newline": {
                integer1 = integer0;
                break;
            }
            case "TextInputAction.next": {
                integer0 = 5;
                integer1 = integer0;
                break;
            }
            case "TextInputAction.none": {
                integer1 = integer0;
                break;
            }
            case "TextInputAction.previous": {
                integer1 = 7;
                break;
            }
            case "TextInputAction.search": {
                integer0 = 3;
                integer1 = integer0;
                break;
            }
            case "TextInputAction.send": {
                integer0 = 4;
                integer1 = integer0;
                break;
            }
            default: {
                integer1 = 0;
            }
        }
        ArrayList arrayList0 = new ArrayList();
        JSONArray jSONArray1 = jSONObject0.isNull("contentCommitMimeTypes") ? null : jSONObject0.getJSONArray("contentCommitMimeTypes");
        if(jSONArray1 != null) {
            for(int v2 = 0; v2 < jSONArray1.length(); ++v2) {
                arrayList0.add(jSONArray1.optString(v2));
            }
        }
        boolean z = jSONObject0.optBoolean("obscureText");
        boolean z1 = jSONObject0.optBoolean("autocorrect", true);
        boolean z2 = jSONObject0.optBoolean("enableSuggestions");
        boolean z3 = jSONObject0.optBoolean("enableIMEPersonalizedLearning");
        boolean z4 = jSONObject0.optBoolean("enableDeltaModel");
        String s2 = jSONObject0.getString("textCapitalization");
        int[] arr_v = i.c(4);
        for(int v3 = 0; v3 < arr_v.length; ++v3) {
            int v4 = arr_v[v3];
            switch(v4) {
                case 1: {
                    s3 = "TextCapitalization.characters";
                    break;
                }
                case 2: {
                    s3 = "TextCapitalization.words";
                    break;
                }
                case 3: {
                    s3 = "TextCapitalization.sentences";
                    break;
                }
                case 4: {
                    s3 = "TextCapitalization.none";
                    break;
                }
                default: {
                    throw null;
                }
            }
            if(s3.equals(s2)) {
                JSONObject jSONObject1 = jSONObject0.getJSONObject("inputType");
                String s4 = jSONObject1.getString("name");
                int[] arr_v1 = i.c(13);
                for(int v5 = 0; v5 < arr_v1.length; ++v5) {
                    int v6 = arr_v1[v5];
                    switch(v6) {
                        case 1: {
                            s5 = "TextInputType.text";
                            break;
                        }
                        case 2: {
                            s5 = "TextInputType.datetime";
                            break;
                        }
                        case 3: {
                            s5 = "TextInputType.name";
                            break;
                        }
                        case 4: {
                            s5 = "TextInputType.address";
                            break;
                        }
                        case 5: {
                            s5 = "TextInputType.number";
                            break;
                        }
                        case 6: {
                            s5 = "TextInputType.phone";
                            break;
                        }
                        case 7: {
                            s5 = "TextInputType.multiline";
                            break;
                        }
                        case 8: {
                            s5 = "TextInputType.emailAddress";
                            break;
                        }
                        case 9: {
                            s5 = "TextInputType.url";
                            break;
                        }
                        case 10: {
                            s5 = "TextInputType.visiblePassword";
                            break;
                        }
                        case 11: {
                            s5 = "TextInputType.none";
                            break;
                        }
                        case 12: {
                            s5 = "TextInputType.webSearch";
                            break;
                        }
                        case 13: {
                            s5 = "TextInputType.twitter";
                            break;
                        }
                        default: {
                            throw null;
                        }
                    }
                    if(s5.equals(s4)) {
                        o o0 = new o(v6, jSONObject1.optBoolean("signed", false), jSONObject1.optBoolean("decimal", false));
                        String s6 = jSONObject0.isNull("actionLabel") ? null : jSONObject0.getString("actionLabel");
                        if(jSONObject0.isNull("autofill")) {
                            return new n(z, z1, z2, z3, z4, v4, o0, integer1, s6, null, ((String[])arrayList0.toArray(new String[arrayList0.size()])), arr_n1);
                        }
                        JSONObject jSONObject2 = jSONObject0.getJSONObject("autofill");
                        String s7 = jSONObject2.getString("uniqueIdentifier");
                        JSONArray jSONArray2 = jSONObject2.getJSONArray("hints");
                        if(!jSONObject2.isNull("hintText")) {
                            s = jSONObject2.getString("hintText");
                        }
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("editingValue");
                        String[] arr_s = new String[jSONArray2.length()];
                        for(int v7 = 0; v7 < jSONArray2.length(); ++v7) {
                            String s8 = jSONArray2.getString(v7);
                            if(Build.VERSION.SDK_INT >= 26) {
                                s8.getClass();
                                switch(s8) {
                                    case "addressCity": {
                                        s8 = "addressLocality";
                                        break;
                                    }
                                    case "addressState": {
                                        s8 = "addressRegion";
                                        break;
                                    }
                                    case "birthday": {
                                        s8 = "birthDateFull";
                                        break;
                                    }
                                    case "birthdayDay": {
                                        s8 = "birthDateDay";
                                        break;
                                    }
                                    case "birthdayMonth": {
                                        s8 = "birthDateMonth";
                                        break;
                                    }
                                    case "birthdayYear": {
                                        s8 = "birthDateYear";
                                        break;
                                    }
                                    case "countryName": {
                                        s8 = "addressCountry";
                                        break;
                                    }
                                    case "creditCardExpirationDate": {
                                        s8 = "creditCardExpirationDate";
                                        break;
                                    }
                                    case "creditCardExpirationDay": {
                                        s8 = "creditCardExpirationDay";
                                        break;
                                    }
                                    case "creditCardExpirationMonth": {
                                        s8 = "creditCardExpirationMonth";
                                        break;
                                    }
                                    case "creditCardExpirationYear": {
                                        s8 = "creditCardExpirationYear";
                                        break;
                                    }
                                    case "creditCardNumber": {
                                        s8 = "creditCardNumber";
                                        break;
                                    }
                                    case "creditCardSecurityCode": {
                                        s8 = "creditCardSecurityCode";
                                        break;
                                    }
                                    case "email": {
                                        s8 = "emailAddress";
                                        break;
                                    }
                                    case "familyName": {
                                        s8 = "personFamilyName";
                                        break;
                                    }
                                    case "fullStreetAddress": {
                                        s8 = "streetAddress";
                                        break;
                                    }
                                    case "gender": {
                                        s8 = "gender";
                                        break;
                                    }
                                    case "givenName": {
                                        s8 = "personGivenName";
                                        break;
                                    }
                                    case "middleInitial": {
                                        s8 = "personMiddleInitial";
                                        break;
                                    }
                                    case "middleName": {
                                        s8 = "personMiddleName";
                                        break;
                                    }
                                    case "name": {
                                        s8 = "personName";
                                        break;
                                    }
                                    case "namePrefix": {
                                        s8 = "personNamePrefix";
                                        break;
                                    }
                                    case "nameSuffix": {
                                        s8 = "personNameSuffix";
                                        break;
                                    }
                                    case "newPassword": {
                                        s8 = "newPassword";
                                        break;
                                    }
                                    case "newUsername": {
                                        s8 = "newUsername";
                                        break;
                                    }
                                    case "oneTimeCode": {
                                        s8 = "smsOTPCode";
                                        break;
                                    }
                                    case "password": {
                                        s8 = "password";
                                        break;
                                    }
                                    case "postalAddress": {
                                        s8 = "postalAddress";
                                        break;
                                    }
                                    case "postalAddressExtended": {
                                        s8 = "extendedAddress";
                                        break;
                                    }
                                    case "postalAddressExtendedPostalCode": {
                                        s8 = "extendedPostalCode";
                                        break;
                                    }
                                    case "postalCode": {
                                        s8 = "postalCode";
                                        break;
                                    }
                                    case "telephoneNumber": {
                                        s8 = "phoneNumber";
                                        break;
                                    }
                                    case "telephoneNumberCountryCode": {
                                        s8 = "phoneCountryCode";
                                        break;
                                    }
                                    case "telephoneNumberDevice": {
                                        s8 = "phoneNumberDevice";
                                        break;
                                    }
                                    case "telephoneNumberNational": {
                                        s8 = "phoneNational";
                                        break;
                                    }
                                    case "username": {
                                        s8 = "username";
                                    }
                                }
                            }
                            arr_s[v7] = s8;
                        }
                        return new n(z, z1, z2, z3, z4, v4, o0, integer1, s6, new m(s7, arr_s, s, p.a(jSONObject3)), ((String[])arrayList0.toArray(new String[arrayList0.size()])), arr_n1);
                    }
                }
                throw new NoSuchFieldException("No such TextInputType: " + s4);
            }
        }
        throw new NoSuchFieldException("No such TextCapitalization: " + s2);
    }
}

