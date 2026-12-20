package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class HW implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ C0961Uf A03;

    public HW(C0961Uf c0961Uf, int i, long j, long j2) {
        this.A03 = c0961Uf;
        this.A00 = i;
        this.A02 = j;
        this.A01 = j2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A03.A07.A9z(this.A00, this.A02, this.A01);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
