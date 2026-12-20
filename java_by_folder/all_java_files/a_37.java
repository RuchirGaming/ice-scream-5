package com.yandex.mobile.ads.video;

import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.impl.atg;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class a implements RequestListener<atg> {
    private final Object a = new Object();
    private final Handler b = new Handler(Looper.getMainLooper());
    private VideoAdLoader.OnVideoAdLoadedListener c;

    @Override // com.yandex.mobile.ads.video.RequestListener
    public final /* synthetic */ void onSuccess(atg atgVar) {
        final atg atgVar2 = atgVar;
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.video.a.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (a.this.a) {
                    if (a.this.c != null) {
                        a.this.c.onRawVideoAdLoaded(atgVar2.b());
                        a.this.c.onVideoAdLoaded(atgVar2.a().b());
                    }
                }
            }
        });
    }

    a() {
    }

    @Override // com.yandex.mobile.ads.video.RequestListener
    public final void onFailure(final VideoAdError videoAdError) {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.video.a.2
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (a.this.a) {
                    if (a.this.c != null) {
                        a.this.c.onVideoAdFailedToLoad(videoAdError);
                    }
                }
            }
        });
    }

    public final void a() {
        this.b.removeCallbacksAndMessages(null);
    }

    final void a(VideoAdLoader.OnVideoAdLoadedListener onVideoAdLoadedListener) {
        synchronized (this.a) {
            this.c = onVideoAdLoadedListener;
        }
    }
}
