package com.yandex.mobile.ads.video;

import android.content.Context;
import com.yandex.mobile.ads.impl.asz;
import com.yandex.mobile.ads.video.models.ad.VideoAd;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class VideoAdLoader {
    private final asz a;
    private final a b = new a();

    public static abstract class OnVideoAdLoadedListener {
        void onRawVideoAdLoaded(String str) {
        }

        public abstract void onVideoAdFailedToLoad(VideoAdError videoAdError);

        public abstract void onVideoAdLoaded(List<VideoAd> list);
    }

    public VideoAdLoader(Context context) {
        this.a = new asz(context);
    }

    public final void cancelLoading() {
        this.a.a();
        this.b.a();
    }

    public final void loadAd(Context context, VastRequestConfiguration vastRequestConfiguration) {
        this.a.a(context, vastRequestConfiguration, this.b);
    }

    public final void setOnVideoAdLoadedListener(OnVideoAdLoadedListener onVideoAdLoadedListener) {
        this.b.a(onVideoAdLoadedListener);
    }
}
