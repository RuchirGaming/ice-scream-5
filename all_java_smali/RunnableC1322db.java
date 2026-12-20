package com.facebook.ads.redexgen.X;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.db, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class RunnableC1322db implements Runnable {
    public final /* synthetic */ int A00;
    public final /* synthetic */ C1321da A01;

    public RunnableC1322db(C1321da c1321da, int i) {
        this.A01 = c1321da;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        if (C0715Kn.A02(this)) {
            return;
        }
        try {
            if (this.A01.A01) {
                this.A01.A06(this.A01.A05.A9Y());
                this.A01.A04.postDelayed(this.A01.A09, this.A00);
            }
        } catch (Throwable th) {
            C0715Kn.A00(th, this);
        }
    }
}
