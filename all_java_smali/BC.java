package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class BC implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ long A02;
    public final /* synthetic */ BF A03;

    public BC(BF bf, int i, long j, long j2) {
        this.A03 = bf;
        this.A00 = i;
        this.A01 = j;
        this.A02 = j2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A03.A01.A9x(this.A00, this.A01, this.A02);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
