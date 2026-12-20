package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Eg extends AbstractC1744pg {
    public Eg(Qe qe) {
        super(qe);
    }

    private boolean b(W w) {
        return !TextUtils.isEmpty(w.m()) && TextUtils.isEmpty(a().k());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1638lg
    public boolean a(W w) {
        if (!b(w)) {
            return false;
        }
        a().a(w.m());
        return false;
    }
}
