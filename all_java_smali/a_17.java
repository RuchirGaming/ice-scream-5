package com.yandex.mobile.ads.instream;

import com.yandex.mobile.ads.impl.acs;
import com.yandex.mobile.ads.instream.model.MediaFile;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayer;
import com.yandex.mobile.ads.instream.player.ad.InstreamAdPlayerListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class a {
    private final InstreamAdPlayer a;
    private final acs b = new acs();

    public a(InstreamAdPlayer instreamAdPlayer) {
        this.a = instreamAdPlayer;
    }

    public final void a(MediaFile mediaFile) {
        this.a.prepareAd(mediaFile);
    }

    public final void a() {
        this.a.playAd();
    }

    public final void b() {
        this.a.pauseAd();
    }

    public final void c() {
        this.a.resumeAd();
    }

    public final void d() {
        this.a.stopAd();
    }

    public final void a(float f) {
        this.a.setVolume(f);
    }

    public final boolean e() {
        return this.a.isPlayingAd();
    }

    public final void a(InstreamAdPlayerListener instreamAdPlayerListener, MediaFile mediaFile) {
        this.b.a(instreamAdPlayerListener, mediaFile);
    }

    public final void b(InstreamAdPlayerListener instreamAdPlayerListener, MediaFile mediaFile) {
        this.b.b(instreamAdPlayerListener, mediaFile);
    }

    public final void f() {
        this.a.setInstreamAdPlayerListener(this.b);
    }

    public final void g() {
        this.a.setInstreamAdPlayerListener(null);
        this.b.a();
    }

    public final long h() {
        return this.a.getAdDuration();
    }

    public final long i() {
        return this.a.getAdPosition();
    }
}
