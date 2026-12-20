package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.InstreamAd;
import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.VideoAdError;
import com.yandex.mobile.ads.video.models.vmap.AdBreak;
import com.yandex.mobile.ads.video.models.vmap.Vmap;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acy implements adc.a, RequestListener<Vmap> {
    private final Context a;
    private final adc b;
    private final a c;

    public interface a {
        void a(InstreamAd instreamAd);

        void a(String str);
    }

    @Override // com.yandex.mobile.ads.video.RequestListener
    public final /* synthetic */ void onSuccess(Vmap vmap) {
        List<AdBreak> adBreaks = vmap.getAdBreaks();
        ArrayList arrayList = new ArrayList();
        for (AdBreak adBreak : adBreaks) {
            if (adBreak.getBreakTypes().contains(AdBreak.BreakType.LINEAR)) {
                arrayList.add(adBreak);
            }
        }
        if (!arrayList.isEmpty()) {
            this.b.a(this.a, arrayList, this);
        } else {
            this.c.a("Received response with no ad breaks");
        }
    }

    acy(Context context, ada adaVar, a aVar) {
        this.a = context.getApplicationContext();
        this.c = aVar;
        this.b = new adc(adaVar);
    }

    @Override // com.yandex.mobile.ads.video.RequestListener
    public final void onFailure(VideoAdError videoAdError) {
        this.c.a(videoAdError.getDescription());
    }

    @Override // com.yandex.mobile.ads.impl.adc.a
    public final void a(List<com.yandex.mobile.ads.instream.model.b> list) {
        if (!list.isEmpty()) {
            this.c.a(new com.yandex.mobile.ads.instream.b(list));
        } else {
            this.c.a("Received response with no ad breaks");
        }
    }
}
