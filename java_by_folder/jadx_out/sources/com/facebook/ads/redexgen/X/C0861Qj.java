package com.facebook.ads.redexgen.X;

import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Qj, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0861Qj {
    public C0865Qn A00;
    public Set<String> A01;
    public Set<String> A02;
    public boolean A03;
    public boolean A04 = true;

    public final C0861Qj A00(C0865Qn c0865Qn) {
        this.A00 = c0865Qn;
        return this;
    }

    public final C0861Qj A01(Set<String> pinnedCertificates) {
        this.A01 = pinnedCertificates;
        return this;
    }

    public final C0861Qj A02(Set<String> pinnedPublicKeys) {
        this.A02 = pinnedPublicKeys;
        return this;
    }

    public final C0861Qj A03(boolean z) {
        this.A04 = z;
        return this;
    }

    public final C0861Qj A04(boolean z) {
        this.A03 = z;
        return this;
    }

    public final C0862Qk A05() {
        return new C0862Qk(this.A00, this.A04, this.A02, this.A01, this.A03);
    }
}
