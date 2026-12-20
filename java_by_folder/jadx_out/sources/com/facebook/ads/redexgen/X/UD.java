package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class UD implements InterfaceC1333dm<JJ, JO> {
    public UA A00;

    public UD(UA ua) {
        this.A00 = ua;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.dj != com.instagram.common.viewpoint.core.ViewpointData<com.facebook.ads.internal.impressionsecondchannel.model.Impression, com.facebook.ads.internal.impressionsecondchannel.state.ImpressionState> */
    @Override // com.facebook.ads.redexgen.X.InterfaceC1333dm
    public final void A5F(C1330dj<JJ, JO> c1330dj, InterfaceC1319dY interfaceC1319dY) {
        int i = JH.A00[interfaceC1319dY.A7g(c1330dj).ordinal()];
        if (i != 1 && i != 2) {
            return;
        }
        this.A00.A02(c1330dj, interfaceC1319dY);
    }
}
