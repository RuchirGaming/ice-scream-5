package com.tapjoy.internal;

import com.tapjoy.TapjoyConstants;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class ht extends hs {
    public static final bd<ht> d = new bd<ht>() { // from class: com.tapjoy.internal.ht.1
        @Override // com.tapjoy.internal.bd
        public final /* synthetic */ ht a(bi biVar) {
            return new ht(biVar);
        }
    };
    public ArrayList<ic> a = new ArrayList<>();
    public Map<String, Object> b;
    public float c;

    public ht(bi biVar) {
        biVar.h();
        String strB = null;
        String strB2 = null;
        while (biVar.j()) {
            String strL = biVar.l();
            if ("layouts".equals(strL)) {
                biVar.a(this.a, ic.d);
            } else if ("meta".equals(strL)) {
                this.b = biVar.d();
            } else if ("max_show_time".equals(strL)) {
                this.c = (float) biVar.p();
            } else if ("ad_content".equals(strL)) {
                strB = biVar.b();
            } else if (TapjoyConstants.TJC_REDIRECT_URL.equals(strL)) {
                strB2 = biVar.b();
            } else {
                biVar.s();
            }
        }
        biVar.i();
        ArrayList<ic> arrayList = this.a;
        if (arrayList != null) {
            for (ic icVar : arrayList) {
                if (icVar.c != null) {
                    for (ib ibVar : icVar.c) {
                        if (ibVar.i == null) {
                            ibVar.i = strB;
                        }
                        if (ibVar.h == null) {
                            ibVar.h = strB2;
                        }
                    }
                }
            }
        }
    }
}
