package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.64, reason: invalid class name */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public final class AnonymousClass64 {
    public final List<AnonymousClass63> A00 = new ArrayList();

    public final void A00(AnonymousClass63 anonymousClass63) {
        this.A00.add(anonymousClass63);
    }

    public final void A01(EnumC03776l enumC03776l) {
        Iterator<AnonymousClass63> it = this.A00.iterator();
        while (it.hasNext()) {
            it.next().AF9(enumC03776l);
        }
    }
}
