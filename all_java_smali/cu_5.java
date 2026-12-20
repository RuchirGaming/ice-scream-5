package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cu extends cn {
    private ck ct;
    private boolean eJ = true;

    private cu() {
    }

    public static cu cp() {
        return new cu();
    }

    public void a(ck ckVar) {
        this.ct = ckVar;
    }

    public boolean cq() {
        return this.eJ;
    }

    public ck cr() {
        return this.ct;
    }

    @Override // com.my.target.cn
    public int getBannersCount() {
        return this.ct == null ? 0 : 1;
    }

    public void u(boolean z) {
        this.eJ = z;
    }
}
