package com.yandex.mobile.ads.instream.player.content;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface VideoPlayer {
    long getVideoDuration();

    long getVideoPosition();

    void pauseVideo();

    void prepareVideo();

    void resumeVideo();

    void setVideoPlayerListener(VideoPlayerListener videoPlayerListener);
}
