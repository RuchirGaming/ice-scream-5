package com.yandex.mobile.ads.instream.model;

import com.yandex.mobile.ads.instream.InstreamAdSkipInfo;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class c implements InstreamAdSkipInfo {
    private final boolean a;
    private final long b;

    public c(boolean z, long j) {
        this.a = z;
        this.b = j;
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdSkipInfo
    public final boolean isSkippable() {
        return this.a;
    }

    @Override // com.yandex.mobile.ads.instream.InstreamAdSkipInfo
    public final long getSkipOffset() {
        return this.b;
    }
}
