package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.google.ads.mediation.inmobi.InMobiNetworkValues;
import com.google.ads.mediation.mytarget.MyTargetNativeAdapter;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.sdk.constants.Constants;
import com.my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dn {
    private final a adConfig;
    private final Context context;
    private String fc;
    private final eb fj;
    private final bp fk;
    private boolean logErrors = true;

    private dn(bp bpVar, a aVar, Context context) {
        this.fk = bpVar;
        this.adConfig = aVar;
        this.context = context;
        this.fj = eb.j(bpVar, aVar, context);
    }

    private void a(by byVar, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("iconLink");
        String strOptString2 = jSONObject.optString("clickLink");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        List<bo.a> listE = e(jSONObject);
        if (listE == null && TextUtils.isEmpty(strOptString2)) {
            return;
        }
        bo boVarA = bo.a(ImageData.newImageData(strOptString), strOptString2);
        byVar.setAdChoices(boVarA);
        if (listE == null) {
            return;
        }
        boVarA.b(listE);
    }

    public static dn b(bp bpVar, a aVar, Context context) {
        return new dn(bpVar, aVar, context);
    }

    private List<bo.a> e(JSONObject jSONObject) {
        int length;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("options");
        if (jSONArrayOptJSONArray == null || (length = jSONArrayOptJSONArray.length()) == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < length; i++) {
            bo.a aVarF = f(jSONArrayOptJSONArray.optJSONObject(i));
            if (aVarF != null) {
                arrayList.add(aVarF);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    private bo.a f(JSONObject jSONObject) {
        String str;
        if (jSONObject == null) {
            str = "null adChoices option";
        } else {
            String strOptString = jSONObject.optString("name");
            if (!TextUtils.isEmpty(strOptString)) {
                return bo.a.a(strOptString, jSONObject.optString("url"), jSONObject.optString("clickLink"), jSONObject.optBoolean("shouldCloseAd", true));
            }
            str = "empty name in adChoices option";
        }
        f("Bad value", str);
        return null;
    }

    private void f(String str, String str2) {
        if (this.logErrors) {
            dh.M(str).N(str2).v(this.adConfig.getSlotId()).P(this.fc).O(this.fk.getUrl()).v(this.context);
        }
    }

    public static String g(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            StringBuilder sb = new StringBuilder(str2);
            if (sb.length() > 0) {
                Matcher matcher = Pattern.compile("<script\\s+[^>]*\\bsrc\\s*=\\s*(\\\\?[\\\"\\'])mraid\\.js\\1[^>]*>\\s*<\\/script>\\n*", 2).matcher(str2);
                if (matcher.find()) {
                    int iStart = matcher.start();
                    sb.delete(iStart, matcher.end());
                    sb.insert(iStart, "<script src=\"" + str + "\"></script>");
                    return sb.toString();
                }
            }
        }
        return null;
    }

    public void a(JSONObject jSONObject, by byVar) {
        bq bqVarH;
        if (jSONObject.has("logErrors")) {
            boolean zOptBoolean = jSONObject.optBoolean("logErrors", true);
            this.logErrors = zOptBoolean;
            this.fj.i(Boolean.valueOf(zOptBoolean));
            byVar.setLogErrors(this.logErrors);
        }
        String strOptString = jSONObject.optString("id");
        this.fc = strOptString;
        if (TextUtils.isEmpty(strOptString)) {
            this.fc = jSONObject.optString("bannerID", byVar.getId());
        }
        byVar.setId(this.fc);
        String strOptString2 = jSONObject.optString("type");
        if (!TextUtils.isEmpty(strOptString2)) {
            byVar.setType(strOptString2);
        }
        byVar.setWidth(jSONObject.optInt("width", byVar.getWidth()));
        byVar.setHeight(jSONObject.optInt("height", byVar.getHeight()));
        String strOptString3 = jSONObject.optString(MyTargetNativeAdapter.EXTRA_KEY_AGE_RESTRICTIONS);
        if (!TextUtils.isEmpty(strOptString3)) {
            byVar.setAgeRestrictions(strOptString3);
        }
        String strOptString4 = jSONObject.optString("deeplink");
        if (!TextUtils.isEmpty(strOptString4)) {
            byVar.setDeeplink(strOptString4);
        }
        String strOptString5 = jSONObject.optString("trackingLink");
        if (!TextUtils.isEmpty(strOptString5)) {
            byVar.setTrackingLink(strOptString5);
        }
        String strOptString6 = jSONObject.optString("bundle_id");
        if (!TextUtils.isEmpty(strOptString6)) {
            byVar.setBundleId(strOptString6);
        }
        String strOptString7 = jSONObject.optString("urlscheme");
        if (!TextUtils.isEmpty(strOptString7)) {
            byVar.setUrlscheme(strOptString7);
        }
        byVar.setOpenInBrowser(jSONObject.optBoolean("openInBrowser", byVar.isOpenInBrowser()));
        byVar.setDirectLink(jSONObject.optBoolean("directLink", byVar.isDirectLink()));
        byVar.setPaidType(jSONObject.optString("paidType", byVar.getPaidType()));
        String strOptString8 = jSONObject.optString("navigationType");
        if (!TextUtils.isEmpty(strOptString8)) {
            if ("deeplink".equals(strOptString8)) {
                byVar.setNavigationType("store");
            } else {
                byVar.setNavigationType(strOptString8);
            }
        }
        String strOptString9 = jSONObject.optString("title");
        if (!TextUtils.isEmpty(strOptString9)) {
            byVar.setTitle(strOptString9);
        }
        String strOptString10 = jSONObject.optString(InMobiNetworkValues.DESCRIPTION);
        if (!TextUtils.isEmpty(strOptString10)) {
            byVar.setDescription(strOptString10);
        }
        String strOptString11 = jSONObject.optString("disclaimer");
        if (!TextUtils.isEmpty(strOptString11)) {
            byVar.setDisclaimer(strOptString11);
        }
        byVar.setVotes(jSONObject.optInt(MyTargetNativeAdapter.EXTRA_KEY_VOTES, byVar.getVotes()));
        String strOptString12 = jSONObject.optString(MyTargetNativeAdapter.EXTRA_KEY_CATEGORY);
        if (!TextUtils.isEmpty(strOptString12)) {
            byVar.setCategory(strOptString12);
        }
        String strOptString13 = jSONObject.optString(MyTargetNativeAdapter.EXTRA_KEY_SUBCATEGORY);
        if (!TextUtils.isEmpty(strOptString13)) {
            byVar.setSubCategory(strOptString13);
        }
        String strOptString14 = jSONObject.optString(Constants.RequestParameters.DOMAIN);
        if (!TextUtils.isEmpty(strOptString14)) {
            byVar.setDomain(strOptString14);
        }
        byVar.setDuration((float) jSONObject.optDouble(IronSourceConstants.EVENTS_DURATION, byVar.getDuration()));
        if (jSONObject.has(InMobiNetworkValues.RATING)) {
            float fOptDouble = (float) jSONObject.optDouble(InMobiNetworkValues.RATING, -1.0d);
            double d = fOptDouble;
            if (d > 5.0d || d < 0.0d) {
                f("Bad value", "unable to parse rating " + fOptDouble);
            } else {
                byVar.setRating(fOptDouble);
            }
        }
        byVar.setCtaText(jSONObject.optString("ctaText", byVar.getCtaText()));
        String strOptString15 = jSONObject.optString("iconLink");
        int iOptInt = jSONObject.optInt("iconWidth");
        int iOptInt2 = jSONObject.optInt("iconHeight");
        if (!TextUtils.isEmpty(strOptString15)) {
            byVar.setIcon(ImageData.newImageData(strOptString15, iOptInt, iOptInt2));
        }
        String strOptString16 = jSONObject.optString("imageLink");
        int iOptInt3 = jSONObject.optInt("imageWidth");
        int iOptInt4 = jSONObject.optInt("imageHeight");
        if (!TextUtils.isEmpty(strOptString16)) {
            byVar.setImage(ImageData.newImageData(strOptString16, iOptInt3, iOptInt4));
        }
        if (jSONObject.has("clickArea")) {
            int iOptInt5 = jSONObject.optInt("clickArea");
            if (iOptInt5 <= 0) {
                f("Bad value", "Bad ClickArea mask " + iOptInt5);
            } else {
                bqVarH = bq.h(iOptInt5);
                byVar.setClickArea(bqVarH);
            }
        } else if (jSONObject.has("extendedClickArea")) {
            bqVarH = jSONObject.optBoolean("extendedClickArea", true) ? bq.dI : bq.dJ;
            byVar.setClickArea(bqVarH);
        }
        byVar.setAdvertisingLabel(jSONObject.optString(MyTargetNativeAdapter.EXTRA_KEY_ADVERTISING_LABEL, ""));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("adChoices");
        if (jSONObjectOptJSONObject != null) {
            a(byVar, jSONObjectOptJSONObject);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("viewability");
        if (jSONObjectOptJSONObject2 != null) {
            bx viewability = byVar.getViewability();
            if (jSONObjectOptJSONObject2.has("percent")) {
                int iOptInt6 = jSONObjectOptJSONObject2.optInt("percent");
                if (iOptInt6 < 5 || iOptInt6 > 100) {
                    f("Bad value", "invalid viewability percent " + iOptInt6);
                } else {
                    viewability.f(iOptInt6 / 100.0f);
                }
            }
            if (jSONObjectOptJSONObject2.has("rate")) {
                double dOptDouble = jSONObjectOptJSONObject2.optDouble("rate");
                if (dOptDouble >= 0.5d) {
                    viewability.g((float) dOptDouble);
                } else {
                    f("Bad value", "invalid viewability rate " + dOptDouble);
                }
            }
            viewability.h((float) jSONObjectOptJSONObject2.optDouble(IronSourceConstants.EVENTS_DURATION, viewability.bH()));
        }
        byVar.setAppInWhiteList(jSONObject.optBoolean("isAppInWhitelist", byVar.isAppInWhiteList()));
        this.fj.a(byVar.getStatHolder(), jSONObject, this.fc, byVar.getDuration());
    }
}
