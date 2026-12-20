package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Wm {
    private final Oi a;
    private final Cm b;

    public Wm(Context context) {
        this(C1616kl.a(context).c(), new Cm(context));
    }

    public void a(Zm zm) {
        String strA = this.b.a(zm);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        this.a.b(zm.d(), strA);
    }

    Wm(Oi oi, Cm cm) {
        this.a = oi;
        this.b = cm;
    }
}
