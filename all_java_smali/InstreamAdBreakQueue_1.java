package com.yandex.mobile.ads.instream;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface InstreamAdBreakQueue<T> {
    int getCount();

    T poll();
}
