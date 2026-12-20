package com.yandex.metrica.impl.ob;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Es {
    private final Tj<Cs> a;
    private final Ds b;
    private final Ja c;

    public Es(Tj<Cs> tj) {
        this(tj, new Ds(), C1490ft.a());
    }

    public void a() {
        Ja ja = this.c;
        Ds ds = this.b;
        ja.reportEvent("sdk_list", ds.a(ds.b(this.a.read().a)).toString());
    }

    public Es(Tj<Cs> tj, Ds ds, Ja ja) {
        this.a = tj;
        this.b = ds;
        this.c = ja;
    }
}
