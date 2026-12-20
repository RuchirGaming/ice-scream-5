package com.yandex.mobile.ads.instream;

import android.content.Context;
import com.yandex.mobile.ads.impl.aby;
import com.yandex.mobile.ads.impl.act;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayer;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdView;
import com.yandex.mobile.ads.instream.player.content.VideoPlayer;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class InstreamAdBinder {
    private final act a;
    private final e b;
    private final aby c;

    public InstreamAdBinder(Context context, InstreamAd instreamAd, InstreamAdPlayer instreamAdPlayer, VideoPlayer videoPlayer) {
        if (instreamAd instanceof b) {
            this.b = new e(context, (b) instreamAd, new a(instreamAdPlayer), new h(videoPlayer));
            act actVar = new act();
            this.a = actVar;
            this.b.a(actVar);
            this.c = aby.a();
            return;
        }
        throw new IllegalArgumentException("You should pass InstreamAd received from InstreamAdLoader");
    }

    public void bind(InstreamAdView instreamAdView) {
        InstreamAdBinder instreamAdBinderA = this.c.a(instreamAdView);
        if (!equals(instreamAdBinderA)) {
            if (instreamAdBinderA != null) {
                instreamAdBinderA.unbind();
            }
            a();
            this.c.a(instreamAdView, this);
        }
        this.b.a(instreamAdView);
    }

    public void invalidateVideoPlayer() {
        this.b.a();
    }

    public void invalidateAdPlayer() {
        this.b.b();
    }

    public void setInstreamAdListener(InstreamAdListener instreamAdListener) {
        this.a.a(instreamAdListener);
    }

    public void unbind() {
        a();
    }

    public void prepareAd() {
        this.b.d();
    }

    private void a() {
        if (this.c.a(this)) {
            this.b.c();
        }
    }
}
