package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Oh {
    private final Context a;
    private final C1657lz b;

    public Oh(Context context) {
        this(context, new C1657lz());
    }

    public int a() {
        try {
            return Math.max(1, this.b.b(this.a, new Intent().setAction("com.yandex.metrica.configuration.ACTION_INIT"), 128).size());
        } catch (Throwable unused) {
            return 1;
        }
    }

    Oh(Context context, C1657lz c1657lz) {
        this.a = context;
        this.b = c1657lz;
    }
}
