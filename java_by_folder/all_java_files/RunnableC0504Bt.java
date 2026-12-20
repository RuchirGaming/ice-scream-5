package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Bt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class RunnableC0504Bt implements Runnable {
    public final /* synthetic */ C0507Bw A00;
    public final /* synthetic */ InterfaceC0508Bx A01;

    public RunnableC0504Bt(C0507Bw c0507Bw, InterfaceC0508Bx interfaceC0508Bx) {
        this.A00 = c0507Bw;
        this.A01 = interfaceC0508Bx;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A01.AAQ();
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
