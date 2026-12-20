package com.inmobi.media;

import java.util.HashMap;

/* JADX INFO: compiled from: UnifiedIdNetworkRequest.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class iv extends gj {
    protected iv(String str, String str2, hy hyVar, String str3, int i, int i2, int i3) {
        super(str, str2, hyVar, str3, i, i2, "application/x-www-form-urlencoded");
        this.m = i3;
    }

    @Override // com.inmobi.media.gj, com.inmobi.media.gh
    public final void a() {
        super.a();
        HashMap<String, String> mapC = hn.c();
        this.i.put("mk-version", gv.a());
        this.i.put("bundle-id", hh.a().a);
        this.i.put("ua", gu.i());
        this.i.put("ts", String.valueOf(System.currentTimeMillis()));
        this.i.put("account_id", this.v);
        Boolean boolF = hx.a().f();
        if (boolF == null) {
            this.i.put("lat", "true");
        } else {
            this.i.put("lat", boolF.toString());
        }
        if (mapC.get("u-age") != null) {
            this.i.put("age", mapC.get("u-age"));
        }
        if (iq.b() != null) {
            this.i.put("email", new hq().a(iq.b()).toString());
        }
        if (iq.a() != null) {
            this.i.put("phone", new hq().a(iq.a()).toString());
        }
        this.i.put("ufids", is.d().toString());
        if (iq.c() != null) {
            this.i.putAll(iq.c());
        }
    }
}
