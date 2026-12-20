package com.my.target;

import android.content.Context;
import com.my.target.common.models.ImageData;
import java.util.ArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class y extends d<ct> {
    private y() {
    }

    public static y l() {
        return new y();
    }

    @Override // com.my.target.d
    public ct a(ct ctVar, a aVar, Context context) {
        if (aVar.getCachePeriod() > 0 && !ctVar.isCached() && ctVar.ci() != null) {
            hy hyVarY = hy.Y(context);
            int slotId = aVar.getSlotId();
            if (hyVarY != null) {
                hyVarY.a(slotId, ctVar.ci().toString(), false);
            } else {
                ae.a("unable to open disk cache and save data for slotId " + slotId);
            }
        }
        int cachePolicy = aVar.getCachePolicy();
        if (cachePolicy == 0 || cachePolicy == 1) {
            ArrayList arrayList = new ArrayList();
            for (cj cjVar : ctVar.ca()) {
                ImageData statusIcon = cjVar.getStatusIcon();
                ImageData coinsIcon = cjVar.getCoinsIcon();
                ImageData gotoAppIcon = cjVar.getGotoAppIcon();
                ImageData icon = cjVar.getIcon();
                ImageData labelIcon = cjVar.getLabelIcon();
                ImageData bubbleIcon = cjVar.getBubbleIcon();
                ImageData itemHighlightIcon = cjVar.getItemHighlightIcon();
                ImageData crossNotifIcon = cjVar.getCrossNotifIcon();
                if (statusIcon != null) {
                    arrayList.add(statusIcon);
                }
                if (coinsIcon != null) {
                    arrayList.add(coinsIcon);
                }
                if (gotoAppIcon != null) {
                    arrayList.add(gotoAppIcon);
                }
                if (icon != null) {
                    arrayList.add(icon);
                }
                if (labelIcon != null) {
                    arrayList.add(labelIcon);
                }
                if (bubbleIcon != null) {
                    arrayList.add(bubbleIcon);
                }
                if (itemHighlightIcon != null) {
                    arrayList.add(itemHighlightIcon);
                }
                if (crossNotifIcon != null) {
                    arrayList.add(crossNotifIcon);
                }
            }
            if (arrayList.size() > 0) {
                ia.g(arrayList).aa(context);
            }
        }
        return ctVar;
    }
}
