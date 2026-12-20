package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class rn {
    private final List<le> a;
    private final op[] b;

    public rn(List<le> list) {
        this.a = list;
        this.b = new op[list.size()];
    }

    public final void a(od odVar, rl.d dVar) {
        for (int i = 0; i < this.b.length; i++) {
            dVar.a();
            op opVarA = odVar.a(dVar.b());
            le leVar = this.a.get(i);
            String str = leVar.i;
            xu.a(MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str), "Invalid closed caption mime type provided: ".concat(String.valueOf(str)));
            opVarA.a(le.a(dVar.c(), str, leVar.c, leVar.A, leVar.B, null, Long.MAX_VALUE, leVar.k));
            this.b[i] = opVarA;
        }
    }

    public final void a(long j, yk ykVar) {
        if (ykVar.b() < 9) {
            return;
        }
        int iO = ykVar.o();
        int iO2 = ykVar.o();
        int iG = ykVar.g();
        if (iO == 434 && iO2 == 1195456820 && iG == 3) {
            uo.b(j, ykVar, this.b);
        }
    }
}
