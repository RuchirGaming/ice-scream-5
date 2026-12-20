package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.va, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1893va implements InterfaceC1555id {
    private final List<c> a = new ArrayList();

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.va$a */
    public static class a {
        private boolean a;
        private long b;
        private long c;
        private long d;
        private b e;

        a() {
            this(new b());
        }

        void a(long j, TimeUnit timeUnit) {
            this.d = timeUnit.toMillis(j);
        }

        boolean b() {
            if (this.a) {
                return true;
            }
            return this.e.a(this.c, this.b, this.d);
        }

        public a(b bVar) {
            this.e = bVar;
            this.a = false;
            this.d = Long.MAX_VALUE;
        }

        void a() {
            this.a = true;
        }

        void a(C1411cu c1411cu) {
            if (c1411cu != null) {
                this.b = TimeUnit.SECONDS.toMillis(c1411cu.I);
                this.c = TimeUnit.SECONDS.toMillis(c1411cu.J);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.va$b */
    public static class b {
        public boolean a(long j, long j2, long j3) {
            return j2 - j >= j3;
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.va$c */
    public static class c implements InterfaceC1555id {
        private a a;
        private final C1631l.a b;
        private final Gy c;

        public void a(C1411cu c1411cu) {
            this.a.a(c1411cu);
        }

        private c(Gy gy, C1631l.a aVar, a aVar2) {
            this.b = aVar;
            this.a = aVar2;
            this.c = gy;
        }

        public void a(long j) {
            this.a.a(j, TimeUnit.SECONDS);
        }

        public boolean a(int i) {
            if (!this.a.b()) {
                return false;
            }
            this.b.a(TimeUnit.SECONDS.toMillis(i), this.c);
            this.a.a();
            return true;
        }
    }

    public c a(Runnable runnable, Gy gy) {
        return a(gy, new C1631l.a(runnable), new a());
    }

    c a(Gy gy, C1631l.a aVar, a aVar2) {
        c cVar = new c(gy, aVar, aVar2);
        this.a.add(cVar);
        return cVar;
    }

    public void a(C1411cu c1411cu) {
        Iterator<c> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a(c1411cu);
        }
    }
}
