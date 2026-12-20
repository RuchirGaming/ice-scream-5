package com.yandex.mobile.ads.impl;

import com.google.android.exoplayer2.upstream.cache.ContentMetadata;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public interface xo {
    String a(String str);

    long b(String str);

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xo$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static long a(xo xoVar) {
            return xoVar.b(ContentMetadata.KEY_CONTENT_LENGTH);
        }
    }
}
