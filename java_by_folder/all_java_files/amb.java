package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class amb implements cq<alf> {
    private final cc a = new cc();
    private final amd b;

    public amb(Context context) {
        this.b = new amd(context);
    }

    public final alf a(String str) {
        try {
            alf alfVarA = this.b.a(str);
            try {
                alfVarA.a("status", kc.c.SUCCESS);
                return alfVarA;
            } catch (com.yandex.mobile.ads.nativeads.af | JSONException unused) {
                return alfVarA;
            }
        } catch (com.yandex.mobile.ads.nativeads.af | JSONException unused2) {
            return null;
        }
    }

    @Override // com.yandex.mobile.ads.impl.cq
    public final /* synthetic */ alf b(arl arlVar) {
        String strA = cc.a(arlVar);
        if (TextUtils.isEmpty(strA)) {
            return null;
        }
        return a(strA);
    }
}
