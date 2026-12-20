package com.tapjoy.internal;

import com.ironsource.mediationsdk.utils.IronSourceConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ia extends hq implements gs {
    public static final bd<ia> a = new bd<ia>() { // from class: com.tapjoy.internal.ia.1
        @Override // com.tapjoy.internal.bd
        public final /* synthetic */ ia a(bi biVar) {
            biVar.h();
            String strM = null;
            String strM2 = null;
            String strM3 = null;
            int iR = 1;
            while (biVar.j()) {
                String strL = biVar.l();
                if ("id".equals(strL)) {
                    strM = biVar.m();
                } else if ("name".equals(strL)) {
                    strM2 = biVar.m();
                } else if ("quantity".equals(strL)) {
                    iR = biVar.r();
                } else if (IronSourceConstants.IRONSOURCE_BIDDING_TOKEN_KEY.equals(strL)) {
                    strM3 = biVar.m();
                } else {
                    biVar.s();
                }
            }
            biVar.i();
            return new ia(strM, strM2, iR, strM3);
        }
    };
    private final String b;
    private final String c;
    private final int d;
    private final String e;

    ia(String str, String str2, int i, String str3) {
        this.b = str;
        this.c = str2;
        this.d = i;
        this.e = str3;
    }

    @Override // com.tapjoy.internal.gs
    public final String a() {
        return this.b;
    }

    @Override // com.tapjoy.internal.gs
    public final String b() {
        return this.c;
    }

    @Override // com.tapjoy.internal.gs
    public final int c() {
        return this.d;
    }

    @Override // com.tapjoy.internal.gs
    public final String d() {
        return this.e;
    }
}
