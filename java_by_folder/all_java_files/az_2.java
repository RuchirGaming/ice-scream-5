package com.yandex.mobile.ads.impl;

import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class az implements abl, ba {
    private final a a;
    private final bb b;
    private List<bw> c;
    private aa d;
    private final w e;

    public interface a {
        void g();

        void h();
    }

    public az(a aVar, dr drVar, w wVar) {
        this.a = aVar;
        this.e = wVar;
        this.b = new bb(drVar);
    }

    public final void a(aa aaVar, List<bw> list) {
        this.d = aaVar;
        this.c = list;
        this.b.a();
    }

    @Override // com.yandex.mobile.ads.impl.ba
    public final void a() {
        if (d()) {
            this.e.a();
            aa aaVar = this.d;
            if (aaVar != null && aaVar.E()) {
                this.a.h();
            }
            this.a.g();
        }
    }

    @Override // com.yandex.mobile.ads.impl.abl
    public final void b() {
        if (d()) {
            return;
        }
        this.b.b();
    }

    @Override // com.yandex.mobile.ads.impl.abl
    public final void c() {
        if (d()) {
            return;
        }
        this.e.a();
        this.b.c();
        aa aaVar = this.d;
        if (aaVar != null && aaVar.E()) {
            this.a.h();
        }
        this.a.g();
    }

    private boolean d() {
        List<bw> list = this.c;
        return (list == null || list.isEmpty()) ? false : true;
    }
}
