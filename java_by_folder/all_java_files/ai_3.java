package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import com.yandex.mobile.ads.impl.aob;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ai extends al {
    private final List<? extends bg> b;

    public ai(List<? extends bg> list, ba baVar) {
        super(baVar);
        this.b = list;
    }

    @Override // com.yandex.mobile.ads.nativeads.al
    protected final com.yandex.mobile.ads.impl.as a(Context context, com.yandex.mobile.ads.impl.as.a aVar) {
        boolean z;
        boolean z2;
        if (com.yandex.mobile.ads.impl.as.a.SUCCESS == aVar) {
            Iterator<? extends bg> it = this.b.iterator();
            do {
                z = true;
                z2 = false;
                if (!it.hasNext()) {
                    z = false;
                    break;
                }
                bg next = it.next();
                bk bkVarD = next.d();
                Iterator<com.yandex.mobile.ads.impl.bw> it2 = next.e().b().iterator();
                do {
                    if (!it2.hasNext()) {
                        z2 = true;
                        break;
                    }
                } while (bkVarD.a(context, it2.next().c()).b() == com.yandex.mobile.ads.impl.as.a.SUCCESS);
            } while (!z2);
            if (!z) {
                aVar = com.yandex.mobile.ads.impl.as.a.NO_VISIBLE_ADS;
            }
        }
        return new com.yandex.mobile.ads.impl.as(aVar, new aob());
    }
}
