package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.upstream.cache.CacheDataSink;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class xd implements wh.a {
    private final xb a;
    private final long b;
    private final int c;

    public xd(xb xbVar) {
        this(xbVar, (byte) 0);
    }

    private xd(xb xbVar, byte b) {
        this.a = xbVar;
        this.b = CacheDataSink.DEFAULT_FRAGMENT_SIZE;
        this.c = CacheDataSink.DEFAULT_BUFFER_SIZE;
    }

    @Override // com.yandex.mobile.ads.impl.wh.a
    public final wh a() {
        return new xc(this.a, this.b, this.c);
    }
}
