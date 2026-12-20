package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class amg {
    private final Context a;
    private final ami b;

    public amg(Context context, ami amiVar) {
        this.a = context.getApplicationContext();
        this.b = amiVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:25:0x0068  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e9  */
    public final akx a(JSONObject jSONObject) throws JSONException, com.yandex.mobile.ads.nativeads.af {
        byte b;
        byte b2;
        boolean zEquals;
        amv amyVar;
        if (!ame.a(jSONObject, "name", "type", TJAdUnitConstants.String.CLICKABLE, "required", "value")) {
            throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
        }
        String strA = amd.a(jSONObject, "type");
        String strA2 = amd.a(jSONObject, "name");
        switch (strA2) {
            case "favicon":
                b = 0;
                break;
            case "rating":
                b = 4;
                break;
            case "review_count":
                b = 5;
                break;
            case "feedback":
                b = 1;
                break;
            case "icon":
                b = 2;
                break;
            case "media":
                b = 3;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0 || b == 1 || b == 2) {
            b2 = 5;
            zEquals = "image".equals(strA);
        } else if (b == 3) {
            b2 = 5;
            zEquals = "media".equals(strA);
        } else {
            if (b != 4) {
                b2 = 5;
                if (b != 5) {
                    zEquals = "string".equals(strA);
                }
            } else {
                b2 = 5;
            }
            zEquals = "number".equals(strA);
        }
        if (!zEquals) {
            throw new com.yandex.mobile.ads.nativeads.af("Native Ad json has not required attributes");
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("link");
        alb albVarA = jSONObjectOptJSONObject != null ? this.b.a(jSONObjectOptJSONObject) : null;
        Context context = this.a;
        switch (strA2.hashCode()) {
            case -1678958759:
                if (!strA2.equals("close_button")) {
                    b2 = -1;
                }
                break;
            case -1074675180:
                if (!strA2.equals("favicon")) {
                    b2 = -1;
                } else {
                    b2 = 0;
                }
                break;
            case -938102371:
                if (!strA2.equals(InMobiNetworkValues.RATING)) {
                    b2 = -1;
                } else {
                    b2 = 3;
                }
                break;
            case -807286424:
                if (!strA2.equals("review_count")) {
                    b2 = -1;
                } else {
                    b2 = 4;
                }
                break;
            case -191501435:
                if (!strA2.equals("feedback")) {
                    b2 = -1;
                } else {
                    b2 = 6;
                }
                break;
            case 3226745:
                if (!strA2.equals(InMobiNetworkValues.ICON)) {
                    b2 = -1;
                } else {
                    b2 = 1;
                }
                break;
            case 103772132:
                if (!strA2.equals("media")) {
                    b2 = -1;
                } else {
                    b2 = 2;
                }
                break;
            default:
                b2 = -1;
                break;
        }
        switch (b2) {
            case 0:
            case 1:
                amyVar = new amy();
                break;
            case 2:
                amyVar = new amz(context);
                break;
            case 3:
            case 4:
                amyVar = new ana();
                break;
            case 5:
                amyVar = new amw();
                break;
            case 6:
                amyVar = new amx(new amy());
                break;
            default:
                amyVar = new anc();
                break;
        }
        return new akx(strA2, strA, amyVar.b(jSONObject), albVarA, jSONObject.getBoolean(TJAdUnitConstants.String.CLICKABLE), jSONObject.getBoolean("required"));
    }
}
