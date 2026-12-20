package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Tn {
    private final Cm a;
    private final Sn b;

    public Tn(Cm cm, Sn sn) {
        this.a = cm;
        this.b = sn;
    }

    public _p.a a(long j, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Zm zmA = this.a.a(j, str);
                if (zmA != null) {
                    return this.b.a(zmA);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
