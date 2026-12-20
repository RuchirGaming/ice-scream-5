package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class BE implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ BF A01;

    public BE(BF bf, int i) {
        this.A01 = bf;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A01.A01.A9w(this.A00);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
