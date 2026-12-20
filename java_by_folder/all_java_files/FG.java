package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class FG implements Runnable {
    public final /* synthetic */ C0496Bk A00;

    public FG(C0496Bk c0496Bk) {
        this.A00 = c0496Bk;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            if (!this.A00.A0G) {
                this.A00.A08.AAD(this.A00);
            }
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
