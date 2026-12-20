package com.facebook.ads.redexgen.X;

import android.view.View;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.4j, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C03244j {
    public C03214g A00 = new C03214g();
    public final InterfaceC03224h A01;

    public C03244j(InterfaceC03224h interfaceC03224h) {
        this.A01 = interfaceC03224h;
    }

    public final View A00(int end, int next, int i, int i2) {
        int childStart = this.A01.A72();
        int iA71 = this.A01.A71();
        int i3 = next > end ? 1 : -1;
        View view = null;
        while (end != next) {
            View viewA5v = this.A01.A5v(end);
            this.A00.A03(childStart, iA71, this.A01.A5y(viewA5v), this.A01.A5x(viewA5v));
            if (i != 0) {
                this.A00.A01();
                this.A00.A02(i);
                if (this.A00.A04()) {
                    return viewA5v;
                }
            }
            if (i2 != 0) {
                this.A00.A01();
                this.A00.A02(i2);
                if (this.A00.A04()) {
                    view = viewA5v;
                }
            }
            end += i3;
        }
        return view;
    }
}
