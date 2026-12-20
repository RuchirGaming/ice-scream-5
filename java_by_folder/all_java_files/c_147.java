package com.fyber.inneractive.sdk.player.c.j.a;

import com.google.android.exoplayer2.upstream.cache.CacheDataSink;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c implements com.fyber.inneractive.sdk.player.c.j.f.a {
    private final a a;
    private final long b;
    private final int c;

    public c(a aVar) {
        this(aVar, (byte) 0);
    }

    private c(a aVar, byte b) {
        this.a = aVar;
        this.b = 10485760L;
        this.c = CacheDataSink.DEFAULT_BUFFER_SIZE;
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.f.a
    public final com.fyber.inneractive.sdk.player.c.j.f a() {
        return new b(this.a, this.b, this.c);
    }
}
