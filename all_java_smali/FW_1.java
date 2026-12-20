package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class FW implements Runnable {
    public final /* synthetic */ FY A00;
    public final /* synthetic */ C0577Fa A01;
    public final /* synthetic */ InterfaceC0578Fb A02;

    public FW(FY fy, InterfaceC0578Fb interfaceC0578Fb, C0577Fa c0577Fa) {
        this.A00 = fy;
        this.A02 = interfaceC0578Fb;
        this.A01 = c0577Fa;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A02.AAN(this.A00.A00, this.A00.A01, this.A01);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
