package com.facebook.ads.redexgen.X;

import com.facebook.ads.internal.exoplayer2.Format;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class BB implements Runnable {
    public final /* synthetic */ Format A00;
    public final /* synthetic */ BF A01;

    public BB(BF bf, Format format) {
        this.A01 = bf;
        this.A00 = format;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A01.A01.A9v(this.A00);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
