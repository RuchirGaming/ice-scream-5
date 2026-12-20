package com.google.ads.mediation.mytarget;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.ads.AdSize;
import com.my.target.ads.MyTargetView;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class MyTargetTools {
    private static final String KEY_SLOT_ID = "slotId";
    public static final int MIN_BANNER_HEIGHT_DP = 50;
    public static final float MIN_BANNER_PROPORTION = 0.75f;
    static final String PARAM_MEDIATION_KEY = "mediation";
    static final String PARAM_MEDIATION_VALUE = "1";

    MyTargetTools() {
    }

    static int checkAndGetSlotId(Context context, Bundle bundle) {
        if (context == null) {
            Log.w(MyTargetMediationAdapter.TAG, "Failed to request ad from MyTarget: Context is null.");
            return -1;
        }
        if (bundle == null) {
            Log.w(MyTargetMediationAdapter.TAG, "Failed to request ad from MyTarget: serverParameters is null.");
            return -1;
        }
        String string = bundle.getString(KEY_SLOT_ID);
        if (TextUtils.isEmpty(string)) {
            Log.w(MyTargetMediationAdapter.TAG, "Failed to request ad from MyTarget: Missing or Invalid Slot ID.");
            return -1;
        }
        try {
            return Integer.parseInt(string);
        } catch (NumberFormatException e) {
            Log.w(MyTargetMediationAdapter.TAG, "Failed to request ad from MyTarget.", e);
            return -1;
        }
    }

    static MyTargetView.AdSize getSupportedAdSize(AdSize adSize, Context context) {
        int width = adSize.getWidth();
        if (width < 0) {
            width = toDips(adSize.getWidthInPixels(context), context);
        }
        int height = adSize.getHeight();
        if (height < 0) {
            height = toDips(adSize.getHeightInPixels(context), context);
        }
        if (width == 300 && height == 250) {
            return MyTargetView.AdSize.ADSIZE_300x250;
        }
        if (width == 728 && height == 90) {
            return MyTargetView.AdSize.ADSIZE_728x90;
        }
        if (width == 320 && height == 50) {
            return MyTargetView.AdSize.ADSIZE_320x50;
        }
        if (width <= 0 || height < 50 || height >= width * 0.75f) {
            return null;
        }
        return MyTargetView.AdSize.getAdSizeForCurrentOrientation(width, height, context);
    }

    static int toDips(int i, Context context) {
        return Math.round(i / (context.getResources().getDisplayMetrics().densityDpi / 160.0f));
    }
}
