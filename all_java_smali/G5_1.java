package com.facebook.ads.redexgen.X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
public class G5 implements InterfaceC1334dn {
    public final List<Cdo> A00 = new ArrayList();

    @Override // com.facebook.ads.redexgen.X.InterfaceC1334dn
    public final Cdo A5V(int i) {
        return this.A00.get(i);
    }

    @Override // java.lang.Iterable
    public final Iterator<Cdo> iterator() {
        return this.A00.iterator();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1334dn
    public final int size() {
        return this.A00.size();
    }
}
