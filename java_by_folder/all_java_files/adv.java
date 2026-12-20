package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.InstreamAdBreakPosition;
import com.yandex.mobile.ads.instream.model.MediaFile;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import com.yandex.mobile.ads.video.models.common.Extension;
import com.yandex.mobile.ads.video.models.vmap.AdBreak;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class adv {
    private final avp<MediaFile> b;
    private final ads a = new ads();
    private final adt c = new adt();

    public adv(Context context) {
        this.b = new avp<>(context, new adu());
    }

    public final com.yandex.mobile.ads.instream.model.b a(AdBreak adBreak, List<VideoAd> list) {
        String value;
        String breakId = adBreak.getBreakId();
        if (breakId != null) {
            avo<T> avoVarA = this.b.a(list);
            InstreamAdBreakPosition instreamAdBreakPositionA = this.c.a(adBreak.getTimeOffset());
            if (avoVarA != 0 && instreamAdBreakPositionA != null) {
                for (Extension extension : com.yandex.mobile.ads.video.models.ad.c.a(avoVarA.b())) {
                    if ("yandex_ad_info".equals(extension.getType())) {
                        value = extension.getValue();
                        return new com.yandex.mobile.ads.instream.model.b(avoVarA, breakId, adBreak, instreamAdBreakPositionA, value);
                    }
                }
                value = null;
                return new com.yandex.mobile.ads.instream.model.b(avoVarA, breakId, adBreak, instreamAdBreakPositionA, value);
            }
        }
        return null;
    }
}
