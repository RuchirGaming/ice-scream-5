package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.InstreamAd;
import com.yandex.mobile.ads.instream.InstreamAdBreakQueue;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class adq<T> {
    private final adr a;

    public adq(Context context, InstreamAd instreamAd) {
        this.a = new adr(context, instreamAd);
    }

    public final InstreamAdBreakQueue<T> a(adk<T> adkVar, String str) {
        List<ade> listA = this.a.a(str);
        ArrayDeque arrayDeque = new ArrayDeque();
        Iterator<ade> it = listA.iterator();
        while (it.hasNext()) {
            arrayDeque.add(adkVar.a(it.next()));
        }
        return new adp(arrayDeque);
    }
}
