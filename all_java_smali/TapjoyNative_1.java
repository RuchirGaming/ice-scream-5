package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacementListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class TapjoyNative {
    public static Object createPlacement(Context context, String str, TJPlacementListener tJPlacementListener) {
        return ge.a().a(context, str, tJPlacementListener);
    }

    public static Object getPrivacyPolicy() {
        return ge.a().b();
    }
}
