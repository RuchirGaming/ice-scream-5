package com.tapjoy.internal;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class hy extends hq implements gr {
    public static final bd<hy> a = new bd<hy>() { // from class: com.tapjoy.internal.hy.1
        @Override // com.tapjoy.internal.bd
        public final /* synthetic */ hy a(bi biVar) {
            biVar.h();
            String strC = "";
            String strC2 = strC;
            while (biVar.j()) {
                String strL = biVar.l();
                if ("campaign_id".equals(strL)) {
                    strC = biVar.c("");
                } else if ("product_id".equals(strL)) {
                    strC2 = biVar.c("");
                } else {
                    biVar.s();
                }
            }
            biVar.i();
            return new hy(strC, strC2);
        }
    };
    private final String b;
    private final String c;

    hy(String str, String str2) {
        this.b = str;
        this.c = str2;
    }

    @Override // com.tapjoy.internal.gr
    public final String a() {
        return this.b;
    }

    @Override // com.tapjoy.internal.gr
    public final String b() {
        return this.c;
    }
}
