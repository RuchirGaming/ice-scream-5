package com.yandex.mobile.ads.video.models.vmap;

import com.yandex.mobile.ads.impl.avf;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class a {
    public static void a(List<AdBreak> list, avf avfVar) {
        Iterator<AdBreak> it = list.iterator();
        while (it.hasNext()) {
            it.next().a(avfVar);
        }
    }
}
