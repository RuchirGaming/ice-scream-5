package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import com.tapjoy.TJAdUnitConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dv {
    private final a adConfig;
    private final Context context;
    private String fc;
    private final bp fk;
    private final dn fl;
    private boolean logErrors = true;

    private dv(bp bpVar, a aVar, Context context) {
        this.fk = bpVar;
        this.adConfig = aVar;
        this.context = context;
        this.fl = dn.b(bpVar, aVar, context);
    }

    public static dv f(bp bpVar, a aVar, Context context) {
        return new dv(bpVar, aVar, context);
    }

    private void f(String str, String str2) {
        if (this.logErrors) {
            dh.M(str).N(str2).v(this.adConfig.getSlotId()).P(this.fc).O(this.fk.getUrl()).v(this.context);
        }
    }

    public void a(JSONObject jSONObject, cg cgVar) {
        ch chVarB;
        this.fl.a(jSONObject, cgVar);
        this.logErrors = cgVar.isLogErrors();
        this.fc = cgVar.getId();
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cards");
        if (jSONArrayOptJSONArray != null && io.fj()) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (chVarB = b(jSONObjectOptJSONObject, cgVar)) != null) {
                    cgVar.addNativeAdCard(chVarB);
                }
            }
            return;
        }
        if (jSONObject.has(AppLovinEventTypes.USER_VIEWED_CONTENT)) {
            cgVar.setCtcText(jSONObject.optString("ctcText", cgVar.getCtcText()));
            String strOptString = jSONObject.optString("ctcIconLink");
            if (!TextUtils.isEmpty(strOptString)) {
                cgVar.setCtcIcon(ImageData.newImageData(strOptString));
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(AppLovinEventTypes.USER_VIEWED_CONTENT);
            if (jSONObjectOptJSONObject2 != null) {
                cgVar.setContent(c(jSONObjectOptJSONObject2, cgVar));
            }
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject3 != null) {
            cf<VideoData> cfVarNewVideoBanner = cf.newVideoBanner();
            cfVarNewVideoBanner.setId(cgVar.getId());
            cfVarNewVideoBanner.setLogErrors(cgVar.isLogErrors());
            if (Cdo.c(this.fk, this.adConfig, this.context).a(jSONObjectOptJSONObject3, cfVarNewVideoBanner)) {
                cgVar.setVideoBanner(cfVarNewVideoBanner);
            }
        }
    }

    ch b(JSONObject jSONObject, cg cgVar) {
        String str;
        ch chVarNewCard = ch.newCard(cgVar);
        this.fl.a(jSONObject, chVarNewCard);
        if (TextUtils.isEmpty(chVarNewCard.getTrackingLink())) {
            str = "no tracking link in nativeAdCard";
        } else {
            if (chVarNewCard.getImage() != null) {
                chVarNewCard.setId(jSONObject.optString("cardID", chVarNewCard.getId()));
                return chVarNewCard;
            }
            str = "no image in nativeAdCard";
        }
        f("Required field", str);
        return null;
    }

    ci c(JSONObject jSONObject, cg cgVar) {
        String strOptString = jSONObject.optString("type");
        if (!TJAdUnitConstants.String.HTML.equals(strOptString)) {
            ae.a("NativeAdContent banner has type " + strOptString);
            return null;
        }
        String strOptString2 = jSONObject.optString("source");
        if (strOptString2.length() == 0) {
            f("Required field", "NativeAdContent has no source field");
            return null;
        }
        ci ciVarNewContent = ci.newContent(cgVar, ip.decode(strOptString2));
        this.fl.a(jSONObject, ciVarNewContent);
        return ciVarNewContent;
    }
}
