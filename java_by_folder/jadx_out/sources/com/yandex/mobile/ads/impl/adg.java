package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class adg {
    private final Context a;
    private final com.yandex.mobile.ads.instream.model.b b;
    private final afk c;
    private final adh d;

    public adg(Context context, com.yandex.mobile.ads.instream.model.b bVar, afk afkVar, adh adhVar) {
        this.a = context.getApplicationContext();
        this.b = bVar;
        this.c = afkVar;
        this.d = adhVar;
    }

    public final adf a(InstreamAdPlayer instreamAdPlayer) {
        return new adf(this.a, this.b, new com.yandex.mobile.ads.instream.a(instreamAdPlayer), this.c, this.d);
    }
}
