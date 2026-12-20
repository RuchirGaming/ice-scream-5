package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class BA implements Runnable {
    public final /* synthetic */ long A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ BF A02;
    public final /* synthetic */ String A03;

    public BA(BF bf, String str, long j, long j2) {
        this.A02 = bf;
        this.A03 = str;
        this.A01 = j;
        this.A00 = j2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A02.A01.A9s(this.A03, this.A01, this.A00);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
