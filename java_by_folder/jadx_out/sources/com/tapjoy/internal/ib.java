package com.tapjoy.internal;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ib {
    public static final bd<ib> n = new bd<ib>() { // from class: com.tapjoy.internal.ib.1
        @Override // com.tapjoy.internal.bd
        public final /* synthetic */ ib a(bi biVar) {
            return new ib(biVar);
        }
    };
    public id a;
    public id b;
    public id c;
    public id d;
    public int e;
    public int f;
    public String g;
    public String h;
    public String i;
    public boolean j;
    public String k;
    public hz l;
    public hz m;

    public ib(bi biVar) {
        this.e = 9;
        this.f = 10;
        this.j = false;
        biVar.h();
        while (biVar.j()) {
            String strL = biVar.l();
            if ("x".equals(strL)) {
                this.a = id.a(biVar.m());
            } else if ("y".equals(strL)) {
                this.b = id.a(biVar.m());
            } else if ("width".equals(strL)) {
                this.c = id.a(biVar.m());
            } else if ("height".equals(strL)) {
                this.d = id.a(biVar.m());
            } else if ("url".equals(strL)) {
                this.g = biVar.m();
            } else if (TapjoyConstants.TJC_REDIRECT_URL.equals(strL)) {
                this.h = biVar.m();
            } else if ("ad_content".equals(strL)) {
                this.i = biVar.m();
            } else if (TapjoyConstants.TJC_FULLSCREEN_AD_DISMISS_URL.equals(strL)) {
                this.j = biVar.n();
            } else if ("value".equals(strL)) {
                this.k = biVar.m();
            } else if ("image".equals(strL)) {
                this.l = hz.e.a(biVar);
            } else if ("image_clicked".equals(strL)) {
                this.m = hz.e.a(biVar);
            } else if ("align".equals(strL)) {
                String strM = biVar.m();
                if ("left".equals(strM)) {
                    this.e = 9;
                } else if ("right".equals(strM)) {
                    this.e = 11;
                } else if (TtmlNode.CENTER.equals(strM)) {
                    this.e = 14;
                } else {
                    biVar.s();
                }
            } else if ("valign".equals(strL)) {
                String strM2 = biVar.m();
                if (TJAdUnitConstants.String.TOP.equals(strM2)) {
                    this.f = 10;
                } else if ("middle".equals(strM2)) {
                    this.f = 15;
                } else if (TJAdUnitConstants.String.BOTTOM.equals(strM2)) {
                    this.f = 12;
                } else {
                    biVar.s();
                }
            } else {
                biVar.s();
            }
        }
        biVar.i();
    }
}
