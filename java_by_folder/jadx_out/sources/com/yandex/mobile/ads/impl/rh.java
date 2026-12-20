package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class rh implements re {
    private yu a;
    private op b;
    private boolean c;

    @Override // com.yandex.mobile.ads.impl.re
    public final void a(yu yuVar, od odVar, rl.d dVar) {
        this.a = yuVar;
        dVar.a();
        op opVarA = odVar.a(dVar.b());
        this.b = opVarA;
        opVarA.a(le.a(dVar.c(), MimeTypes.APPLICATION_SCTE35));
    }

    @Override // com.yandex.mobile.ads.impl.re
    public final void a(yk ykVar) {
        if (!this.c) {
            if (this.a.c() == C.TIME_UNSET) {
                return;
            }
            this.b.a(le.a(null, MimeTypes.APPLICATION_SCTE35, this.a.c()));
            this.c = true;
        }
        int iB = ykVar.b();
        this.b.a(ykVar, iB);
        this.b.a(this.a.b(), 1, iB, 0, null);
    }
}
