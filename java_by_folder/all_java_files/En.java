package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.LocationManager;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class En {
    private final LocationManager a;
    private final Cd b;
    private final Hv c = Ba.g().t();

    public En(Context context) {
        this.a = (LocationManager) context.getSystemService("location");
        this.b = Cd.a(context);
    }

    public LocationManager a() {
        return this.a;
    }

    public Hv b() {
        return this.c;
    }

    public Cd c() {
        return this.b;
    }
}
