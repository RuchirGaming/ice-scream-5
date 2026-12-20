package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Eh, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class RunnableC0560Eh implements Runnable {
    public final /* synthetic */ RunnableC0563Ek A00;

    public RunnableC0560Eh(RunnableC0563Ek runnableC0563Ek) {
        this.A00 = runnableC0563Ek;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.A0F(5, 3);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
