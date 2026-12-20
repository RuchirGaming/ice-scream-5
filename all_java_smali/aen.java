package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aen implements aeh {
    private final aef a;
    private aei b;

    public aen(Context context, com.yandex.mobile.ads.instream.model.b bVar, com.yandex.mobile.ads.instream.a aVar, acf acfVar, com.yandex.mobile.ads.instream.view.b bVar2, afk afkVar) {
        a aVar2 = new a(this, (byte) 0);
        aef aefVar = new aef(context, bVar, aVar, acfVar, bVar2, afkVar);
        this.a = aefVar;
        aefVar.a(aVar2);
    }

    @Override // com.yandex.mobile.ads.impl.aeh
    public final void f() {
        this.a.a();
    }

    @Override // com.yandex.mobile.ads.impl.aeh
    public final void g() {
        this.a.b();
    }

    @Override // com.yandex.mobile.ads.impl.aeh
    public final void h() {
        this.a.d();
    }

    @Override // com.yandex.mobile.ads.impl.aeh
    public final void i() {
        this.a.e();
    }

    @Override // com.yandex.mobile.ads.impl.aeh
    public final void j() {
        this.a.f();
    }

    @Override // com.yandex.mobile.ads.impl.aeh
    public final void a(aei aeiVar) {
        this.b = aeiVar;
    }

    private class a implements aeg {
        @Override // com.yandex.mobile.ads.impl.aeg
        public final void b() {
        }

        @Override // com.yandex.mobile.ads.impl.aeg
        public final void c() {
        }

        private a() {
        }

        /* synthetic */ a(aen aenVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.aeg
        public final void a() {
            if (aen.this.b != null) {
                aen.this.b.a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.aeg
        public final void d() {
            if (aen.this.b != null) {
                aen.this.b.b();
            }
        }

        @Override // com.yandex.mobile.ads.impl.aeg
        public final void e() {
            if (aen.this.b != null) {
                aen.this.b.c();
            }
        }
    }
}
