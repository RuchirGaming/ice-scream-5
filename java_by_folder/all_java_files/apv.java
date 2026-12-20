package com.yandex.mobile.ads.impl;

import android.util.LruCache;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class apv extends LruCache<avo, apx> {
    @Override // android.util.LruCache
    protected final /* synthetic */ void entryRemoved(boolean z, avo avoVar, apx apxVar, apx apxVar2) {
        apx apxVar3 = apxVar;
        if (apxVar3 != null) {
            apxVar3.a();
        }
    }

    public apv() {
        super(4);
    }
}
