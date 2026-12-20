package com.ironsource.sdk.controller;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface VideoEventsListener {
    void onVideoEnded();

    void onVideoPaused();

    void onVideoResumed();

    void onVideoStarted();

    void onVideoStopped();
}
