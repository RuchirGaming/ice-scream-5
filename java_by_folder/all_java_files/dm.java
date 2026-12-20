package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.my.target.common.models.AudioData;
import com.my.target.common.models.ShareButtonData;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dm {
    private final a adConfig;
    private final Context context;
    private final bp fk;
    private final dn fl;
    private boolean logErrors = true;

    private dm(cr crVar, bp bpVar, a aVar, Context context) {
        this.fk = bpVar;
        this.adConfig = aVar;
        this.context = context;
        this.fl = dn.b(bpVar, aVar, context);
    }

    public static dm a(cr crVar, bp bpVar, a aVar, Context context) {
        return new dm(crVar, bpVar, aVar, context);
    }

    private bz b(JSONObject jSONObject, String str) {
        bz bzVarNewBanner = bz.newBanner();
        this.fl.a(jSONObject, bzVarNewBanner);
        if (bzVarNewBanner.getWidth() == 0 || bzVarNewBanner.getHeight() == 0) {
            b("Required field", "Unable to add companion banner with width " + bzVarNewBanner.getWidth() + " and height " + bzVarNewBanner.getHeight(), str);
            return null;
        }
        bzVarNewBanner.setAssetWidth(jSONObject.optInt("assetWidth"));
        bzVarNewBanner.setAssetHeight(jSONObject.optInt("assetHeight"));
        bzVarNewBanner.setExpandedWidth(jSONObject.optInt("expandedWidth"));
        bzVarNewBanner.setExpandedHeight(jSONObject.optInt("expandedHeight"));
        bzVarNewBanner.setStaticResource(jSONObject.optString("staticResource"));
        bzVarNewBanner.setIframeResource(jSONObject.optString("iframeResource"));
        bzVarNewBanner.setHtmlResource(jSONObject.optString("htmlResource"));
        bzVarNewBanner.setApiFramework(jSONObject.optString("apiFramework"));
        bzVarNewBanner.setAdSlotID(jSONObject.optString("adSlotID"));
        String strOptString = jSONObject.optString("required");
        if (strOptString != null) {
            if (TtmlNode.COMBINE_ALL.equals(strOptString) || "any".equals(strOptString) || "none".equals(strOptString)) {
                bzVarNewBanner.setRequired(strOptString);
            } else {
                b("Bad value", "Wrong companion required attribute:" + strOptString, str);
            }
        }
        return bzVarNewBanner;
    }

    private void b(String str, String str2, String str3) {
        if (this.logErrors) {
            dh.M(str).N(str2).v(this.adConfig.getSlotId()).P(str3).O(this.fk.getUrl()).v(this.context);
        }
    }

    private void b(JSONObject jSONObject, cf<AudioData> cfVar) {
        c(jSONObject, cfVar);
        Boolean boolBg = this.fk.bg();
        cfVar.setAllowClose(boolBg != null ? boolBg.booleanValue() : jSONObject.optBoolean("allowClose", cfVar.isAllowClose()));
        Boolean boolBi = this.fk.bi();
        cfVar.setAllowSeek(boolBi != null ? boolBi.booleanValue() : jSONObject.optBoolean("allowSeek", cfVar.isAllowSeek()));
        Boolean boolBj = this.fk.bj();
        cfVar.setAllowSkip(boolBj != null ? boolBj.booleanValue() : jSONObject.optBoolean("allowSkip", cfVar.isAllowSkip()));
        Boolean boolBk = this.fk.bk();
        cfVar.setAllowTrackChange(boolBk != null ? boolBk.booleanValue() : jSONObject.optBoolean("allowTrackChange", cfVar.isAllowTrackChange()));
        Boolean boolBh = this.fk.bh();
        cfVar.setAllowPause(boolBh != null ? boolBh.booleanValue() : jSONObject.optBoolean("hasPause", cfVar.isAllowPause()));
        Boolean boolBo = this.fk.bo();
        cfVar.setAllowReplay(boolBo != null ? boolBo.booleanValue() : jSONObject.optBoolean("allowReplay", cfVar.isAllowReplay()));
        float allowCloseDelay = this.fk.getAllowCloseDelay();
        if (allowCloseDelay >= 0.0f) {
            cfVar.setAllowCloseDelay(allowCloseDelay);
        } else {
            cfVar.setAllowCloseDelay((float) jSONObject.optDouble("allowCloseDelay", cfVar.getAllowCloseDelay()));
        }
    }

    private void c(JSONObject jSONObject, cf<AudioData> cfVar) {
        double point = this.fk.getPoint();
        if (point < 0.0d) {
            point = jSONObject.optDouble("point");
        }
        double d = -1.0d;
        if (Double.isNaN(point)) {
            point = -1.0d;
        } else if (point < 0.0d) {
            b("Bad value", "Wrong value " + point + " for point", cfVar.getId());
        }
        double pointP = this.fk.getPointP();
        if (pointP < 0.0d) {
            pointP = jSONObject.optDouble("pointP");
        }
        if (Double.isNaN(pointP)) {
            pointP = -1.0d;
        } else if (pointP < 0.0d) {
            b("Bad value", "Wrong value " + pointP + " for pointP", cfVar.getId());
        }
        if (point >= 0.0d || pointP >= 0.0d) {
            d = point;
        } else {
            pointP = 50.0d;
        }
        cfVar.setPoint((float) d);
        cfVar.setPointP((float) pointP);
    }

    private boolean d(JSONObject jSONObject, cf<AudioData> cfVar) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("mediafiles");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            ae.a("mediafiles array is empty");
            return false;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("src");
                if (!TextUtils.isEmpty(strOptString)) {
                    AudioData audioDataNewAudioData = AudioData.newAudioData(strOptString);
                    audioDataNewAudioData.setBitrate(jSONObjectOptJSONObject.optInt("bitrate"));
                    cfVar.setMediaData(audioDataNewAudioData);
                    return true;
                }
                b("Bad value", "bad mediafile object, src = " + strOptString, cfVar.getId());
            }
        }
        return false;
    }

    public boolean a(JSONObject jSONObject, cf<AudioData> cfVar) {
        bz bzVarB;
        this.fl.a(jSONObject, cfVar);
        this.logErrors = cfVar.isLogErrors();
        if (cfVar.getType().equals("statistics")) {
            c(jSONObject, cfVar);
            return true;
        }
        float fOptDouble = (float) jSONObject.optDouble(IronSourceConstants.EVENTS_DURATION, 0.0d);
        if (fOptDouble <= 0.0f) {
            b("Required field", "unable to set duration " + fOptDouble, cfVar.getId());
            return false;
        }
        cfVar.setAutoPlay(jSONObject.optBoolean("autoplay", cfVar.isAutoPlay()));
        cfVar.setHasCtaButton(jSONObject.optBoolean("hasCtaButton", cfVar.isHasCtaButton()));
        cfVar.setAdText(jSONObject.optString("adText", cfVar.getAdText()));
        b(jSONObject, cfVar);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("companionAds");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null && (bzVarB = b(jSONObjectOptJSONObject, cfVar.getId())) != null) {
                    cfVar.addCompanion(bzVarB);
                }
            }
        }
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("shareButtons");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray2.optJSONObject(i2);
                if (jSONObjectOptJSONObject2 != null) {
                    ShareButtonData shareButtonDataNewData = ShareButtonData.newData();
                    shareButtonDataNewData.setName(jSONObjectOptJSONObject2.optString("name"));
                    shareButtonDataNewData.setUrl(jSONObjectOptJSONObject2.optString("url"));
                    shareButtonDataNewData.setImageUrl(jSONObjectOptJSONObject2.optString("imageUrl"));
                    cfVar.addShareButtonData(shareButtonDataNewData);
                }
            }
        }
        return d(jSONObject, cfVar);
    }
}
