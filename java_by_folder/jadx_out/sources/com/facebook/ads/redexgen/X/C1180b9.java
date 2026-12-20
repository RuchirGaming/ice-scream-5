package com.facebook.ads.redexgen.X;

import com.facebook.ads.MediaViewListener;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.b9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class C1180b9 implements InterfaceC0753Mc {
    public final /* synthetic */ MediaViewListener A00;
    public final /* synthetic */ C1179b8 A01;

    public C1180b9(C1179b8 c1179b8, MediaViewListener mediaViewListener) {
        this.A01 = c1179b8;
        this.A00 = mediaViewListener;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0753Mc
    public final void AA9() {
        this.A00.onComplete(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0753Mc
    public final void AAT() {
        this.A00.onEnterFullscreen(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0753Mc
    public final void AAZ() {
        this.A00.onExitFullscreen(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0753Mc
    public final void AAd() {
        this.A00.onFullscreenBackground(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0753Mc
    public final void AAe() {
        this.A00.onFullscreenForeground(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0753Mc
    public final void ABW() {
        this.A00.onPlay(this.A01.A03);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0753Mc
    public final void ACc() {
        this.A00.onVolumeChange(this.A01.A03, this.A01.A05.getVolume());
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC0753Mc
    public final void onPause() {
        this.A00.onPause(this.A01.A03);
    }
}
