package com.facebook.ads.redexgen.X;

import java.io.Serializable;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.29, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AnonymousClass29 implements Serializable {
    public AnonymousClass28 A00;
    public AnonymousClass28 A01;

    public AnonymousClass29() {
        this(0.5d, 0.5d);
    }

    public AnonymousClass29(double d) {
        this(d, 0.5d);
    }

    public AnonymousClass29(double d, double d2) {
        this.A00 = new AnonymousClass28(d);
        this.A01 = new AnonymousClass28(d2);
        A02();
    }

    public final AnonymousClass28 A00() {
        return this.A00;
    }

    public final AnonymousClass28 A01() {
        return this.A01;
    }

    public final void A02() {
        this.A00.A06();
        this.A01.A06();
    }

    public final void A03() {
        this.A00.A07();
        this.A01.A07();
    }

    public final void A04(double d, double d2) {
        this.A00.A08(d, d2);
    }

    public final void A05(double d, double d2) {
        this.A01.A08(d, d2);
    }
}
