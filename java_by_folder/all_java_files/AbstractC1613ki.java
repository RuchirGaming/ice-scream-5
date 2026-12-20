package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ki, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class AbstractC1613ki {
    private final a a;
    private final com.yandex.metrica.i b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ki$a */
    public interface a {
        boolean a(Throwable th);
    }

    AbstractC1613ki(a aVar, com.yandex.metrica.i iVar) {
        this.a = aVar;
        this.b = iVar;
    }

    public void a(C1746pi c1746pi) {
        if (this.a.a(c1746pi.a())) {
            Throwable thA = c1746pi.a();
            com.yandex.metrica.i iVar = this.b;
            if (iVar == null || thA == null || (thA = iVar.a(thA)) != null) {
                b(new C1746pi(thA, c1746pi.c, c1746pi.d, c1746pi.e, c1746pi.f));
            }
        }
    }

    abstract void b(C1746pi c1746pi);
}
