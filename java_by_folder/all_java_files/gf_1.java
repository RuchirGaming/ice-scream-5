package com.tapjoy.internal;

import android.content.Context;
import com.tapjoy.TJPlacement;
import com.tapjoy.TJPlacementListener;
import com.tapjoy.TJPrivacyPolicy;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class gf extends ge {
    gf() {
    }

    @Override // com.tapjoy.internal.ge
    public final Object a(Context context, String str, TJPlacementListener tJPlacementListener) {
        return new TJPlacement(context, str, tJPlacementListener);
    }

    @Override // com.tapjoy.internal.ge
    public final Object b() {
        return TJPrivacyPolicy.getInstance();
    }
}
