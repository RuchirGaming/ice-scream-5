package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class UF implements IJ {
    public final Handler A00;

    public UF(Handler handler) {
        this.A00 = handler;
    }

    @Override // com.facebook.ads.redexgen.X.IJ
    public final Looper A6q() {
        return this.A00.getLooper();
    }

    @Override // com.facebook.ads.redexgen.X.IJ
    public final Message A9Z(int i, int i2, int i3) {
        return this.A00.obtainMessage(i, i2, i3);
    }

    @Override // com.facebook.ads.redexgen.X.IJ
    public final Message A9a(int i, int i2, int i3, Object obj) {
        return this.A00.obtainMessage(i, i2, i3, obj);
    }

    @Override // com.facebook.ads.redexgen.X.IJ
    public final Message A9b(int i, Object obj) {
        return this.A00.obtainMessage(i, obj);
    }

    @Override // com.facebook.ads.redexgen.X.IJ
    public final void ADc(int i) {
        this.A00.removeMessages(i);
    }

    @Override // com.facebook.ads.redexgen.X.IJ
    public final boolean AEF(int i) {
        return this.A00.sendEmptyMessage(i);
    }

    @Override // com.facebook.ads.redexgen.X.IJ
    public final boolean AEG(int i, long j) {
        return this.A00.sendEmptyMessageAtTime(i, j);
    }
}
