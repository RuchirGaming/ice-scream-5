package com.facebook.ads.redexgen.X;

import android.view.View;
import com.facebook.infer.annotation.Nullsafe;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.dc, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/audience_network.dex */
@Nullsafe(Nullsafe.Mode.LOCAL)
public final class C1323dc {
    public final Map<View, C1330dj> A00 = new WeakHashMap();

    public final C1330dj A00(View view) {
        C1330dj c1330dj = this.A00.get(view);
        if (c1330dj == null) {
            return C1330dj.A06;
        }
        return c1330dj;
    }

    public final void A01(View view) {
        this.A00.remove(view);
    }

    public final void A02(View view, C1330dj c1330dj) {
        this.A00.put(view, c1330dj);
    }

    public final void A03(Collection<View> collection) {
        Iterator<View> it = this.A00.keySet().iterator();
        while (it.hasNext()) {
            collection.add(it.next());
        }
    }
}
