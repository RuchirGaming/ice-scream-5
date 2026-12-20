package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Handler;
import java.util.Arrays;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Jd {
    private final Context a;
    private final Handler b;
    private final M c;
    private final C1698nm d;
    private final Gy e;
    private volatile Nb f;
    private AbstractC1613ki g;

    Jd(Context context, Ey ey) {
        this(context.getApplicationContext(), ey.b());
    }

    private void d() {
        Ua.b();
        this.e.execute(new Rx.a(this.a));
    }

    public synchronized void a(com.yandex.metrica.u uVar, Ka ka) {
        if (((Boolean) C1549hy.a((boolean) uVar.crashReporting, true)).booleanValue() && this.f == null) {
            this.f = b(uVar, ka);
            Thread.setDefaultUncaughtExceptionHandler(this.f);
        }
    }

    public Gy b() {
        return this.e;
    }

    Handler c() {
        return this.b;
    }

    private Nb b(com.yandex.metrica.u uVar, Ka ka) {
        C1694ni c1694ni = new C1694ni(new C1792rd(ka, "20799a27-fa80-4b36-b2db-0f8141f24180"), new Gd(this), null);
        C1694ni c1694ni2 = new C1694ni(new C1792rd(ka, "0e5e9c33-f8c3-4568-86c5-2e4f57523f72"), new Hd(this), null);
        if (this.g == null) {
            this.g = new C1694ni(new _a(ka, uVar), new Id(this), uVar.m);
        }
        return new Nb(Thread.getDefaultUncaughtExceptionHandler(), this.a, Arrays.asList(c1694ni, c1694ni2, this.g));
    }

    private Jd(Context context, Hy hy) {
        this(context, new C1698nm(new C1698nm.a(), new C1698nm.c(), hy, "Client"), hy, new M());
    }

    Jd(Context context, C1698nm c1698nm, Hy hy, M m) {
        this.a = context;
        this.e = hy;
        Nx.a(context);
        _c.c();
        this.d = c1698nm;
        c1698nm.d(this.a);
        this.b = hy.getHandler();
        this.c = m;
        m.a();
        d();
    }

    public C1698nm a() {
        return this.d;
    }
}
