package com.inmobi.media;

import android.content.Context;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: NativeRootContainerLayout.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class en extends ei {
    private WeakReference<k> a;

    public en(Context context) {
        super(context);
    }

    public final void setNativeStrandAd(k kVar) {
        this.a = new WeakReference<>(kVar);
    }

    public final k getNativeStrandAd() {
        return this.a.get();
    }
}
