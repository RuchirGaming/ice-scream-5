package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.Format;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class J3 implements Runnable {
    public final /* synthetic */ Format A00;
    public final /* synthetic */ J8 A01;

    public J3(J8 j8, Format format) {
        this.A01 = j8;
        this.A00 = format;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A01.A01.ACU(this.A00);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
