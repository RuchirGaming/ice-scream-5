package com.facebook.ads.redexgen.X;

import android.os.Handler;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.Format;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class BF {

    @Nullable
    public final Handler A00;

    @Nullable
    public final BG A01;

    public BF(@Nullable Handler handler, @Nullable BG bg) {
        this.A00 = bg != null ? (Handler) I6.A01(handler) : null;
        this.A01 = bg;
    }

    public final void A01(int i) {
        if (this.A01 != null) {
            this.A00.post(new BE(this, i));
        }
    }

    public final void A02(int i, long j, long j2) {
        if (this.A01 != null) {
            this.A00.post(new BC(this, i, j, j2));
        }
    }

    public final void A03(Format format) {
        if (this.A01 != null) {
            this.A00.post(new BB(this, format));
        }
    }

    public final void A04(C0495Bj c0495Bj) {
        if (this.A01 != null) {
            this.A00.post(new BD(this, c0495Bj));
        }
    }

    public final void A05(C0495Bj c0495Bj) {
        if (this.A01 != null) {
            this.A00.post(new B9(this, c0495Bj));
        }
    }

    public final void A06(String str, long j, long j2) {
        if (this.A01 != null) {
            this.A00.post(new BA(this, str, j, j2));
        }
    }
}
