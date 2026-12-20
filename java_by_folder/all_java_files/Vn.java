package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Vn {
    private final Cm a;
    private final Un b;

    public Vn(Cm cm, Un un) {
        this.a = cm;
        this.b = un;
    }

    public _p.b a(long j, String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                C1958xn c1958xnB = this.a.b(j, str);
                if (c1958xnB != null) {
                    return this.b.a(c1958xnB);
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
