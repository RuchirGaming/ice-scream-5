package com.yandex.mobile.ads;

import com.yandex.mobile.ads.impl.ft;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class VideoController {
    private final ft a;

    public VideoController(ft ftVar) {
        this.a = ftVar;
    }

    public final void setVideoEventListener(VideoEventListener videoEventListener) {
        this.a.a(videoEventListener);
    }
}
