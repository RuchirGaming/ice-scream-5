package com.yandex.mobile.ads.impl;

import android.content.Context;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class akq {
    private final hg a;
    private final aa b;
    private final dc c;
    private final akn d;
    private final com.yandex.mobile.ads.nativeads.s e;
    private final com.yandex.mobile.ads.nativeads.am f;
    private final kc.a g;

    akq(hg hgVar, aa aaVar, dc dcVar, akn aknVar, com.yandex.mobile.ads.nativeads.am amVar, com.yandex.mobile.ads.nativeads.s sVar, kc.a aVar) {
        this.a = hgVar;
        this.b = aaVar;
        this.c = dcVar;
        this.d = aknVar;
        this.f = amVar;
        this.e = sVar;
        this.g = aVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x0042  */
    final akp a(Context context, ali aliVar) {
        byte b;
        switch (aliVar.a()) {
            case "social_action":
                b = 4;
                break;
            case "shortcut":
                b = 3;
                break;
            case "feedback":
                b = 2;
                break;
            case "close":
                b = 0;
                break;
            case "deeplink":
                b = 1;
                break;
            default:
                b = -1;
                break;
        }
        if (b == 0) {
            return new aks(this.c, this.e);
        }
        if (b == 1) {
            return new akt(new ank(this.c, this.d.a(this.c), this.e));
        }
        if (b == 2) {
            return new aku(new anp(this.a, this.c, this.f, this.e));
        }
        if (b == 3) {
            return new akv(new ans(context, this.c, this.f));
        }
        if (b != 4) {
            return null;
        }
        return new akw(new dq(context, this.a, this.b, this.g), new anw(this.a, new any(context, this.a, this.b), this.e, this.f, this.d));
    }
}
