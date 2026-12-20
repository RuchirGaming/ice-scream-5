package com.yandex.mobile.ads.impl;

import android.view.TextureView;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class apx implements apq {
    private final lu a;
    private final aqa b;
    private final aqj c;
    private avq d;
    private a e;
    private avk f;
    private boolean g;

    public apx(lu luVar, aqa aqaVar, aqj aqjVar) {
        this.a = luVar;
        this.b = aqaVar;
        this.c = aqjVar;
        a aVar = new a(this, (byte) 0);
        this.e = aVar;
        this.a.a(aVar);
    }

    @Override // com.yandex.mobile.ads.impl.apq
    public final void a(TextureView textureView) {
        if (this.g) {
            return;
        }
        this.a.a(textureView);
    }

    @Override // com.yandex.mobile.ads.impl.apq
    public final void a() {
        if (this.g) {
            return;
        }
        i();
        this.a.a((TextureView) null);
        this.a.b(this.e);
        this.a.c();
        this.g = true;
    }

    @Override // com.yandex.mobile.ads.impl.apq
    public final void a(float f) {
        if (this.g) {
            i();
        } else {
            this.a.a(f);
        }
    }

    @Override // com.yandex.mobile.ads.impl.apq
    public final void a(apm apmVar) {
        this.d = apmVar;
        if (this.g) {
            i();
            return;
        }
        tk tkVarA = this.b.a(apmVar);
        this.a.a(false);
        this.a.a(tkVarA);
    }

    @Override // com.yandex.mobile.ads.impl.apq
    public final void b() {
        if (this.g) {
            i();
        } else {
            this.a.a(true);
        }
    }

    @Override // com.yandex.mobile.ads.impl.apq
    public final void c() {
        if (this.g) {
            i();
        } else {
            this.a.a(false);
        }
    }

    @Override // com.yandex.mobile.ads.impl.apq
    public final void d() {
        if (this.g) {
            i();
        } else {
            this.a.a(true);
        }
    }

    @Override // com.yandex.mobile.ads.impl.apq
    public final long e() {
        return this.a.g();
    }

    @Override // com.yandex.mobile.ads.impl.apq
    public final long f() {
        return this.a.j();
    }

    @Override // com.yandex.mobile.ads.impl.apq
    public final boolean g() {
        return this.a.a();
    }

    public final boolean h() {
        return this.g;
    }

    @Override // com.yandex.mobile.ads.impl.apq
    public final void a(avk avkVar) {
        this.f = avkVar;
    }

    private void i() {
        avk avkVar = this.f;
        if (avkVar == null || this.d == null) {
            return;
        }
        avkVar.g();
    }

    private class a implements ln.a {
        private boolean b;
        private int c;

        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void a(lv lvVar) {
            ln.a.CC.$default$a(this, lvVar);
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void a(boolean z) {
            ln.a.CC.$default$a(this, z);
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void c() {
            ln.a.CC.$default$c(this);
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void d() {
            ln.a.CC.$default$d(this);
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void e() {
            ln.a.CC.$default$e(this);
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void f() {
            ln.a.CC.$default$f(this);
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public /* synthetic */ void g() {
            ln.a.CC.$default$g(this);
        }

        private a() {
        }

        /* synthetic */ a(apx apxVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public final void b(int i) {
            if (this.c != i) {
                this.c = i;
                if (i == 3) {
                    if (apx.this.f == null || apx.this.d == null) {
                        return;
                    }
                    apx.this.f.a();
                    return;
                }
                if (i == 4) {
                    this.b = false;
                    if (apx.this.f == null || apx.this.d == null) {
                        return;
                    }
                    apx.this.f.e();
                }
            }
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public final void a(kz kzVar) {
            this.b = false;
            apx.this.c.a(kzVar != null ? kzVar.getMessage() : null);
            if (apx.this.f == null || apx.this.d == null) {
                return;
            }
            apx.this.f.g();
        }

        @Override // com.yandex.mobile.ads.impl.ln.a
        public final void b(boolean z) {
            if (z) {
                if (apx.this.f != null && apx.this.d != null) {
                    if (this.b) {
                        apx.this.f.d();
                    } else {
                        apx.this.f.b();
                    }
                }
                this.b = true;
                return;
            }
            if (apx.this.f == null || apx.this.d == null) {
                return;
            }
            apx.this.f.c();
        }
    }
}
