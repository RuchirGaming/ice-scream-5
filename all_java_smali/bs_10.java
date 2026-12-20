package com.my.target;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bs extends cn {
    private br banner;

    public static bs bq() {
        return new bs();
    }

    public void a(br brVar) {
        this.banner = brVar;
    }

    public br br() {
        return this.banner;
    }

    @Override // com.my.target.cn
    public int getBannersCount() {
        return this.banner != null ? 1 : 0;
    }
}
