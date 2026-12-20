package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.ironsource.sdk.controller.BannerJSAdapter;
import com.yandex.mobile.ads.video.VideoAdError;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class awl {
    private final awm a;
    private final ka b;

    public awl(Context context, awm awmVar) {
        this.a = awmVar;
        this.b = ka.a(context);
    }

    private Map<String, Object> b() {
        HashMap map = new HashMap();
        map.put("block_id", c());
        return map;
    }

    private String c() {
        return String.format("R-V-%s-%s", this.a.a(), this.a.b());
    }

    public final void a() {
        Map<String, Object> mapB = b();
        mapB.put("status", BannerJSAdapter.SUCCESS);
        this.b.a(new kc(kc.b.AD_LOADING_RESULT, mapB));
    }

    public final void a(VideoAdError videoAdError) {
        String description;
        Map<String, Object> mapB = b();
        if (videoAdError.getCode() == 3) {
            description = "no_ads";
        } else {
            description = videoAdError.getDescription() != null ? videoAdError.getDescription() : "null";
        }
        mapB.put("failure_reason", description);
        mapB.put("status", "error");
        this.b.a(new kc(kc.b.AD_LOADING_RESULT, mapB));
    }
}
