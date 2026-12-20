package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.model.MediaFile;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afo implements avx {
    private final avo<MediaFile> a;
    private final com.yandex.mobile.ads.instream.a b;
    private final com.yandex.mobile.ads.instream.view.b c;

    public afo(avo<MediaFile> avoVar, com.yandex.mobile.ads.instream.a aVar, com.yandex.mobile.ads.instream.view.b bVar) {
        this.a = avoVar;
        this.b = aVar;
        this.c = bVar;
    }

    @Override // com.yandex.mobile.ads.impl.avx
    public final List<awc> a(Context context) {
        return Arrays.asList(new afq((MediaFile) this.a.c(), this.c), new afp(this.c));
    }

    @Override // com.yandex.mobile.ads.impl.avx
    public final List<awd> b(Context context) {
        return Collections.singletonList(new afr(this.b));
    }
}
