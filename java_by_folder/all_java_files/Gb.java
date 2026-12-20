package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.yandex.metrica.CounterConfiguration;
import com.yandex.metrica.MetricaService;
import java.io.File;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Gb implements InterfaceC1606kb {
    private C1411cu a;
    private final Context b;
    private final MetricaService.c c;
    private final RunnableC1990yt.a d;
    private RunnableC1990yt e;
    private Sa f;
    private C1841ta g;
    private C1872uf h;
    private final Bf i;
    private final Lb j;
    private Nn k;
    private Mj l;
    private Ec m;
    private final C1945xa n;
    private Di o;

    public Gb(Context context, MetricaService.c cVar) {
        this(context, cVar, new Bf(context));
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void onCreate() {
        this.l = Ba.g().r();
        this.n.a(this.b);
        Ba.g().u();
        C1361ay.b().d();
        this.k = new Nn(C1618kn.a(this.b), Ba.g().t(), Cd.a(this.b), this.l);
        a();
        C1742pe.a().a(this, Ae.class, C1871ue.a(new C1972yb(this)).a(new C1946xb(this)).a());
        this.a = (C1411cu) InterfaceC1509gl.a.a(C1411cu.class).a(this.b).read();
        Ba.g().q().a(this.b, this.a);
        this.f = new Sa(this.l, this.a.F);
        b();
        this.m = new Ec(this.b, this.h);
        Context context = this.b;
        Di di = new Di(context, this.g.a(context), new C1998zb(this));
        this.o = di;
        di.a();
        C1490ft.b(this.b);
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void onDestroy() {
        this.o.b();
        this.i.destroy();
        Cd.d();
        C1742pe.a().a(this);
        Ba.g().v();
    }

    private Gb(Context context, MetricaService.c cVar, Bf bf) {
        this(context, cVar, bf, new C1872uf(context, bf), new Lb(), new RunnableC1990yt.a(), new C1841ta(), new C1945xa());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        RunnableC1990yt runnableC1990yt = this.e;
        if (runnableC1990yt != null) {
            runnableC1990yt.d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        RunnableC1990yt runnableC1990yt = this.e;
        if (runnableC1990yt != null) {
            runnableC1990yt.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f() {
        Nn nn = this.k;
        if (nn != null) {
            nn.a(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        Nn nn = this.k;
        if (nn != null) {
            nn.b(this);
        }
    }

    private void h() {
        Ba.g().p().b().execute(new Fb(this, new Ah(this.b)));
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void c(Intent intent) {
        this.j.c(intent);
        if (intent != null) {
            String action = intent.getAction();
            Uri data = intent.getData();
            String encodedAuthority = data == null ? null : data.getEncodedAuthority();
            if ("com.yandex.metrica.IMetricaService".equals(action)) {
                a(data, encodedAuthority);
            }
        }
    }

    Gb(Context context, MetricaService.c cVar, Bf bf, C1872uf c1872uf, Lb lb, RunnableC1990yt.a aVar, C1841ta c1841ta, C1945xa c1945xa) {
        this.b = context;
        this.c = cVar;
        this.h = c1872uf;
        this.i = bf;
        this.j = lb;
        this.d = aVar;
        this.g = c1841ta;
        this.n = c1945xa;
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void b(Intent intent) {
        this.j.b(intent);
    }

    private void a() {
        this.j.b(new Ab(this));
        this.j.c(new Bb(this));
        this.j.d(new Cb(this));
        this.j.e(new Db(this));
        this.j.a(new Eb(this));
    }

    private boolean e(Intent intent) {
        return intent == null || intent.getData() == null;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1606kb
    public void b(Bundle bundle) {
        Integer numA = a(bundle);
        if (numA != null) {
            Ba.g().b().b(numA.intValue());
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1606kb
    public void d(Bundle bundle) {
        bundle.setClassLoader(CounterConfiguration.class.getClassLoader());
        this.f.a();
        this.m.a(W.b(bundle), bundle);
    }

    private void b() {
        C1411cu c1411cu = this.a;
        if (c1411cu != null) {
            a(c1411cu);
        }
        b(this.a);
    }

    private void d(Intent intent) {
        if (e(intent)) {
            return;
        }
        Bundle extras = intent.getExtras();
        Ce ce = new Ce(extras);
        if (Ce.a(ce, this.b)) {
            return;
        }
        W wB = W.b(extras);
        if (wB.p() || wB.q()) {
            return;
        }
        try {
            this.m.a(C1846tf.a(ce), wB, new Ge(ce));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(C1411cu c1411cu) {
        this.a = c1411cu;
        h();
        b(c1411cu);
        this.f.a(this.a.F);
    }

    private void b(Intent intent, int i) {
        if (intent != null) {
            intent.getExtras().setClassLoader(CounterConfiguration.class.getClassLoader());
            d(intent);
        }
        this.c.a(i);
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void a(Intent intent, int i) {
        b(intent, i);
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void a(Intent intent, int i, int i2) {
        b(intent, i2);
    }

    @Override // com.yandex.metrica.impl.ob.Mb
    public void a(Intent intent) {
        this.j.a(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(C1411cu c1411cu) {
        Nn nn = this.k;
        if (nn != null) {
            nn.a(c1411cu);
        }
    }

    void a(Uri uri, String str) {
        if (uri != null && uri.getPath().equals("/client")) {
            int i = Integer.parseInt(uri.getQueryParameter("pid"));
            this.h.a(str, i, uri.getQueryParameter("psid"));
            Ba.g().b().a(i);
        }
        if (this.h.a() <= 0) {
            d();
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1606kb
    public void c(Bundle bundle) {
        Integer numA = a(bundle);
        if (numA != null) {
            Ba.g().b().c(numA.intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        if (this.a != null) {
            Ba.g().m().a(this.a);
        }
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1606kb
    @Deprecated
    public void a(String str, int i, String str2, Bundle bundle) {
        bundle.setClassLoader(CounterConfiguration.class.getClassLoader());
        this.m.a(new W(str2, str, i), bundle);
    }

    private Integer a(Bundle bundle) {
        bundle.setClassLoader(Ee.class.getClassLoader());
        Ee eeA = Ee.a(bundle);
        if (eeA == null) {
            return null;
        }
        return eeA.g();
    }

    public void a(File file) {
        this.m.a(file);
    }

    void a(C1411cu c1411cu) {
        Pt pt = c1411cu.t;
        if (pt == null) {
            C1742pe.a().a(C2001ze.class);
        } else {
            C1742pe.a().b(new C2001ze(pt));
        }
    }
}
