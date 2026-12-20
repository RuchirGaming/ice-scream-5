package com.my.target;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.sdk.AppLovinEventTypes;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ew extends fb {
    ew() {
    }

    @Override // com.my.target.fb
    public synchronized void collectData(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            removeAll();
            return;
        }
        int intExtra = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
        int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
        int intExtra3 = intentRegisterReceiver.getIntExtra("status", 1);
        if (intExtra >= 0 && intExtra2 > 0) {
            addParam("bl", String.valueOf((intExtra * 100) / intExtra2));
        }
        addParam("bs", String.valueOf(intExtra3));
    }
}
