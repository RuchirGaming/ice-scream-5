package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class FP implements Runnable {
    public final /* synthetic */ FY A00;
    public final /* synthetic */ InterfaceC0578Fb A01;

    public FP(FY fy, InterfaceC0578Fb interfaceC0578Fb) {
        this.A00 = fy;
        this.A01 = interfaceC0578Fb;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A01.ABG(this.A00.A00, this.A00.A01);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
