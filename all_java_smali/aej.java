package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.model.MediaFile;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class aej {
    private final avh<MediaFile> a;

    aej(Context context, com.yandex.mobile.ads.instream.a aVar, com.yandex.mobile.ads.instream.view.b bVar, avo<MediaFile> avoVar, avi<MediaFile> aviVar) {
        this.a = new avh<>(context, new afu((MediaFile) avoVar.c(), aVar), new aft(bVar), avoVar, new afo(avoVar, aVar, bVar), aviVar);
    }

    public final void a() {
        this.a.a();
    }

    public final void b() {
        this.a.b();
    }

    public final void c() {
        this.a.c();
    }

    public final void d() {
        this.a.d();
    }
}
