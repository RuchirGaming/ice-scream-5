package com.yandex.mobile.ads.instream;

import android.content.Context;
import com.yandex.mobile.ads.impl.aei;
import com.yandex.mobile.ads.impl.aeq;
import com.yandex.mobile.ads.impl.aer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class c {
    private final com.yandex.mobile.ads.instream.a a;
    private final h b;
    private final f c;
    private final aer d;
    private final aei e;
    private final aei f;
    private final aei g;
    private aeq h;
    private d i;
    private boolean j;

    static /* synthetic */ boolean b(c cVar) {
        cVar.j = false;
        return false;
    }

    c(Context context, com.yandex.mobile.ads.instream.b bVar, com.yandex.mobile.ads.instream.a aVar, com.yandex.mobile.ads.instream.view.b bVar2, h hVar) {
        this.a = aVar;
        this.b = hVar;
        f fVar = new f(hVar, this);
        this.c = fVar;
        this.d = new aer(context, bVar, aVar, bVar2, hVar, fVar);
        byte b2 = 0;
        this.e = new C0206c(this, b2);
        this.f = new a(this, b2);
        this.g = new b(this, b2);
    }

    public final void a(d dVar) {
        this.i = dVar;
    }

    public final void a() {
        this.b.a(this.c);
        this.c.a();
    }

    public final void b() {
        if (this.h != null) {
            d dVar = this.i;
            if (dVar != null) {
                dVar.a();
                return;
            }
            return;
        }
        aeq aeqVarA = this.d.a();
        this.h = aeqVarA;
        if (aeqVarA != null) {
            aeqVarA.a(this.e);
            this.j = false;
            this.h.d();
        } else {
            d dVar2 = this.i;
            if (dVar2 != null) {
                dVar2.a();
            }
        }
    }

    final void c() {
        aeq aeqVar = this.h;
        if (aeqVar != null) {
            aeqVar.h();
        } else {
            k();
        }
    }

    final void d() {
        this.c.b();
        aeq aeqVar = this.h;
        if (aeqVar != null) {
            aeqVar.f();
        }
    }

    final void e() {
        f();
        this.b.h();
        this.c.c();
    }

    final void f() {
        this.a.g();
        aeq aeqVar = this.h;
        if (aeqVar != null) {
            aeqVar.g();
        }
    }

    final void g() {
        aeq aeqVar = this.h;
        if (aeqVar != null) {
            aeqVar.h();
        }
    }

    final void i() {
        this.b.h();
        this.a.g();
        d dVar = this.i;
        if (dVar != null) {
            dVar.a("Video player returned error");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        aeq aeqVarB = this.d.b();
        this.h = aeqVarB;
        aeqVarB.a(this.f);
        this.h.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        this.b.h();
        this.a.g();
        d dVar = this.i;
        if (dVar != null) {
            dVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        aeq aeqVar = this.h;
        if (aeqVar != null) {
            aeqVar.e();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.instream.c$c, reason: collision with other inner class name */
    private class C0206c implements aei {
        private C0206c() {
        }

        /* synthetic */ C0206c(c cVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.aei
        public final void a() {
            boolean z = c.this.j;
            c.b(c.this);
            if (z) {
                c.this.l();
            } else if (c.this.i != null) {
                c.this.i.a();
            }
        }

        @Override // com.yandex.mobile.ads.impl.aei
        public final void b() {
            c.this.j();
        }

        @Override // com.yandex.mobile.ads.impl.aei
        public final void c() {
            c.b(c.this);
            c.this.j();
        }
    }

    private class a implements aei {
        private a() {
        }

        /* synthetic */ a(c cVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.aei
        public final void a() {
            c.this.l();
        }

        @Override // com.yandex.mobile.ads.impl.aei
        public final void b() {
            c.f(c.this);
        }

        @Override // com.yandex.mobile.ads.impl.aei
        public final void c() {
            c.this.i();
        }
    }

    private class b implements aei {
        private b() {
        }

        /* synthetic */ b(c cVar, byte b) {
            this();
        }

        @Override // com.yandex.mobile.ads.impl.aei
        public final void a() {
            c.this.l();
        }

        @Override // com.yandex.mobile.ads.impl.aei
        public final void b() {
            c.this.k();
        }

        @Override // com.yandex.mobile.ads.impl.aei
        public final void c() {
            c.this.k();
        }
    }

    final void h() {
        if (this.h != null) {
            this.c.d();
            l();
            return;
        }
        aeq aeqVarA = this.d.a();
        this.h = aeqVarA;
        if (aeqVarA != null) {
            aeqVarA.a(this.e);
            this.c.d();
            this.j = true;
            this.h.d();
            return;
        }
        j();
    }

    static /* synthetic */ void f(c cVar) {
        aeq aeqVarC = cVar.d.c();
        cVar.h = aeqVarC;
        if (aeqVarC != null) {
            aeqVarC.a(cVar.g);
            cVar.b.h();
            cVar.h.d();
            return;
        }
        cVar.k();
    }
}
