package com.fyber.inneractive.sdk.util;

import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class e {
    public static boolean a(UnitDisplayType unitDisplayType, com.fyber.inneractive.sdk.config.i iVar) {
        return !unitDisplayType.isFullscreenUnit() || iVar.a("use_fraud_detection_fullscreen", true);
    }
}
