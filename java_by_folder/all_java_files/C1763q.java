package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.location.LocationManager;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1763q {
    private final LocationManager a;

    public C1763q(Context context) {
        this((LocationManager) context.getSystemService("location"));
    }

    public List<String> a() {
        LocationManager locationManager = this.a;
        List<String> providers = locationManager != null ? locationManager.getProviders(true) : null;
        return providers == null ? Collections.emptyList() : providers;
    }

    C1763q(LocationManager locationManager) {
        this.a = locationManager;
    }
}
