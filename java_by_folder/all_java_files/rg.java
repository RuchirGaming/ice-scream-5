package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class rg {
    private final List<le> a;
    private final op[] b;

    public rg(List<le> list) {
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
            opVarA.a(le.a(leVar.a != null ? leVar.a : dVar.c(), str, leVar.c, leVar.A, leVar.B, null, Long.MAX_VALUE, leVar.k));
            this.b[i] = opVarA;
        }
    }

    public final void a(long j, yk ykVar) {
        uo.a(j, ykVar, this.b);
    }
}
