package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bs, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class RunnableC0503Bs implements Runnable {
    public final /* synthetic */ C0507Bw A00;
    public final /* synthetic */ InterfaceC0508Bx A01;
    public final /* synthetic */ Exception A02;

    public RunnableC0503Bs(C0507Bw c0507Bw, InterfaceC0508Bx interfaceC0508Bx, Exception exc) {
        this.A00 = c0507Bw;
        this.A01 = interfaceC0508Bx;
        this.A02 = exc;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A01.AAR(this.A02);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
