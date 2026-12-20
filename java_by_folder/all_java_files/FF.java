package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class FF implements Runnable {
    public final /* synthetic */ C0496Bk A00;

    public FF(C0496Bk c0496Bk) {
        this.A00 = c0496Bk;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.A09();
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
