package com.inmobi.media;

import android.content.Context;
import android.widget.FrameLayout;

/* JADX INFO: compiled from: NativeScrollableContainer.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class eo extends FrameLayout {
    private final byte a;

    /* JADX INFO: compiled from: NativeScrollableContainer.java */
    interface a {
        int a(int i);
    }

    abstract void a(bj bjVar, ep epVar, int i, int i2, a aVar);

    public eo(Context context, byte b) {
        super(context);
        this.a = b;
    }

    public final byte getType() {
        return this.a;
    }
}
