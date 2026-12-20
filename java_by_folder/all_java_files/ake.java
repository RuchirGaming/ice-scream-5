package com.yandex.mobile.ads.impl;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ake {
    private final Map<as.a, String> a = new HashMap<as.a, String>() { // from class: com.yandex.mobile.ads.impl.ake.1
        {
            put(as.a.AD_NOT_LOADED, "Ad is not loaded");
            put(as.a.APPLICATION_INACTIVE, "Screen is locked");
            put(as.a.INCONSISTENT_ASSET_VALUE, "Asset value %s doesn't match view value");
            put(as.a.NO_AD_VIEW, "No ad view");
            put(as.a.NO_VISIBLE_ADS, "No valid ads in ad unit");
            put(as.a.NO_VISIBLE_REQUIRED_ASSETS, "No visible required assets");
            put(as.a.NOT_ADDED_TO_HIERARCHY, "Ad view is not added to hierarchy");
            put(as.a.NOT_VISIBLE_FOR_PERCENT, "Ad is not visible for percent");
            put(as.a.REQUIRED_ASSET_CAN_NOT_BE_VISIBLE, "Required asset %s is not visible in ad view");
            put(as.a.REQUIRED_ASSET_IS_NOT_SUBVIEW, "Required asset %s is not subview of ad view");
            put(as.a.SUCCESS, "Unknown error, that shouldn't happen");
            put(as.a.SUPERVIEW_HIDDEN, "Ad view is hidden");
            put(as.a.TOO_SMALL, "View is too small");
            put(as.a.VISIBLE_AREA_TOO_SMALL, "Visible area of an ad view is too small");
        }
    };

    public final String a(as asVar) {
        String strA = asVar.a();
        String str = this.a.get(asVar.b());
        return str != null ? String.format(str, strA) : "Visibility error";
    }
}
