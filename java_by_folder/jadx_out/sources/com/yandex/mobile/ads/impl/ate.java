package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.VideoAdError;
import com.yandex.mobile.ads.video.VmapLoader;
import com.yandex.mobile.ads.video.models.vmap.Vmap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ate implements RequestListener<Vmap> {
    private final Object a = new Object();
    private final Handler b = new Handler(Looper.getMainLooper());
    private VmapLoader.OnVmapLoadedListener c;

    @Override // com.yandex.mobile.ads.video.RequestListener
    public final /* synthetic */ void onSuccess(Vmap vmap) {
        final Vmap vmap2 = vmap;
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ate.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (ate.this.a) {
                    if (ate.this.c != null) {
                        ate.this.c.onVmapLoaded(vmap2);
                    }
                }
            }
        });
    }

    @Override // com.yandex.mobile.ads.video.RequestListener
    public final void onFailure(final VideoAdError videoAdError) {
        this.b.post(new Runnable() { // from class: com.yandex.mobile.ads.impl.ate.2
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (ate.this.a) {
                    if (ate.this.c != null) {
                        ate.this.c.onVmapFailedToLoad(new atd(videoAdError.getCode(), videoAdError.getDescription()));
                    }
                }
            }
        });
    }

    public final void a() {
        this.b.removeCallbacksAndMessages(null);
    }

    public final void a(VmapLoader.OnVmapLoadedListener onVmapLoadedListener) {
        synchronized (this.a) {
            this.c = onVmapLoadedListener;
        }
    }
}
