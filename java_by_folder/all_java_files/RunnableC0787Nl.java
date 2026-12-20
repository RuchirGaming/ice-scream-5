package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Nl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class RunnableC0787Nl implements Runnable {
    public final /* synthetic */ C0788Nm A00;
    public final /* synthetic */ InterfaceC0789Nn A01;

    public RunnableC0787Nl(C0788Nm c0788Nm, InterfaceC0789Nn interfaceC0789Nn) {
        this.A00 = c0788Nm;
        this.A01 = interfaceC0789Nn;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A01.A9r();
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
