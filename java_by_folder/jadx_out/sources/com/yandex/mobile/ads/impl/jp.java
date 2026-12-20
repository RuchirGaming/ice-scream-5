package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.location.Location;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class jp implements jl {
    private final Object a = new Object();
    private final jv b;

    jp(Context context, String str) {
        this.b = new jv(context, str);
    }

    @Override // com.yandex.mobile.ads.impl.jl
    public final Location a() {
        Location locationB;
        synchronized (this.a) {
            locationB = null;
            ju juVarA = this.b.a();
            if (juVarA != null && juVarA.a()) {
                locationB = juVarA.b();
                this.b.b();
            }
        }
        return locationB;
    }
}
