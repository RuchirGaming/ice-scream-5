package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class QK implements Runnable {
    public final /* synthetic */ QN A00;

    public QK(QN qn) {
        this.A00 = qn;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            this.A00.A08();
            this.A00.A05.removeCallbacks(this);
            this.A00.A05.postDelayed(this, 250L);
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
