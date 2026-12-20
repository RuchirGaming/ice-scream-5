package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.my.target.common.models.ImageData;
import com.my.target.common.models.VideoData;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dr {
    private final a adConfig;
    private final Context context;
    private final bp fk;
    private final dn fl;
    private boolean logErrors = true;

    private dr(bp bpVar, a aVar, Context context) {
        this.fk = bpVar;
        this.adConfig = aVar;
        this.context = context;
        this.fl = dn.b(bpVar, aVar, context);
    }

    private void a(JSONObject jSONObject, bu buVar) {
        buVar.i(dt.a(jSONObject, "ctaButtonColor", buVar.bu()));
        buVar.j(dt.a(jSONObject, "ctaButtonTouchColor", buVar.bv()));
        buVar.k(dt.a(jSONObject, "ctaButtonTextColor", buVar.bw()));
        buVar.setBackgroundColor(dt.a(jSONObject, "backgroundColor", buVar.getBackgroundColor()));
        buVar.setTextColor(dt.a(jSONObject, "textColor", buVar.getTextColor()));
        buVar.setTitleColor(dt.a(jSONObject, "titleTextColor", buVar.getTextColor()));
        buVar.n(dt.a(jSONObject, "domainTextColor", buVar.bA()));
        buVar.m(dt.a(jSONObject, "progressBarColor", buVar.by()));
        buVar.l(dt.a(jSONObject, "barColor", buVar.bx()));
        float fOptDouble = (float) jSONObject.optDouble("barOverlayAlpha", buVar.bz());
        if (0.0f <= fOptDouble && fOptDouble <= 1.0f) {
            buVar.e(fOptDouble);
        }
        String strOptString = jSONObject.optString("storeIcon");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        buVar.a(ImageData.newImageData(strOptString));
    }

    private void b(String str, String str2, String str3) {
        if (this.logErrors) {
            dh.M(str).N(str2).v(this.adConfig.getSlotId()).P(str3).O(this.fk.getUrl()).v(this.context);
        }
    }

    private void b(JSONObject jSONObject, ca caVar) {
        this.fl.a(jSONObject, caVar);
        this.logErrors = caVar.isLogErrors();
        caVar.setAllowBackButton(jSONObject.optBoolean("allowBackButton", caVar.isAllowBackButton()));
        caVar.setAllowCloseDelay((float) jSONObject.optDouble("allowCloseDelay", caVar.getAllowCloseDelay()));
        String strOptString = jSONObject.optString("close_icon_hd");
        if (TextUtils.isEmpty(strOptString)) {
            return;
        }
        caVar.setCloseIcon(ImageData.newImageData(strOptString));
    }

    public static dr d(bp bpVar, a aVar, Context context) {
        return new dr(bpVar, aVar, context);
    }

    cb a(JSONObject jSONObject, ca caVar) {
        String id;
        String str;
        cb cbVarNewCard = cb.newCard(caVar);
        cbVarNewCard.setClickArea(caVar.getClickArea());
        this.fl.a(jSONObject, cbVarNewCard);
        if (!jSONObject.has("title")) {
            cbVarNewCard.setImageOnly(true);
        }
        if (TextUtils.isEmpty(cbVarNewCard.getTrackingLink())) {
            id = caVar.getId();
            str = "no tracking link in interstitialAdCard";
        } else {
            if (cbVarNewCard.getImage() != null) {
                cbVarNewCard.setId(jSONObject.optString("cardID", cbVarNewCard.getId()));
                return cbVarNewCard;
            }
            id = caVar.getId();
            str = "no image in interstitialAdCard";
        }
        b("Required field", str, id);
        return null;
    }

    boolean a(JSONObject jSONObject, cc ccVar, String str) {
        String strG;
        b(jSONObject, ccVar);
        String strOptString = jSONObject.optString("source");
        if (TextUtils.isEmpty(strOptString)) {
            b("Required field", "Banner with type 'html' has no source field", ccVar.getId());
            return false;
        }
        String strDecode = ip.decode(strOptString);
        if (!TextUtils.isEmpty(str) && (strG = dn.g(str, strDecode)) != null) {
            ccVar.setType("mraid");
            strDecode = strG;
        }
        ccVar.setSource(strDecode);
        ccVar.setTimeToReward((float) jSONObject.optDouble("timeToReward", ccVar.getTimeToReward()));
        return true;
    }

    boolean a(JSONObject jSONObject, cd cdVar) {
        b(jSONObject, cdVar);
        return ds.e(this.fk, this.adConfig, this.context).b(jSONObject, cdVar);
    }

    boolean a(JSONObject jSONObject, ce ceVar, String str) {
        JSONObject jSONObjectOptJSONObject;
        cb cbVarA;
        b(jSONObject, ceVar);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("styleSettings");
        if (jSONObjectOptJSONObject2 != null) {
            a(jSONObjectOptJSONObject2, ceVar.getPromoStyleSettings());
        }
        ceVar.setStyle(jSONObject.optInt("style", ceVar.getStyle()));
        ceVar.setCloseOnClick(jSONObject.optBoolean("closeOnClick", ceVar.isCloseOnClick()));
        ceVar.setVideoRequired(jSONObject.optBoolean("videoRequired", ceVar.isVideoRequired()));
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("cards");
        if (jSONArrayOptJSONArray != null && io.fj()) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject3 != null && (cbVarA = a(jSONObjectOptJSONObject3, ceVar)) != null) {
                    ceVar.addInterstitialAdCard(cbVarA);
                }
            }
        }
        if (ceVar.getInterstitialAdCards().isEmpty() && (jSONObjectOptJSONObject = jSONObject.optJSONObject("video")) != null) {
            cf<VideoData> cfVarNewVideoBanner = cf.newVideoBanner();
            cfVarNewVideoBanner.setId(ceVar.getId());
            cfVarNewVideoBanner.setLogErrors(ceVar.isLogErrors());
            if (Cdo.c(this.fk, this.adConfig, this.context).a(jSONObjectOptJSONObject, cfVarNewVideoBanner)) {
                ceVar.setVideoBanner(cfVarNewVideoBanner);
                if (cfVarNewVideoBanner.isAutoPlay()) {
                    ceVar.setAllowClose(cfVarNewVideoBanner.isAllowClose());
                    ceVar.setAllowCloseDelay(cfVarNewVideoBanner.getAllowCloseDelay());
                }
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("endcard");
            if (jSONObjectOptJSONObject4 != null) {
                ca caVarC = c(jSONObjectOptJSONObject4, str);
                if (caVarC != null && caVarC.getId().length() == 0) {
                    caVarC.setId(ceVar.getId());
                }
                ceVar.setEndCard(caVarC);
            }
        }
        String strOptString = jSONObject.optString("adIconLink");
        if (TextUtils.isEmpty(strOptString)) {
            return true;
        }
        ceVar.setAdIcon(ImageData.newImageData(strOptString));
        ceVar.setAdIconClickLink(jSONObject.optString("adIconClickLink"));
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x003b  */
    public ca c(JSONObject jSONObject, String str) {
        byte b;
        switch (jSONObject.optString("type", "")) {
            case "banner":
                b = 1;
                break;
            case "html":
                b = 3;
                break;
            case "promo":
                b = 2;
                break;
            case "fullscreen":
                b = 0;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0 || b == 1) {
            cd cdVarNewBanner = cd.newBanner();
            if (a(jSONObject, cdVarNewBanner)) {
                return cdVarNewBanner;
            }
            return null;
        }
        if (b == 2) {
            ce ceVarNewBanner = ce.newBanner();
            if (a(jSONObject, ceVarNewBanner, str)) {
                return ceVarNewBanner;
            }
            return null;
        }
        if (b != 3) {
            return null;
        }
        cc ccVarNewBanner = cc.newBanner();
        if (a(jSONObject, ccVarNewBanner, str)) {
            return ccVarNewBanner;
        }
        return null;
    }
}
