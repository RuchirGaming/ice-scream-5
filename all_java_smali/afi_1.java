package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.model.MediaFile;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afi {
    private final Map<avo<MediaFile>, afe> a = new HashMap();

    public final void a(avo<MediaFile> avoVar, afe afeVar) {
        this.a.put(avoVar, afeVar);
    }

    public final afe a(avo<MediaFile> avoVar) {
        return this.a.get(avoVar);
    }
}
