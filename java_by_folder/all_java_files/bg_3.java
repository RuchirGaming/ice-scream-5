package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.vungle.warren.model.Advertisement;
import com.yandex.mobile.ads.impl.ahn;
import com.yandex.mobile.ads.impl.ajz;
import com.yandex.mobile.ads.impl.akk;
import com.yandex.mobile.ads.impl.akx;
import com.yandex.mobile.ads.impl.anh;
import com.yandex.mobile.ads.impl.aon;
import com.yandex.mobile.ads.impl.aox;
import com.yandex.mobile.ads.impl.aoy;
import com.yandex.mobile.ads.impl.cz;
import com.yandex.mobile.ads.impl.de;
import com.yandex.mobile.ads.impl.dh;
import com.yandex.mobile.ads.impl.di;
import com.yandex.mobile.ads.impl.dr;
import com.yandex.mobile.ads.impl.fc;
import com.yandex.mobile.ads.impl.hg;
import com.yandex.mobile.ads.impl.kc;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class bg {
    private final Context a;
    private final bl b;
    private final bk c;
    private final bn d;
    private final com.yandex.mobile.ads.impl.be e;
    private final com.yandex.mobile.ads.impl.am f;
    private final bs g;
    private final s h;
    private final u i;
    private final f j;
    private final akk k;
    private final hg l;
    private final com.yandex.mobile.ads.impl.aa m;
    private final br n;
    private final aoy o;
    private final aox p;
    private final dh q;
    private final di r;
    private final com.yandex.mobile.ads.impl.az s;
    private final dr t;
    private final ahn u;
    private am v;
    private final com.yandex.mobile.ads.impl.am.b w = new com.yandex.mobile.ads.impl.am.b() { // from class: com.yandex.mobile.ads.nativeads.bg.1
        @Override // com.yandex.mobile.ads.impl.am.b
        public final void a(Intent intent) {
            boolean z = !bg.this.c.a();
            intent.getAction();
            getClass();
            bg.this.e.a(intent, z);
        }
    };
    private final com.yandex.mobile.ads.impl.bg x = new com.yandex.mobile.ads.impl.bg() { // from class: com.yandex.mobile.ads.nativeads.bg.2
        @Override // com.yandex.mobile.ads.impl.bg
        public final com.yandex.mobile.ads.impl.as a(int i) {
            return bg.this.c.a(bg.this.a, i);
        }
    };

    protected abstract List<String> a();

    public bg(Context context, d dVar) {
        this.a = context;
        this.b = dVar.d();
        this.c = dVar.b();
        this.d = dVar.c();
        q qVarA = dVar.a();
        this.l = qVarA.a();
        this.m = qVarA.b();
        com.yandex.mobile.ads.b bVarA = this.l.a();
        String strD = this.d.d();
        u uVarE = dVar.e();
        this.i = uVarE;
        this.h = uVarE.b().a(context, this.l);
        com.yandex.mobile.ads.impl.w wVar = new com.yandex.mobile.ads.impl.w(new anh(this.d.d()));
        dr drVar = new dr(context, this.l);
        this.t = drVar;
        this.s = new com.yandex.mobile.ads.impl.az(this.h, drVar, wVar);
        List<com.yandex.mobile.ads.impl.bw> listB = this.d.b();
        this.s.a(this.m, listB);
        br brVar = new br();
        this.n = brVar;
        this.k = new akk(context, this.m, this.l, this.h, brVar);
        aon aonVarF = dVar.f();
        com.yandex.mobile.ads.impl.be beVarA = com.yandex.mobile.ads.impl.bf.a(this.a, this.l, this.t, this.x, fc.a(this));
        this.e = beVarA;
        aonVarF.a(beVarA);
        this.j = new f(this.k, this.e);
        this.f = com.yandex.mobile.ads.impl.am.a();
        bs bsVarA = this.i.e().a(this.e, new cz(this.a, new at(this.c), this.m, this.l, wVar, this.d.c()), new ajz(this.c, listB), this.f);
        this.g = bsVarA;
        bsVarA.a(this.s);
        this.g.a(this.m, listB);
        List<akx> listA = this.d.a();
        this.u = new ahn(listA);
        this.p = new aox(this.a, this.l, listA);
        de deVarA = this.i.a();
        this.q = new dh(this.a, deVarA, bVarA, strD);
        this.r = new di(this.a, deVarA, bVarA, strD);
        this.o = new aoy(listA);
        this.p.a(a());
    }

    final <T extends View> void a(T t, j jVar, aq<T> aqVar, g gVar) throws NativeAdException {
        ap apVarA = ap.a();
        bg bgVarA = apVarA.a(t);
        if (equals(bgVarA)) {
            return;
        }
        Context context = t.getContext();
        if (bgVarA != null) {
            bgVarA.a(context);
        }
        if (apVarA.a(this)) {
            a(context);
        }
        apVarA.a(t, this);
        am amVar = new am(t, aqVar, this.l, jVar, this.s, gVar, this.i, this.u);
        amVar.a();
        List<String> listA = this.o.a(amVar);
        if (!listA.isEmpty()) {
            this.r.a(listA);
        }
        this.v = amVar;
        this.c.a(amVar);
        bq bqVarB = this.c.b();
        if (bqVarB.b()) {
            a(amVar);
            this.b.a(amVar, this.j);
            fc.a(this);
            b();
            return;
        }
        String strA = bqVarB.a();
        this.q.a(strA);
        throw new NativeAdException(String.format("Resource for required view %s is not present", strA));
    }

    private void a(am amVar) {
        this.b.a(amVar);
    }

    final void b() {
        this.c.a();
        fc.a(this);
        this.g.a(this.a, this.w, this.v);
    }

    final void c() {
        fc.a(this);
        this.g.a(this.a, this.w);
    }

    public final void a(int i) {
        fc.a(this);
        if (i == 0) {
            b();
        } else {
            c();
        }
    }

    public void setAdEventListener(NativeAdEventListener nativeAdEventListener) {
        this.h.a(nativeAdEventListener);
    }

    public void shouldOpenLinksInApp(boolean z) {
        this.l.a(z);
    }

    void a(Context context) {
        c();
        this.h.i();
        am amVar = this.v;
        if (amVar != null) {
            a(amVar);
            this.g.a(this.v);
        }
    }

    public void setAdTapHandler(AdTapHandler adTapHandler) {
        this.n.a(adTapHandler);
    }

    final void a(kc.a aVar) {
        this.k.a(aVar);
        this.t.a(aVar);
        this.h.a(aVar);
        this.g.a(aVar);
        this.q.a(aVar);
        this.r.a(aVar);
    }

    final bk d() {
        return this.c;
    }

    final bn e() {
        return this.d;
    }

    enum a {
        CUSTOM("custom"),
        TEMPLATE(Advertisement.KEY_TEMPLATE);

        final String c;

        a(String str) {
            this.c = str;
        }
    }
}
