package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Is {
    private final Ls a;
    private final com.yandex.metrica.j b;

    public Is() {
        this(new Ls(), C1490ft.a());
    }

    public void a(C1831sq.a.b bVar) {
        this.b.a("provided_request_result", this.a.a(bVar));
    }

    public void b(C1831sq.a.C0198a c0198a) {
        this.b.a("provided_request_send", this.a.a(c0198a));
    }

    Is(Ls ls, com.yandex.metrica.j jVar) {
        this.a = ls;
        this.b = jVar;
    }

    public void a(C1831sq.a.C0198a c0198a) {
        this.b.a("provided_request_schedule", this.a.a(c0198a));
    }
}
