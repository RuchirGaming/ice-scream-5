package com.yandex.mobile.ads.instream;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface InstreamAdBreakEventListener {
    void onInstreamAdBreakCompleted();

    void onInstreamAdBreakError(String str);

    void onInstreamAdBreakPrepared();

    void onInstreamAdBreakStarted();
}
