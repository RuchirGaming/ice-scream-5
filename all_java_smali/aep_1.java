package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aep implements aeg, aeh, aez {
    private final aeo a;
    private final aex b;
    private final afm c;
    private final com.yandex.mobile.ads.instream.f d;
    private final a e = new a(this, 0);
    private aei f;
    private aef g;
    private boolean h;

    @Override // com.yandex.mobile.ads.impl.aeg
    public final void a() {
    }

    @Override // com.yandex.mobile.ads.impl.aeg
    public final void c() {
    }

    static /* synthetic */ boolean d(aep aepVar) {
        aepVar.h = false;
        return false;
    }

    public aep(Context context, com.yandex.mobile.ads.instream.model.a aVar, afk afkVar, com.yandex.mobile.ads.instream.a aVar2, acf acfVar, com.yandex.mobile.ads.instream.view.b bVar, com.yandex.mobile.ads.instream.h hVar, com.yandex.mobile.ads.instream.f fVar) {
        this.c = hVar.f();
        this.d = fVar;
        this.a = new aeo(context, afkVar, aVar2, acfVar, bVar);
        this.b = new aey(hVar, afkVar).a(aVar, this);
    }

    @Override // com.yandex.mobile.ads.impl.aeh
    public final void f() {
        this.h = false;
        aei aeiVar = this.f;
        if (aeiVar != null) {
            aeiVar.a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.aeh
    public final void g() {
        this.h = false;
        this.d.a(this.e);
        this.d.e();
    }

    @Override // com.yandex.mobile.ads.impl.aeh
    public final void h() {
        this.b.b();
        aef aefVar = this.g;
        if (aefVar != null) {
            aefVar.d();
        }
    }

    @Override // com.yandex.mobile.ads.impl.aeh
    public final void i() {
        this.b.b();
        aef aefVar = this.g;
        if (aefVar != null) {
            aefVar.e();
        }
    }

    @Override // com.yandex.mobile.ads.impl.aeh
    public final void j() {
        this.h = true;
        if (afl.STOPPED.equals(this.c.a())) {
            this.d.e();
        }
    }

    @Override // com.yandex.mobile.ads.impl.aeh
    public final void a(aei aeiVar) {
        this.f = aeiVar;
    }

    @Override // com.yandex.mobile.ads.impl.aez
    public final void a(com.yandex.mobile.ads.instream.model.b bVar) {
        k();
        aef aefVarA = this.a.a(bVar);
        this.g = aefVarA;
        aefVarA.a(this);
        this.g.a();
    }

    @Override // com.yandex.mobile.ads.impl.aez
    public final void b(com.yandex.mobile.ads.instream.model.b bVar) {
        k();
        aef aefVarA = this.a.a(bVar);
        this.g = aefVarA;
        aefVarA.a(this);
        this.g.b();
    }

    @Override // com.yandex.mobile.ads.impl.aeg
    public final void b() {
        this.d.d();
    }

    @Override // com.yandex.mobile.ads.impl.aeg
    public final void d() {
        this.g = null;
        if (afl.STOPPED.equals(this.c.a())) {
            this.d.e();
        }
    }

    @Override // com.yandex.mobile.ads.impl.aeg
    public final void e() {
        this.g = null;
        if (afl.STOPPED.equals(this.c.a())) {
            this.d.e();
        }
    }

    private void k() {
        aef aefVar = this.g;
        if (aefVar != null) {
            aefVar.a((aeg) null);
        }
    }

    private class a implements com.yandex.mobile.ads.instream.g {
        private a() {
        }

        /* synthetic */ a(aep aepVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.instream.g
        public final void c() {
            aep.this.b.b();
        }

        @Override // com.yandex.mobile.ads.instream.g
        public final void d() {
            aep.this.b.b();
            if (aep.this.g != null) {
                aep.this.g.d();
            }
        }

        @Override // com.yandex.mobile.ads.instream.g
        public final void b() {
            aep.this.b.a();
            if (aep.this.h && aep.this.g != null) {
                aep.this.g.f();
            }
            aep.d(aep.this);
        }

        @Override // com.yandex.mobile.ads.instream.g
        public final void a() {
            aep.this.b.b();
            aep.this.d.a(null);
            if (aep.this.f != null) {
                aep.this.f.b();
            }
        }

        @Override // com.yandex.mobile.ads.instream.g
        public final void e() {
            aep.this.b.b();
            aep.this.d.a(null);
            if (aep.this.g != null) {
                aep.this.g.d();
            }
            if (aep.this.f != null) {
                aep.this.f.c();
            }
        }
    }
}
