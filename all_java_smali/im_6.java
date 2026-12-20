package com.tapjoy.internal;

import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class im extends ik<Void> {
    private final ex.a c = new ex.a();
    private ez d = null;

    @Override // com.tapjoy.internal.bv
    public final String c() {
        return this.d == ez.USAGES ? "api/v1/usages" : "api/v1/cevs";
    }

    public final boolean a(ew ewVar) {
        if (this.d == null) {
            this.d = ewVar.n;
        } else if (ewVar.n != this.d) {
            return false;
        }
        this.c.c.add(ewVar);
        return true;
    }

    public final int g() {
        return this.c.c.size();
    }

    @Override // com.tapjoy.internal.ik, com.tapjoy.internal.bv
    public final Map<String, Object> e() {
        Map<String, Object> mapE = super.e();
        mapE.put("events", new bh(hr.a(this.c.b())));
        return mapE;
    }
}
