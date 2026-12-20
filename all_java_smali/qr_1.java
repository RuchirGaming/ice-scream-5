package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class qr implements qs {
    private final List<rl.a> a;
    private final op[] b;
    private boolean c;
    private int d;
    private int e;
    private long f;

    public qr(List<rl.a> list) {
        this.a = list;
        this.b = new op[list.size()];
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a() {
        this.c = false;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(od odVar, rl.d dVar) {
        for (int i = 0; i < this.b.length; i++) {
            rl.a aVar = this.a.get(i);
            dVar.a();
            op opVarA = odVar.a(dVar.b());
            opVarA.a(le.a(dVar.c(), MimeTypes.APPLICATION_DVBSUBS, 0, Collections.singletonList(aVar.c), aVar.a, null));
            this.b[i] = opVarA;
        }
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.c = true;
        this.f = j;
        this.e = 0;
        this.d = 2;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void b() {
        if (this.c) {
            for (op opVar : this.b) {
                opVar.a(this.f, 1, this.e, 0, null);
            }
            this.c = false;
        }
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(yk ykVar) {
        if (this.c) {
            if (this.d != 2 || a(ykVar, 32)) {
                if (this.d != 1 || a(ykVar, 0)) {
                    int iD = ykVar.d();
                    int iB = ykVar.b();
                    for (op opVar : this.b) {
                        ykVar.c(iD);
                        opVar.a(ykVar, iB);
                    }
                    this.e += iB;
                }
            }
        }
    }

    private boolean a(yk ykVar, int i) {
        if (ykVar.b() == 0) {
            return false;
        }
        if (ykVar.g() != i) {
            this.c = false;
        }
        this.d--;
        return this.c;
    }
}
