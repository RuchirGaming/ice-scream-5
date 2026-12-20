package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.model.MediaFile;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aci {
    private final ace a;
    private final afi b = new afi();

    public aci(com.yandex.mobile.ads.instream.a aVar) {
        this.a = new ace(aVar);
    }

    public final ach a(Context context, com.yandex.mobile.ads.instream.view.a aVar, avo<MediaFile> avoVar) {
        return new ach(aVar, this.a.a(context, avoVar), avoVar, this.b);
    }
}
