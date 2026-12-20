package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class el implements ek, hq.a {
    private final cb gj;
    private final ek.a gk;
    private int number;

    private el(cb cbVar, ek.a aVar) {
        this.gj = cbVar;
        this.gk = aVar;
    }

    public static ek a(cb cbVar, ek.a aVar) {
        return new el(cbVar, aVar);
    }

    @Override // com.my.target.ek
    public void a(hq hqVar) {
        hqVar.setBanner(null);
        hqVar.setListener(null);
    }

    @Override // com.my.target.ek
    public void a(hq hqVar, int i) {
        this.number = i;
        this.gk.b(this.gj);
        hqVar.setBanner(this.gj);
        hqVar.setListener(this);
    }

    @Override // com.my.target.hq.a
    public void x(boolean z) {
        this.gk.a(this.gj, z, this.number);
    }
}
