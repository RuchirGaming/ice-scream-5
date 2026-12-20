package com.yandex.mobile.ads.impl;

import java.io.IOException;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class qc implements ob {
    public static final of a = new of() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$qc$eaIKQworvcNh-J5u-V-SayL991c
        @Override // com.yandex.mobile.ads.impl.of
        public final ob[] createExtractors() {
            return qc.a();
        }
    };
    private od b;
    private qh c;
    private boolean d;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ ob[] a() {
        return new ob[]{new qc()};
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final boolean a(oc ocVar) throws InterruptedException, IOException {
        try {
            return b(ocVar);
        } catch (lk unused) {
            return false;
        }
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(od odVar) {
        this.b = odVar;
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final void a(long j, long j2) {
        qh qhVar = this.c;
        if (qhVar != null) {
            qhVar.a(j, j2);
        }
    }

    @Override // com.yandex.mobile.ads.impl.ob
    public final int a(oc ocVar, om omVar) throws InterruptedException, IOException {
        if (this.c == null) {
            if (!b(ocVar)) {
                throw new lk("Failed to determine bitstream type");
            }
            ocVar.a();
        }
        if (!this.d) {
            op opVarA = this.b.a(0);
            this.b.a();
            this.c.a(this.b, opVarA);
            this.d = true;
        }
        return this.c.a(ocVar, omVar);
    }

    private boolean b(oc ocVar) throws InterruptedException, IOException {
        qe qeVar = new qe();
        if (qeVar.a(ocVar, true) && (qeVar.b & 2) == 2) {
            int iMin = Math.min(qeVar.i, 8);
            yk ykVar = new yk(iMin);
            ocVar.d(ykVar.a, 0, iMin);
            ykVar.c(0);
            if (qb.a(ykVar)) {
                this.c = new qb();
            } else {
                ykVar.c(0);
                if (qi.a(ykVar)) {
                    this.c = new qi();
                } else {
                    ykVar.c(0);
                    if (qg.a(ykVar)) {
                        this.c = new qg();
                    }
                }
            }
            return true;
        }
        return false;
    }
}
