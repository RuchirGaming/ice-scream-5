package com.yandex.metrica.impl.ob;

import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1631l {
    public static final long a = TimeUnit.SECONDS.toMillis(10);
    private long b;
    private final C1441dy c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l$a */
    public static class a {
        private boolean a;
        private final b b;
        private final C1631l c;

        public a(Runnable runnable) {
            this(runnable, Ba.g().a());
        }

        a(Runnable runnable, C1631l c1631l) {
            this.a = false;
            this.b = new C1604k(this, runnable);
            this.c = c1631l;
        }

        public void a(long j, Gy gy) {
            if (this.a) {
                return;
            }
            this.c.a(j, gy, this.b);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.l$b */
    public interface b {
        void a();
    }

    public C1631l() {
        this(new C1441dy());
    }

    public void a() {
        this.b = this.c.a();
    }

    C1631l(C1441dy c1441dy) {
        this.c = c1441dy;
    }

    public void a(long j, Gy gy, b bVar) {
        gy.a(new RunnableC1577j(this, bVar), Math.max(j - (this.c.a() - this.b), 0L));
    }
}
