package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.InstreamAd;
import com.yandex.mobile.ads.instream.InstreamAdBreakPosition;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class adr {
    private final adm a;
    private final adn b;
    private final com.yandex.mobile.ads.instream.b c;
    private final ado d;

    public adr(Context context, InstreamAd instreamAd) {
        if (instreamAd instanceof com.yandex.mobile.ads.instream.b) {
            this.c = (com.yandex.mobile.ads.instream.b) instreamAd;
            this.a = new adm();
            this.b = new adn();
            this.d = new ado(context, this.c);
            return;
        }
        throw new IllegalArgumentException("You should pass InstreamAd received from InstreamAdLoader");
    }

    public final List<ade> a(String str) {
        List<com.yandex.mobile.ads.instream.model.b> adBreaks = this.c.getAdBreaks();
        ArrayList arrayList = new ArrayList();
        Iterator<com.yandex.mobile.ads.instream.model.b> it = adBreaks.iterator();
        while (true) {
            boolean zEquals = false;
            if (it.hasNext()) {
                com.yandex.mobile.ads.instream.model.b next = it.next();
                if (next.getType().equals(str)) {
                    zEquals = InstreamAdBreakPosition.Type.POSITION.equals(next.getAdBreakPosition().getPositionType());
                }
                if (zEquals) {
                    arrayList.add(next);
                }
            } else {
                ArrayList arrayList2 = new ArrayList(arrayList);
                Collections.sort(arrayList2, new adn.a((byte) 0));
                return a(new ArrayList(arrayList2));
            }
        }
    }

    private List<ade> a(List<com.yandex.mobile.ads.instream.model.b> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<com.yandex.mobile.ads.instream.model.b> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.d.a(it.next()));
        }
        return arrayList;
    }
}
