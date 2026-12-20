package com.facebook.ads.redexgen.X;

import android.os.Handler;
import android.view.Surface;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.exoplayer2.Format;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class J8 {

    @Nullable
    public final Handler A00;

    @Nullable
    public final J9 A01;

    public J8(@Nullable Handler handler, @Nullable J9 j9) {
        this.A00 = j9 != null ? (Handler) I6.A01(handler) : null;
        this.A01 = j9;
    }

    public final void A01(int i, int i2, int i3, float f) {
        if (this.A01 != null) {
            this.A00.post(new J5(this, i, i2, i3, f));
        }
    }

    public final void A02(int i, long j) {
        if (this.A01 != null) {
            this.A00.post(new J4(this, i, j));
        }
    }

    public final void A03(Surface surface) {
        if (this.A01 != null) {
            this.A00.post(new J6(this, surface));
        }
    }

    public final void A04(Format format) {
        if (this.A01 != null) {
            this.A00.post(new J3(this, format));
        }
    }

    public final void A05(C0495Bj c0495Bj) {
        if (this.A01 != null) {
            this.A00.post(new J7(this, c0495Bj));
        }
    }

    public final void A06(C0495Bj c0495Bj) {
        if (this.A01 != null) {
            this.A00.post(new J1(this, c0495Bj));
        }
    }

    public final void A07(String str, long j, long j2) {
        if (this.A01 != null) {
            this.A00.post(new J2(this, str, j, j2));
        }
    }
}
