package com.yandex.metrica.impl.ob;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Fa {
    private final Gy a;
    private final Ga b;
    private final b c;
    private final Runnable d = new Da(this);
    private final Runnable e = new Ea(this);

    public static class a {
        public Fa a(Gy gy, Ga ga, b bVar) {
            return new Fa(gy, ga, bVar);
        }
    }

    public interface b {
        boolean a();
    }

    public Fa(Gy gy, Ga ga, b bVar) {
        this.a = gy;
        this.b = ga;
        this.c = bVar;
    }

    public void d() {
        this.a.a(this.d);
        this.a.a(this.e);
    }

    public void a() {
        this.a.a(this.d);
        this.a.a(this.d, 90L, TimeUnit.SECONDS);
    }

    public void b() {
        this.a.execute(this.e);
    }

    public void c() {
        a();
    }
}
