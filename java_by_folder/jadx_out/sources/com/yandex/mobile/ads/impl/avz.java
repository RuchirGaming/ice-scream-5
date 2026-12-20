package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class avz implements awc {
    private final avo a;
    private final Tracker b;
    private final List<avy> c;

    public avz(Context context, avo avoVar) {
        this.a = avoVar;
        this.b = new Tracker(context);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new avy("firstQuartile", 0.25f));
        arrayList.add(new avy("midpoint", 0.5f));
        arrayList.add(new avy("thirdQuartile", 0.75f));
        this.c = arrayList;
    }

    @Override // com.yandex.mobile.ads.impl.awc
    public final void a(long j, long j2) {
        Iterator<avy> it = this.c.iterator();
        while (it.hasNext()) {
            avy next = it.next();
            if (next.b() * j <= j2) {
                this.b.trackCreativeEvent(this.a.a(), next.a());
                it.remove();
            }
        }
    }
}
