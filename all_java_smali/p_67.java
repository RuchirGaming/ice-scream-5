package com.my.target;

import android.content.Context;
import com.my.target.common.models.VideoData;
import com.tapjoy.TJAdUnitConstants;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class p extends c<cq> implements du.a {
    private String mraidJs;

    private p() {
    }

    private cq a(cq cqVar, ec<VideoData> ecVar, bp bpVar) {
        if (cqVar == null) {
            cqVar = cq.bW();
        }
        cf<VideoData> cfVar = (cf) ecVar.cU().get(0);
        ce ceVarNewBanner = ce.newBanner();
        ceVarNewBanner.setCtaText(cfVar.getCtaText());
        ceVarNewBanner.setVideoBanner(cfVar);
        ceVarNewBanner.setStyle(1);
        ceVarNewBanner.setTrackingLink(cfVar.getTrackingLink());
        Boolean boolBm = bpVar.bm();
        if (boolBm != null) {
            ceVarNewBanner.setDirectLink(boolBm.booleanValue());
        }
        Boolean boolBn = bpVar.bn();
        if (boolBn != null) {
            ceVarNewBanner.setOpenInBrowser(boolBn.booleanValue());
        }
        Boolean boolBo = bpVar.bo();
        if (boolBo != null) {
            cfVar.setAllowReplay(boolBo.booleanValue());
        }
        Boolean boolBg = bpVar.bg();
        if (boolBg != null) {
            cfVar.setAllowClose(boolBg.booleanValue());
        }
        float allowCloseDelay = bpVar.getAllowCloseDelay();
        if (allowCloseDelay >= 0.0f) {
            cfVar.setAllowCloseDelay(allowCloseDelay);
        }
        Iterator<cy> it = cfVar.getStatHolder().K(TJAdUnitConstants.String.CLICK).iterator();
        while (it.hasNext()) {
            ceVarNewBanner.getStatHolder().b(it.next());
        }
        cqVar.a(ceVarNewBanner);
        for (bz bzVar : cfVar.getCompanionBanners()) {
            ca caVarFromCompanion = null;
            if (bzVar.getHtmlResource() != null) {
                caVarFromCompanion = cc.fromCompanion(bzVar);
            } else if (bzVar.getStaticResource() != null) {
                caVarFromCompanion = cd.fromCompanion(bzVar);
            }
            if (caVarFromCompanion != null) {
                ceVarNewBanner.setEndCard(caVarFromCompanion);
                break;
            }
        }
        return cqVar;
    }

    private cq a(String str, bp bpVar, a aVar, cq cqVar, Context context) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        cl clVarH;
        JSONObject jSONObjectA = a(str, context);
        if (jSONObjectA == null) {
            return cqVar;
        }
        if (cqVar == null) {
            cqVar = cq.bW();
        }
        this.mraidJs = jSONObjectA.optString("mraid.js");
        JSONObject jSONObjectA2 = a(jSONObjectA, aVar.getFormat());
        if (jSONObjectA2 == null) {
            if (aVar.isMediationEnabled() && (jSONObjectOptJSONObject2 = jSONObjectA.optJSONObject("mediation")) != null && (clVarH = du.a(this, bpVar, aVar, context).h(jSONObjectOptJSONObject2)) != null) {
                cqVar.a(clVarH);
            }
            return cqVar;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectA2.optJSONArray("banners");
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0)) != null) {
            if ("additionalData".equals(jSONObjectOptJSONObject.optString("type", ""))) {
                a(jSONObjectOptJSONObject, bpVar, aVar, context);
            } else {
                ca caVarC = dr.d(bpVar, aVar, context).c(jSONObjectOptJSONObject, this.mraidJs);
                if (caVarC != null) {
                    cqVar.a(caVarC);
                }
            }
        }
        return cqVar;
    }

    private JSONObject a(JSONObject jSONObject, String str) {
        if (!Tracker.Events.CREATIVE_FULLSCREEN.equals(str) && !"rewarded".equals(str)) {
            return jSONObject.optJSONObject(str);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(Tracker.Events.CREATIVE_FULLSCREEN);
        return jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject : jSONObject.optJSONObject("rewarded");
    }

    public static void a(JSONObject jSONObject, bp bpVar, a aVar, Context context) {
        bp bpVarD = dl.a(bpVar, aVar, context).d(jSONObject);
        if (bpVarD != null) {
            bpVar.b(bpVarD);
        }
    }

    private cq b(String str, bp bpVar, a aVar, cq cqVar, Context context) {
        ec<VideoData> ecVarA = ec.a(aVar, bpVar, context);
        ecVarA.S(str);
        return !ecVarA.cU().isEmpty() ? a(cqVar, ecVarA, bpVar) : cqVar;
    }

    public static c<cq> f() {
        return new p();
    }

    @Override // com.my.target.c
    public cq a(String str, bp bpVar, cq cqVar, a aVar, Context context) {
        return c.isVast(str) ? b(str, bpVar, aVar, cqVar, context) : a(str, bpVar, aVar, cqVar, context);
    }

    @Override // com.my.target.du.a
    public cn b(JSONObject jSONObject, bp bpVar, a aVar, Context context) {
        ca caVarC = dr.d(bpVar, aVar, context).c(jSONObject, this.mraidJs);
        if (caVarC == null) {
            return null;
        }
        cq cqVarBW = cq.bW();
        cqVarBW.a(caVarC);
        return cqVarBW;
    }
}
