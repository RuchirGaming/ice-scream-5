package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class J7 implements Runnable {
    public final /* synthetic */ C0495Bj A00;
    public final /* synthetic */ J8 A01;

    public J7(J8 j8, C0495Bj c0495Bj) {
        this.A01 = j8;
        this.A00 = c0495Bj;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.A00();
            this.A01.A01.ACQ(this.A00);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
