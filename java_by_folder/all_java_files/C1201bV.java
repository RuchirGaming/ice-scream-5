package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.bV, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1201bV implements InterfaceC03224h {
    public final /* synthetic */ C4M A00;

    public C1201bV(C4M c4m) {
        this.A00 = c4m;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03224h
    public final View A5v(int i) {
        return this.A00.A0t(i);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03224h
    public final int A5x(View view) {
        return this.A00.A0j(view) + ((C4N) view.getLayoutParams()).bottomMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03224h
    public final int A5y(View view) {
        return this.A00.A0o(view) - ((C4N) view.getLayoutParams()).topMargin;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03224h
    public final int A71() {
        return this.A00.A0X() - this.A00.A0d();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC03224h
    public final int A72() {
        return this.A00.A0g();
    }
}
