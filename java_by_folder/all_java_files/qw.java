package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class qw implements qs {
    private final yk a = new yk(10);
    private op b;
    private boolean c;
    private long d;
    private int e;
    private int f;

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a() {
        this.c = false;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(od odVar, rl.d dVar) {
        dVar.a();
        op opVarA = odVar.a(dVar.b());
        this.b = opVarA;
        opVarA.a(le.a(dVar.c(), MimeTypes.APPLICATION_ID3));
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(long j, int i) {
        if ((i & 4) == 0) {
            return;
        }
        this.c = true;
        this.d = j;
        this.e = 0;
        this.f = 0;
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void a(yk ykVar) {
        if (this.c) {
            int iB = ykVar.b();
            int i = this.f;
            if (i < 10) {
                int iMin = Math.min(iB, 10 - i);
                System.arraycopy(ykVar.a, ykVar.d(), this.a.a, this.f, iMin);
                if (this.f + iMin == 10) {
                    this.a.c(0);
                    if (73 != this.a.g() || 68 != this.a.g() || 51 != this.a.g()) {
                        ye.c("Id3Reader", "Discarding invalid ID3 tag");
                        this.c = false;
                        return;
                    } else {
                        this.a.d(3);
                        this.e = this.a.t() + 10;
                    }
                }
            }
            int iMin2 = Math.min(iB, this.e - this.f);
            this.b.a(ykVar, iMin2);
            this.f += iMin2;
        }
    }

    @Override // com.yandex.mobile.ads.impl.qs
    public final void b() {
        int i;
        if (this.c && (i = this.e) != 0 && this.f == i) {
            this.b.a(this.d, 1, i, 0, null);
            this.c = false;
        }
    }
}
