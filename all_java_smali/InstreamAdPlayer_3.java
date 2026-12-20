package com.yandex.mobile.ads.instream.player.ad;

import com.yandex.mobile.ads.instream.model.MediaFile;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface InstreamAdPlayer {
    long getAdDuration();

    long getAdPosition();

    boolean isPlayingAd();

    void pauseAd();

    void playAd();

    void prepareAd(MediaFile mediaFile);

    void release();

    void resumeAd();

    void setInstreamAdPlayerListener(InstreamAdPlayerListener instreamAdPlayerListener);

    void setVolume(float f);

    void stopAd();
}
