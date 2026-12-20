package com.tapjoy.internal;

import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class hh extends hi {
    @Override // com.tapjoy.internal.hi
    public final void b() {
    }

    @Override // com.tapjoy.internal.hi
    public final boolean c() {
        return false;
    }

    public hh() {
        this.c = System.currentTimeMillis() + DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS;
    }

    @Override // com.tapjoy.internal.hi
    public final void a(hc hcVar, fx fxVar) {
        throw new UnsupportedOperationException();
    }
}
