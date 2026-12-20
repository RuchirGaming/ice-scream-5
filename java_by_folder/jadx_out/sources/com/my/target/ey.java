package com.my.target;

import android.app.UiModeManager;
import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ey extends fb {
    ey() {
    }

    public static boolean B(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        return uiModeManager != null && uiModeManager.getCurrentModeType() == 3;
    }

    @Override // com.my.target.fb
    public void collectData(Context context) {
        addParam("isc", B(context) ? "1" : null);
    }
}
