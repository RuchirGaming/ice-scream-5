package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.VastRequestConfiguration;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import com.yandex.mobile.ads.video.models.vmap.Vmap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class is {
    private final asz a;
    private final atb b = new atb();

    public is(Context context) {
        this.a = new asz(context);
    }

    public void me(String str, String str2, String str3, String str4) {
        this.a.a(str, str2, str3, str4);
    }

    public void lvad(Context context, VastRequestConfiguration vastRequestConfiguration, RequestListener<List<VideoAd>> requestListener) {
        this.a.a(context, vastRequestConfiguration, new asx(requestListener));
    }

    public void liad(Context context, String str, String str2, Map<String, String> map, RequestListener<Vmap> requestListener) {
        this.a.a(context, new ata.a("v2", str, str2).a(map).a(), requestListener);
    }
}
