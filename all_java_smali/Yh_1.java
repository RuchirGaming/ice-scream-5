package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.os.Bundle;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class Yh {
    private final Context a;

    public Yh(Context context) {
        this.a = context;
    }

    public Context a() {
        return this.a;
    }

    public abstract void a(Bundle bundle, Vh vh);
}
