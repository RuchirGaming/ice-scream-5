package com.facebook.ads.redexgen.X;

import android.content.Context;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ud, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class C0959Ud implements HQ {
    public final Context A00;
    public final HQ A01;
    public final InterfaceC0639Hm<? super HR> A02;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Hm != com.facebook.ads.internal.exoplayer2.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.upstream.DataSource> */
    public C0959Ud(Context context, InterfaceC0639Hm<? super HR> interfaceC0639Hm, HQ hq) {
        this.A00 = context.getApplicationContext();
        this.A02 = interfaceC0639Hm;
        this.A01 = hq;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Hm != com.facebook.ads.internal.exoplayer2.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.upstream.DataSource> */
    public C0959Ud(Context context, String str, InterfaceC0639Hm<? super HR> interfaceC0639Hm) {
        this(context, interfaceC0639Hm, new C2G(str, interfaceC0639Hm));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.X.HQ
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C0960Ue A4C() {
        return new C0960Ue(this.A00, this.A02, this.A01.A4C());
    }
}
