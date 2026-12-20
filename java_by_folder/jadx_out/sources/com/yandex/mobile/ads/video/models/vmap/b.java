package com.yandex.mobile.ads.video.models.vmap;

import com.yandex.mobile.ads.impl.avf;
import com.yandex.mobile.ads.video.VastRequestConfiguration;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class b {
    private final AdBreak a;

    public b(VastRequestConfiguration vastRequestConfiguration) {
        this.a = vastRequestConfiguration.getAdBreak();
    }

    public final c a() {
        return this.a.getAdSource().a();
    }

    public final String b() {
        return this.a.getAdSource().getId();
    }

    public final String c() {
        avf avfVarA = this.a.a();
        if (avfVarA != null) {
            return avfVarA.a();
        }
        return null;
    }

    public final String d() {
        avf avfVarA = this.a.a();
        if (avfVarA != null) {
            return avfVarA.b();
        }
        return null;
    }
}
