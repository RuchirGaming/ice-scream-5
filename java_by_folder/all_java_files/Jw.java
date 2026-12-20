package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.os.Bundle;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Jw {
    private final Bw a;
    private final Ow b;

    Jw(Bw bw, Ow ow) {
        this.a = bw;
        this.b = ow;
    }

    boolean a(Activity activity, C1812rx c1812rx) {
        Bundle bundleA = this.a.a(activity);
        return this.b.a(bundleA == null ? null : bundleA.getString("yandex:ads:context"), c1812rx);
    }
}
