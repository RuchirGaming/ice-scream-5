package com.yandex.mobile.ads.mediation.nativeads;

import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class f {
    private final WeakHashMap<com.yandex.mobile.ads.nativeads.s, Object> a = new WeakHashMap<>();

    f() {
    }

    final void a(com.yandex.mobile.ads.nativeads.s sVar) {
        this.a.put(sVar, null);
    }

    public final void a() {
        Iterator<com.yandex.mobile.ads.nativeads.s> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public final void b() {
        Iterator<com.yandex.mobile.ads.nativeads.s> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public final void c() {
        Iterator<com.yandex.mobile.ads.nativeads.s> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    public final void d() {
        Iterator<com.yandex.mobile.ads.nativeads.s> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    public final void e() {
        Iterator<com.yandex.mobile.ads.nativeads.s> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            it.next().e();
        }
    }
}
