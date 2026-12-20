package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Fg extends AbstractC1744pg {
    public Fg(Qe qe) {
        super(qe);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1638lg
    public boolean a(W w) {
        String strS = a().s();
        String strK = w.k();
        a().b(strK);
        if (TextUtils.equals(strS, strK)) {
            return false;
        }
        a().a(E.s());
        return false;
    }
}
