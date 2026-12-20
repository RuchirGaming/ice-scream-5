package com.facebook.ads.redexgen.X;

import android.graphics.Rect;
import com.facebook.infer.annotation.Nullsafe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dU, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public final class C1315dU {
    public final InterfaceC1319dY A00;
    public final String A01;
    public final Collection<C1330dj> A02;
    public final Collection<C1330dj> A03;
    public final List<Rect> A04;

    public C1315dU(String str, InterfaceC1319dY interfaceC1319dY, List<Rect> list, Collection<C1330dj> collection, Collection<C1330dj> collection2) {
        this.A01 = str;
        this.A00 = interfaceC1319dY;
        this.A04 = new ArrayList(list);
        this.A02 = collection;
        this.A03 = collection2;
    }
}
