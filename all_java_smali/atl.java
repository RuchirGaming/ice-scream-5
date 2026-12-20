package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.VideoAdError;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class atl implements RequestListener<atg> {
    private final awl a;
    private final ato b;
    private final RequestListener<atg> c;

    @Override // com.yandex.mobile.ads.video.RequestListener
    public final /* synthetic */ void onSuccess(atg atgVar) {
        atg atgVar2 = atgVar;
        this.b.a(atgVar2.a().b(), new a(atgVar2, this.c));
    }

    atl(Context context, awm awmVar, RequestListener<atg> requestListener) {
        this.c = requestListener;
        this.a = new awl(context, awmVar);
        this.b = new ato(context, awmVar);
    }

    @Override // com.yandex.mobile.ads.video.RequestListener
    public final void onFailure(VideoAdError videoAdError) {
        this.a.a(videoAdError);
        this.c.onFailure(videoAdError);
    }

    class a implements RequestListener<List<VideoAd>> {
        private final atg b;
        private final RequestListener<atg> c;

        @Override // com.yandex.mobile.ads.video.RequestListener
        public final /* synthetic */ void onSuccess(List<VideoAd> list) {
            atl.this.a.a();
            this.c.onSuccess(new atg(new atf(this.b.a().a(), list), this.b.b()));
        }

        a(atg atgVar, RequestListener<atg> requestListener) {
            this.b = atgVar;
            this.c = requestListener;
        }

        @Override // com.yandex.mobile.ads.video.RequestListener
        public final void onFailure(VideoAdError videoAdError) {
            atl.this.a.a(videoAdError);
            this.c.onFailure(videoAdError);
        }
    }
}
