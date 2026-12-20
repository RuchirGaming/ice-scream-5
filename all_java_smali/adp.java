package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.InstreamAdBreakQueue;
import java.util.Queue;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class adp<T> implements InstreamAdBreakQueue<T> {
    private final Queue<T> a;

    public adp(Queue<T> queue) {
        this.a = queue;
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdBreakQueue
    public final int getCount() {
        return this.a.size();
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdBreakQueue
    public final T poll() {
        return this.a.poll();
    }
}
