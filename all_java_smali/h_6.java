package com.yandex.mobile.ads.nativeads;

import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.impl.dc;
import com.yandex.mobile.ads.impl.eq;
import com.yandex.mobile.ads.impl.kc;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class h implements eq {
    private final Handler a = new Handler(Looper.getMainLooper());
    private final AdTapHandler b;

    public h(AdTapHandler adTapHandler) {
        this.b = adTapHandler;
    }

    @Override // com.yandex.mobile.ads.impl.eq
    public final void a(dc dcVar, final String str) {
        HashMap map = new HashMap();
        map.put("click_type", "custom");
        dcVar.a(kc.b.CLICK, map);
        this.a.post(new Runnable() { // from class: com.yandex.mobile.ads.nativeads.h.1
            @Override // java.lang.Runnable
            public final void run() {
                h.this.b.handleAdTapWithURL(str);
            }
        });
    }
}
