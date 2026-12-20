package com.unity3d.player;

import android.util.Log;
import com.adcolony.sdk.AdColonyAppOptions;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class g {
    protected static boolean a = false;

    protected static void Log(int i, String str) {
        if (a) {
            return;
        }
        if (i == 6) {
            Log.e(AdColonyAppOptions.UNITY, str);
        }
        if (i == 5) {
            Log.w(AdColonyAppOptions.UNITY, str);
        }
    }
}
