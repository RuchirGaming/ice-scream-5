package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class J4 implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ J8 A02;

    public J4(J8 j8, int i, long j) {
        this.A02 = j8;
        this.A00 = i;
        this.A01 = j;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A02.A01.AAS(this.A00, this.A01);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
