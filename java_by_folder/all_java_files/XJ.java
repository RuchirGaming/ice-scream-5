package com.facebook.ads.redexgen.X;

import android.annotation.SuppressLint;
import androidx.annotation.Nullable;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@SuppressLint({"DeprecatedMethod"})
public final class XJ implements InterfaceC04208l {
    public final C8J A00;

    public XJ(C8J c8j) {
        this.A00 = c8j;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04208l
    public final void A3P(Throwable th) {
        C8g.A0E(th);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04208l
    public final void A87(String str) {
        C0681Je.A08(this.A00, str);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04208l
    public final void A8q(String str, int i, C04228n c04228n) {
        C8g.A06(this.A00, str, i, c04228n);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04208l
    public final void A8r(String str, int i, C04228n c04228n) {
        C8g.A06(this.A00, str, i, c04228n);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04208l
    public final void A8z(long j, long j2, long j3, long j4, int i, @Nullable Exception exc) {
        C04268r.A03(this.A00, j, j2, j3, j4, i, exc);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04208l
    public final void A98(String str, int i, C04228n c04228n) {
        C8g.A07(this.A00, str, i, c04228n);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04208l
    public final void A9G(String str, int i, C04228n c04228n) {
        C8g.A08(this.A00, str, i, c04228n);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC04208l
    public final void A9M() {
        DynamicLoaderFactory.makeLoader(this.A00).getInitApi().maybeAttachCrashListener(this.A00);
    }
}
