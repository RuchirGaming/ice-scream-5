package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Ou implements Ju {
    private final Ij a;

    public Ou(Ij ij) {
        this.a = ij;
    }

    @Override // com.yandex.metrica.impl.ob.Ju
    public String get() {
        Ra raO = this.a.o();
        String str = !TextUtils.isEmpty(raO.a) ? raO.a : null;
        if (str != null) {
            return str;
        }
        String strK = this.a.k(null);
        return !TextUtils.isEmpty(strK) ? strK : str;
    }
}
