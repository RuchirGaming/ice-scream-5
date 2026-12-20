package com.yandex.metrica.impl.ob;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.tg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1847tg extends AbstractC1744pg {
    private final C1371bh b;

    public C1847tg(Qe qe) {
        this(qe, qe.m());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1638lg
    public boolean a(W w) {
        if (TextUtils.isEmpty(w.g())) {
            return false;
        }
        w.a(this.b.a(w.g()));
        return false;
    }

    C1847tg(Qe qe, C1371bh c1371bh) {
        super(qe);
        this.b = c1371bh;
    }
}
