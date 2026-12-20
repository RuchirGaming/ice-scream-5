package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.VideoAdError;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class ato {
    private final Context a;
    private final awv b;
    private final awr c = new awr();
    private final List<VideoAd> d = new ArrayList();

    ato(Context context, awm awmVar) {
        this.a = context.getApplicationContext();
        this.b = new awv(context, awmVar);
    }

    final void a(List<VideoAd> list, RequestListener<List<VideoAd>> requestListener) {
        awq awqVarA = awr.a(list);
        this.d.addAll(awqVarA.a());
        this.b.a(this.a, awqVarA.b(), new a(requestListener));
    }

    private class a implements RequestListener<List<VideoAd>> {
        private final RequestListener<List<VideoAd>> b;

        @Override // com.yandex.mobile.ads.video.RequestListener
        public final /* synthetic */ void onSuccess(List<VideoAd> list) {
            awq awqVarA = awr.a(list);
            ato.this.d.addAll(awqVarA.a());
            List<VideoAd> listB = awqVarA.b();
            if (!listB.isEmpty()) {
                ato.this.b.a(ato.this.a, listB, this);
            } else {
                a();
            }
        }

        a(RequestListener<List<VideoAd>> requestListener) {
            this.b = requestListener;
        }

        @Override // com.yandex.mobile.ads.video.RequestListener
        public final void onFailure(VideoAdError videoAdError) {
            a();
        }

        private void a() {
            if (!ato.this.d.isEmpty()) {
                this.b.onSuccess(ato.this.d);
            } else {
                this.b.onFailure(VideoAdError.createNoAdError(new ati()));
            }
        }
    }
}
