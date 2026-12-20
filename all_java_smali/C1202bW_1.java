package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bW, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1202bW implements InterfaceC03224h {
    public final /* synthetic */ C4M A00;

    public C1202bW(C4M c4m) {
        this.A00 = c4m;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03224h
    public final View A5v(int i) {
        return this.A00.A0t(i);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03224h
    public final int A5x(View view) {
        return this.A00.A0n(view) + ((C4N) view.getLayoutParams()).rightMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03224h
    public final int A5y(View view) {
        return this.A00.A0k(view) - ((C4N) view.getLayoutParams()).leftMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03224h
    public final int A71() {
        return this.A00.A0h() - this.A00.A0f();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03224h
    public final int A72() {
        return this.A00.A0e();
    }
}
