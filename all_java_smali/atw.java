package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class atw extends asq<VideoAd, List<VideoAd>> {
    private final aup a;

    public atw(Context context, String str, asp.a<List<VideoAd>> aVar, VideoAd videoAd, kd<VideoAd, List<VideoAd>> kdVar) {
        super(context, 0, str, aVar, videoAd, kdVar);
        this.a = new aup();
    }

    @Override // com.yandex.mobile.ads.impl.asq
    protected final aro<List<VideoAd>> a(arl arlVar, int i) {
        atg atgVarA = this.a.a(arlVar);
        if (atgVarA != null) {
            List<VideoAd> listB = atgVarA.a().b();
            if (listB.isEmpty()) {
                return aro.a(new ati());
            }
            return aro.a(listB, null);
        }
        return aro.a(new atj("Can't parse VAST response."));
    }
}
