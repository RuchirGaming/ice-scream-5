package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public abstract class Cd {
    public final InterfaceC0512Cb A00;

    public abstract void A0B(IV iv, long j) throws AS;

    public abstract boolean A0C(IV iv) throws AS;

    public Cd(InterfaceC0512Cb interfaceC0512Cb) {
        this.A00 = interfaceC0512Cb;
    }

    public final void A00(IV iv, long j) throws AS {
        if (A0C(iv)) {
            A0B(iv, j);
        }
    }
}
