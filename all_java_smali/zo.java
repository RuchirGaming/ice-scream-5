package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.Window;
import android.widget.RelativeLayout;
import com.yandex.mobile.ads.nativeads.NativeGenericAd;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class zo implements l {
    private static Long a(Intent intent) {
        try {
            if (!intent.hasExtra("data_identifier")) {
                return null;
            }
            Long lValueOf = Long.valueOf(intent.getLongExtra("data_identifier", -1L));
            try {
                if (lValueOf.longValue() == -1) {
                    return null;
                }
            } catch (Exception unused) {
            }
            return lValueOf;
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.l
    public final k a(Context context, RelativeLayout relativeLayout, n nVar, Intent intent, Window window) {
        Long lA = a(intent);
        zl zlVarA = lA != null ? zm.a().a(lA.longValue()) : null;
        if (zlVarA == null) {
            return null;
        }
        aa<String> aaVarA = zlVarA.a();
        NativeGenericAd nativeGenericAdC = zlVarA.c();
        aae aaeVarB = zlVarA.b();
        String strS = aaVarA.s();
        if (aaeVarB == null || TextUtils.isEmpty(strS)) {
            if (nativeGenericAdC != null) {
                return new afv(context, relativeLayout, window, nativeGenericAdC, nVar);
            }
            return null;
        }
        if (TextUtils.isEmpty(strS)) {
            return null;
        }
        return new zn(context, relativeLayout, nVar, window, new zr(aaVarA, strS, aaeVarB));
    }
}
