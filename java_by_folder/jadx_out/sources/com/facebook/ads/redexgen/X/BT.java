package com.facebook.ads.redexgen.X;

import android.media.AudioTrack;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class BT extends Thread {
    public final /* synthetic */ AudioTrack A00;
    public final /* synthetic */ C1011Wg A01;

    public BT(C1011Wg c1011Wg, AudioTrack audioTrack) {
        this.A01 = c1011Wg;
        this.A00 = audioTrack;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.release();
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
