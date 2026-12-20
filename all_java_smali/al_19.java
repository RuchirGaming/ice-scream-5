package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import android.util.Pair;
import android.view.View;
import com.yandex.mobile.ads.impl.da;
import com.yandex.mobile.ads.impl.fo;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class al implements bk {
    final ba a;
    private final com.yandex.mobile.ads.impl.am b = com.yandex.mobile.ads.impl.am.a();
    private am c;

    al(ba baVar) {
        this.a = baVar;
    }

    @Override // com.yandex.mobile.ads.nativeads.bk
    public final void a(am amVar) {
        this.c = amVar;
        this.a.a(amVar);
    }

    @Override // com.yandex.mobile.ads.nativeads.bk
    public final com.yandex.mobile.ads.impl.as a(Context context, int i) {
        com.yandex.mobile.ads.impl.as.a aVar;
        View viewC;
        View viewC2;
        boolean z = true;
        String strA = null;
        if (!this.b.a(context)) {
            aVar = com.yandex.mobile.ads.impl.as.a.APPLICATION_INACTIVE;
        } else if (a()) {
            aVar = com.yandex.mobile.ads.impl.as.a.SUPERVIEW_HIDDEN;
        } else {
            am amVar = this.c;
            if ((amVar == null || (viewC2 = amVar.c()) == null) ? true : fo.a(viewC2, 10)) {
                aVar = com.yandex.mobile.ads.impl.as.a.TOO_SMALL;
            } else {
                am amVar2 = this.c;
                if (amVar2 == null || (viewC = amVar2.c()) == null || fo.f(viewC) <= 0) {
                    aVar = com.yandex.mobile.ads.impl.as.a.VISIBLE_AREA_TOO_SMALL;
                } else {
                    am amVar3 = this.c;
                    if (amVar3 != null && fo.b(amVar3.c(), i)) {
                        z = false;
                    }
                    if (z) {
                        aVar = com.yandex.mobile.ads.impl.as.a.NOT_VISIBLE_FOR_PERCENT;
                    } else {
                        ba.a aVarA = this.a.a();
                        com.yandex.mobile.ads.impl.as.a aVarB = aVarA.b();
                        strA = aVarA.a();
                        aVar = aVarB;
                    }
                }
            }
        }
        Pair pair = new Pair(aVar, strA);
        com.yandex.mobile.ads.impl.as asVarA = a(context, (com.yandex.mobile.ads.impl.as.a) pair.first);
        asVarA.a((String) pair.second);
        return asVarA;
    }

    protected com.yandex.mobile.ads.impl.as a(Context context, com.yandex.mobile.ads.impl.as.a aVar) {
        return new com.yandex.mobile.ads.impl.as(aVar, new da());
    }

    @Override // com.yandex.mobile.ads.nativeads.bk
    public final boolean a() {
        View viewC;
        am amVar = this.c;
        if (amVar == null || (viewC = amVar.c()) == null) {
            return true;
        }
        return fo.d(viewC);
    }

    @Override // com.yandex.mobile.ads.nativeads.bk
    public final bq b() {
        return this.a.e();
    }
}
