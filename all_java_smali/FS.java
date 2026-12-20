package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class FS implements Runnable {
    public final /* synthetic */ FY A00;
    public final /* synthetic */ FZ A01;
    public final /* synthetic */ C0577Fa A02;
    public final /* synthetic */ InterfaceC0578Fb A03;

    public FS(FY fy, InterfaceC0578Fb interfaceC0578Fb, FZ fz, C0577Fa c0577Fa) {
        this.A00 = fy;
        this.A03 = interfaceC0578Fb;
        this.A01 = fz;
        this.A02 = c0577Fa;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A03.AAz(this.A00.A00, this.A00.A01, this.A01, this.A02);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
