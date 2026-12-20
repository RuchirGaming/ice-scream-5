package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.model.MediaFile;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ace {
    private final com.yandex.mobile.ads.instream.a a;
    private final aff b = aff.a();

    public ace(com.yandex.mobile.ads.instream.a aVar) {
        this.a = aVar;
    }

    public final acg a(Context context, avo<MediaFile> avoVar) {
        if (this.b.b()) {
            return new acd(context, this.a, avoVar);
        }
        return new acb(context, avoVar);
    }
}
