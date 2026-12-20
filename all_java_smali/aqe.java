package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aqe implements aph {
    private final apq a;
    private final avo<apm> b;
    private final avu c;
    private final a d = new a(this, 0);
    private api e;

    public aqe(Context context, aim aimVar, apq apqVar, avo<apm> avoVar, avx avxVar) {
        this.a = apqVar;
        this.b = avoVar;
        this.c = new aqg(aimVar, apqVar, avxVar).a(context);
    }

    @Override // com.yandex.mobile.ads.impl.aph
    public final void a() {
        this.a.a(this.d);
        this.a.a((apm) this.b.c());
    }

    @Override // com.yandex.mobile.ads.impl.aph
    public final void b() {
        this.c.b();
        this.a.c();
        this.a.a();
    }

    @Override // com.yandex.mobile.ads.impl.aph
    public final void a(api apiVar) {
        this.e = apiVar;
    }

    private class a implements avk {
        @Override // com.yandex.mobile.ads.impl.avk
        public final void c() {
        }

        @Override // com.yandex.mobile.ads.impl.avk
        public final void d() {
        }

        private a() {
        }

        /* synthetic */ a(aqe aqeVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.avk
        public final void a() {
            aqe.this.a.b();
        }

        @Override // com.yandex.mobile.ads.impl.avk
        public final void b() {
            aqe.this.c.a();
            if (aqe.this.e != null) {
                aqe.this.e.a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.avk
        public final void e() {
            aqe.this.c.b();
            aqe.this.a.a((avk) null);
            if (aqe.this.e != null) {
                aqe.this.e.b();
            }
        }

        @Override // com.yandex.mobile.ads.impl.avk
        public final void f() {
            aqe.this.c.b();
            aqe.this.a.a((avk) null);
        }

        @Override // com.yandex.mobile.ads.impl.avk
        public final void g() {
            aqe.this.c.b();
            aqe.this.a.a((avk) null);
            aqe.this.a.a();
        }
    }
}
