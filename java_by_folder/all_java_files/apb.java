package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class apb implements aph {
    private final apq a;
    private final aqh b;
    private final avh<apm> c;
    private api d;

    public apb(Context context, apq apqVar, avo<apm> avoVar, aim aimVar, avx avxVar, aqh aqhVar) {
        this.a = apqVar;
        this.b = aqhVar;
        this.c = new avh<>(context, new aoz(apqVar), new aqk(aimVar), avoVar, avxVar, new a(this, (byte) 0));
    }

    @Override // com.yandex.mobile.ads.impl.aph
    public final void a() {
        this.c.a();
    }

    @Override // com.yandex.mobile.ads.impl.aph
    public final void b() {
        this.c.c();
        this.a.a();
    }

    @Override // com.yandex.mobile.ads.impl.aph
    public final void a(api apiVar) {
        this.d = apiVar;
    }

    private class a implements avi<apm> {
        @Override // com.yandex.mobile.ads.impl.avi
        public final void c() {
        }

        @Override // com.yandex.mobile.ads.impl.avi
        public final void d() {
        }

        private a() {
        }

        /* synthetic */ a(apb apbVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.avi
        public final void a() {
            apb.this.c.b();
        }

        @Override // com.yandex.mobile.ads.impl.avi
        public final void b() {
            apb.this.b.a();
            if (apb.this.d != null) {
                apb.this.d.a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.avi
        public final void e() {
            apb.this.b.b();
            if (apb.this.d != null) {
                apb.this.d.b();
            }
        }

        @Override // com.yandex.mobile.ads.impl.avi
        public final void f() {
            apb.this.a.a();
        }
    }
}
