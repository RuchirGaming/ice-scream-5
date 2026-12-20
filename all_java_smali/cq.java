package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cq extends cn {
    private ca ev;

    private cq() {
    }

    public static cq bW() {
        return new cq();
    }

    public void a(ca caVar) {
        this.ev = caVar;
    }

    public ca bX() {
        return this.ev;
    }

    @Override // com.my.target.cn
    public int getBannersCount() {
        return this.ev == null ? 0 : 1;
    }
}
