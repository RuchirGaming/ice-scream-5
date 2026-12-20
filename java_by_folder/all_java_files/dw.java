package com.my.target;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.my.target.common.models.ImageData;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class dw {
    private final dn fl;
    private final ct section;

    private dw(ct ctVar, bp bpVar, a aVar, Context context) {
        this.section = ctVar;
        this.fl = dn.b(bpVar, aVar, context);
    }

    public static dw a(ct ctVar, bp bpVar, a aVar, Context context) {
        return new dw(ctVar, bpVar, aVar, context);
    }

    public void a(JSONObject jSONObject, cj cjVar) {
        this.fl.a(jSONObject, cjVar);
        cjVar.setHasNotification(jSONObject.optBoolean("hasNotification", cjVar.isHasNotification()));
        cjVar.setBanner(jSONObject.optBoolean(IronSourceConstants.BANNER_AD_UNIT, cjVar.isBanner()));
        cjVar.setRequireCategoryHighlight(jSONObject.optBoolean("RequireCategoryHighlight", cjVar.isRequireCategoryHighlight()));
        cjVar.setItemHighlight(jSONObject.optBoolean("ItemHighlight", cjVar.isItemHighlight()));
        cjVar.setMain(jSONObject.optBoolean("Main", cjVar.isMain()));
        cjVar.setRequireWifi(jSONObject.optBoolean("RequireWifi", cjVar.isRequireWifi()));
        cjVar.setSubItem(jSONObject.optBoolean("subitem", cjVar.isSubItem()));
        cjVar.setBubbleId(jSONObject.optString("bubble_id", cjVar.getBubbleId()));
        cjVar.setLabelType(jSONObject.optString("labelType", cjVar.getLabelType()));
        cjVar.setStatus(jSONObject.optString("status", cjVar.getStatus()));
        cjVar.setMrgsId(jSONObject.optInt("mrgs_id"));
        cjVar.setCoins(jSONObject.optInt("coins"));
        cjVar.setCoinsIconBgColor(dt.a(jSONObject, "coins_icon_bgcolor", cjVar.getCoinsIconBgColor()));
        cjVar.setCoinsIconTextColor(dt.a(jSONObject, "coins_icon_textcolor", cjVar.getCoinsIconTextColor()));
        String strOptString = jSONObject.optString("icon_hd");
        if (!TextUtils.isEmpty(strOptString)) {
            cjVar.setIcon(ImageData.newImageData(strOptString));
        }
        String strOptString2 = jSONObject.optString("coins_icon_hd");
        if (!TextUtils.isEmpty(strOptString2)) {
            cjVar.setCoinsIcon(ImageData.newImageData(strOptString2));
        }
        String strOptString3 = jSONObject.optString("cross_notif_icon_hd");
        if (!TextUtils.isEmpty(strOptString3)) {
            cjVar.setCrossNotifIcon(ImageData.newImageData(strOptString3));
        }
        String strCl = this.section.cl();
        if (!TextUtils.isEmpty(strCl)) {
            cjVar.setBubbleIcon(ImageData.newImageData(strCl));
        }
        String strCn = this.section.cn();
        if (!TextUtils.isEmpty(strCn)) {
            cjVar.setGotoAppIcon(ImageData.newImageData(strCn));
        }
        String strCm = this.section.cm();
        if (!TextUtils.isEmpty(strCm)) {
            cjVar.setLabelIcon(ImageData.newImageData(strCm));
        }
        String status = cjVar.getStatus();
        if (status != null) {
            String strG = this.section.G(status);
            if (!TextUtils.isEmpty(strG)) {
                cjVar.setStatusIcon(ImageData.newImageData(strG));
            }
        }
        String strCo = this.section.co();
        if (!cjVar.isItemHighlight() || TextUtils.isEmpty(strCo)) {
            return;
        }
        cjVar.setItemHighlightIcon(ImageData.newImageData(strCo));
    }
}
