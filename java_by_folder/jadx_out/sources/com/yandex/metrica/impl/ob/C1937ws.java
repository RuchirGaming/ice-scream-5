package com.yandex.metrica.impl.ob;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ws, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1937ws {
    private Tj<Cs> a;
    private Cs b;
    private C1441dy c;
    private Es d;
    private a e;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ws$a */
    interface a {
        void a();
    }

    public C1937ws(Tj<Cs> tj, a aVar) {
        this(tj, aVar, new C1441dy(), new Es(tj));
    }

    public void a(Cs cs) {
        this.a.a(cs);
        this.b = cs;
        this.d.a();
        this.e.a();
    }

    C1937ws(Tj<Cs> tj, a aVar, C1441dy c1441dy, Es es) {
        this.a = tj;
        this.b = tj.read();
        this.c = c1441dy;
        this.d = es;
        this.e = aVar;
    }

    public void a() {
        Cs cs = this.b;
        Cs cs2 = new Cs(cs.a, cs.b, this.c.a(), true, true);
        this.a.a(cs2);
        this.b = cs2;
        this.e.a();
    }
}
