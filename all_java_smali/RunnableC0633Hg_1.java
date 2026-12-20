package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hg, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class RunnableC0633Hg implements Runnable {
    public final InterfaceC0632Hf A00;

    public RunnableC0633Hg(InterfaceC0632Hf interfaceC0632Hf) {
        this.A00 = interfaceC0632Hf;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.AB7();
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
