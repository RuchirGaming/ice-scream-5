package com.tapjoy.internal;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class e {
    public String a;
    public String b;
    public String c;
    public long d;
    public int e;
    public String f;
    public String g;

    public e(String str) {
        bi biVarB = bi.b(str);
        biVarB.h();
        while (biVarB.j()) {
            String strL = biVarB.l();
            if ("orderId".equals(strL)) {
                this.a = biVarB.m();
            } else if ("packageName".equals(strL)) {
                this.b = biVarB.m();
            } else if ("productId".equals(strL)) {
                this.c = biVarB.m();
            } else if ("purchaseTime".equals(strL)) {
                this.d = biVarB.q();
            } else if ("purchaseState".equals(strL)) {
                this.e = biVarB.r();
            } else if ("developerPayload".equals(strL)) {
                this.f = biVarB.m();
            } else if ("purchaseToken".equals(strL)) {
                this.g = biVarB.m();
            } else {
                biVarB.s();
            }
        }
        biVarB.i();
    }
}
