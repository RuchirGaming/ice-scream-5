package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.InstreamAdLoadListener;
import com.yandex.mobile.ads.instream.InstreamAdRequestConfiguration;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acx {
    private final ada a;
    private final acy b;
    private final acz c;

    public acx(Context context) {
        this.a = new ada(context);
        acz aczVar = new acz();
        this.c = aczVar;
        this.b = new acy(context, this.a, aczVar);
    }

    public final void a(Context context, InstreamAdRequestConfiguration instreamAdRequestConfiguration) {
        this.a.a(context, instreamAdRequestConfiguration, this.b);
    }

    public final void a(InstreamAdLoadListener instreamAdLoadListener) {
        this.c.a(instreamAdLoadListener);
    }

    public final void a(String str, String str2, String str3) {
        this.a.a(str, str2, str3);
    }
}
