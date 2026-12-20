package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAdBase;
import com.facebook.ads.NativeAdListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Av, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0481Av implements InterfaceC0938Ti {
    public NativeAdBase A00;
    public NativeAdListener A01;

    public C0481Av(NativeAdListener nativeAdListener, NativeAdBase nativeAdBase) {
        this.A01 = nativeAdListener;
        this.A00 = nativeAdBase;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0684Jh
    public final void A9h() {
        C0714Km.A00(new C0934Te(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0684Jh
    public final void A9k() {
        C0714Km.A00(new C0935Tf(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0684Jh
    public final void AAW(K3 k3) {
        C0714Km.A00(new C0937Th(this, k3));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0684Jh
    public final void AB9() {
        C0714Km.A00(new C0933Td(this));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0938Ti
    public final void ABE() {
        C0714Km.A00(new C0936Tg(this));
    }
}
