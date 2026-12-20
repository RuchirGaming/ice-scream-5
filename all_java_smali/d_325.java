package com.tapjoy.internal;

import com.google.ads.mediation.inmobi.InMobiNetworkValues;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class d {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public long g;

    public d(String str) {
        bi biVarB = bi.b(str);
        biVarB.h();
        while (biVarB.j()) {
            String strL = biVarB.l();
            if ("productId".equals(strL)) {
                this.a = biVarB.m();
            } else if ("type".equals(strL)) {
                this.b = biVarB.m();
            } else if ("price".equals(strL)) {
                this.c = biVarB.m();
            } else if ("title".equals(strL)) {
                this.d = biVarB.m();
            } else if (InMobiNetworkValues.DESCRIPTION.equals(strL)) {
                this.e = biVarB.m();
            } else if ("price_currency_code".equals(strL)) {
                this.f = biVarB.m();
            } else if ("price_amount_micros".equals(strL)) {
                this.g = biVarB.q();
            } else {
                biVarB.s();
            }
        }
        biVarB.i();
    }
}
