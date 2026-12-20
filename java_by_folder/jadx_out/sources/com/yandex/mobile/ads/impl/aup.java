package com.yandex.mobile.ads.impl;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aup {
    private final cc a = new cc();
    private final auq b = new auq();

    public final atg a(arl arlVar) {
        String strA = cc.a(arlVar);
        if (!TextUtils.isEmpty(strA)) {
            try {
                atf atfVarA = this.b.a(strA);
                if (atfVarA != null) {
                    if (!(arlVar.c != null ? cb.b(arlVar.c, are.YMAD_RAW_VAST_ENABLED) : false)) {
                        strA = null;
                    }
                    return new atg(atfVarA, strA);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
