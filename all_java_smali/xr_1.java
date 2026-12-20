package com.yandex.mobile.ads.impl;

import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class xr implements xg {
    private final long a;
    private final TreeSet<xk> b = new TreeSet<>(new Comparator() { // from class: com.yandex.mobile.ads.impl.-$$Lambda$xr$toMFB28pJpF3HAF9dw29Z5cx-Wc
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return xr.a((xk) obj, (xk) obj2);
        }
    });
    private long c;

    public xr(long j) {
        this.a = j;
    }

    @Override // com.yandex.mobile.ads.impl.xg
    public final void a(xb xbVar, long j) {
        if (j != -1) {
            b(xbVar, j);
        }
    }

    @Override // com.yandex.mobile.ads.impl.xb.b
    public final void a(xb xbVar, xk xkVar) {
        this.b.add(xkVar);
        this.c += xkVar.c;
        b(xbVar, 0L);
    }

    @Override // com.yandex.mobile.ads.impl.xb.b
    public final void a(xk xkVar) {
        this.b.remove(xkVar);
        this.c -= xkVar.c;
    }

    @Override // com.yandex.mobile.ads.impl.xb.b
    public final void a(xb xbVar, xk xkVar, xk xkVar2) {
        a(xkVar);
        a(xbVar, xkVar2);
    }

    private void b(xb xbVar, long j) {
        while (this.c + j > this.a && !this.b.isEmpty()) {
            try {
                xbVar.b(this.b.first());
            } catch (xb.a unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int a(xk xkVar, xk xkVar2) {
        if (xkVar.f - xkVar2.f == 0) {
            return xkVar.compareTo(xkVar2);
        }
        return xkVar.f < xkVar2.f ? -1 : 1;
    }
}
