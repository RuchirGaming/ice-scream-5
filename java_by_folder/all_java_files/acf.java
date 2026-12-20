package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.instream.model.MediaFile;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class acf {
    private final Context a;
    private final com.yandex.mobile.ads.instream.view.b b;
    private final aci c;
    private ach d;

    public acf(Context context, com.yandex.mobile.ads.instream.view.b bVar, com.yandex.mobile.ads.instream.a aVar) {
        this.a = context.getApplicationContext();
        this.b = bVar;
        this.c = new aci(aVar);
    }

    public final void a(avo<MediaFile> avoVar) {
        a();
        com.yandex.mobile.ads.instream.view.a aVarB = this.b.b();
        if (aVarB != null) {
            ach achVarA = this.c.a(this.a, aVarB, avoVar);
            this.d = achVarA;
            achVarA.a();
        }
    }

    public final void a() {
        ach achVar = this.d;
        if (achVar != null) {
            achVar.b();
            this.d = null;
        }
    }
}
