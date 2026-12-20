package com.yandex.mobile.ads.instream;

import com.yandex.mobile.ads.impl.acu;
import com.yandex.mobile.ads.impl.afm;
import com.yandex.mobile.ads.instream.player.content.VideoPlayer;
import com.yandex.mobile.ads.instream.player.content.VideoPlayerListener;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class h {
    private final VideoPlayer a;
    private final afm b = new afm();
    private final acu c = new acu();

    h(VideoPlayer videoPlayer) {
        this.a = videoPlayer;
    }

    public final long a() {
        return this.a.getVideoDuration();
    }

    public final long b() {
        return this.a.getVideoPosition();
    }

    public final void c() {
        this.a.prepareVideo();
    }

    public final void d() {
        this.a.pauseVideo();
    }

    public final void e() {
        this.a.resumeVideo();
    }

    public final afm f() {
        return this.b;
    }

    public final void a(VideoPlayerListener videoPlayerListener) {
        this.c.a(videoPlayerListener);
    }

    public final void g() {
        this.a.setVideoPlayerListener(this.c);
    }

    public final void h() {
        this.a.setVideoPlayerListener(null);
        this.c.a();
    }
}
