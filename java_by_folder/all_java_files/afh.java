package com.yandex.mobile.ads.impl;

import com.yandex.mobile.ads.instream.model.MediaFile;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class afh {
    private final afi a;
    private final afc b = new afc();

    public afh(afi afiVar) {
        this.a = afiVar;
    }

    public final afe a(avo<MediaFile> avoVar) {
        afe afeVarA = this.a.a(avoVar);
        return afeVarA == null ? afc.a() : afeVarA;
    }
}
