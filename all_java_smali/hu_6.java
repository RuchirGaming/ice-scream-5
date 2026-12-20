package com.tapjoy.internal;

import android.graphics.Rect;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.tapjoy.TapjoyConstants;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hu {
    public static final bd<hu> h = new bd<hu>() { // from class: com.tapjoy.internal.hu.1
        @Override // com.tapjoy.internal.bd
        public final /* synthetic */ hu a(bi biVar) {
            biVar.h();
            Rect rectA = null;
            String strM = null;
            String strB = null;
            String strB2 = null;
            hq hqVarA = null;
            String strM2 = "";
            boolean zN = false;
            while (biVar.j()) {
                String strL = biVar.l();
                if (!TtmlNode.TAG_REGION.equals(strL)) {
                    if ("value".equals(strL)) {
                        strM = biVar.m();
                    } else if (TapjoyConstants.TJC_FULLSCREEN_AD_DISMISS_URL.equals(strL)) {
                        zN = biVar.n();
                    } else if ("url".equals(strL)) {
                        strM2 = biVar.m();
                    } else if (TapjoyConstants.TJC_REDIRECT_URL.equals(strL)) {
                        strB = biVar.b();
                    } else if ("ad_content".equals(strL)) {
                        strB2 = biVar.b();
                    } else if (hq.a(strL)) {
                        hqVarA = hq.a(strL, biVar);
                    } else {
                        biVar.s();
                    }
                } else {
                    rectA = be.b.a(biVar);
                }
            }
            biVar.i();
            return new hu(rectA, strM, zN, strM2, strB, strB2, hqVarA);
        }
    };
    public final Rect a;
    public final String b;
    public final boolean c;
    public final String d;
    public String e;
    public String f;
    public final gn g;

    hu(Rect rect, String str, boolean z, String str2, String str3, String str4, gn gnVar) {
        this.a = rect;
        this.b = str;
        this.c = z;
        this.d = str2;
        this.e = str3;
        this.f = str4;
        this.g = gnVar;
    }
}
