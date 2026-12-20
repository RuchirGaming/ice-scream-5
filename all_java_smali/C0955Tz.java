package com.facebook.ads.redexgen.X;

import com.facebook.ads.NativeAd;
import com.facebook.ads.internal.api.MediaViewVideoRendererApi;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Tz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C0955Tz implements InterfaceC0689Jm {
    public final /* synthetic */ MediaViewVideoRendererApi A00;
    public final /* synthetic */ C0950Tu A01;

    public C0955Tz(C0950Tu c0950Tu, MediaViewVideoRendererApi mediaViewVideoRendererApi) {
        this.A01 = c0950Tu;
        this.A00 = mediaViewVideoRendererApi;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0689Jm
    public final void AEO() {
        this.A00.setVolume(1.0f);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0689Jm
    public final void AER(NativeAd nativeAd) {
        this.A01.A0I(C0939Tj.A0J(nativeAd.getInternalNativeAd()), new C0951Tv(C0939Tj.A0J(nativeAd.getInternalNativeAd())));
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0689Jm
    public final void AF6() {
        this.A01.A0D();
    }
}
