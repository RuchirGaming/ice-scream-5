package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class BD implements Runnable {
    public final /* synthetic */ BF A00;
    public final /* synthetic */ C0495Bj A01;

    public BD(BF bf, C0495Bj c0495Bj) {
        this.A00 = bf;
        this.A01 = c0495Bj;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A01.A00();
            this.A00.A01.A9t(this.A01);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
