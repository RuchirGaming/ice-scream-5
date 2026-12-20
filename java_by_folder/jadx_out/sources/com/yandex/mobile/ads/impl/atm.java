package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.VastRequestConfiguration;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class atm {
    public static atl a(Context context, VastRequestConfiguration vastRequestConfiguration, RequestListener<atg> requestListener) {
        return new atl(context, new awk(vastRequestConfiguration), requestListener);
    }
}
