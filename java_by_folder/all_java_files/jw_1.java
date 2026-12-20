package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class jw implements jl {
    private final jn a;
    private final jx b;
    private final LocationManager c;

    public jw(Context context) {
        Context applicationContext = context.getApplicationContext();
        LocationManager locationManager = (LocationManager) applicationContext.getSystemService("location");
        this.c = locationManager;
        this.b = new jx(applicationContext, locationManager);
        this.a = new jn();
    }

    @Override // com.yandex.mobile.ads.impl.jl
    public final Location a() {
        List<String> listB = b();
        if (listB == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = listB.iterator();
        while (it.hasNext()) {
            Location locationA = this.b.a(it.next());
            if (locationA != null) {
                arrayList.add(locationA);
            }
        }
        return jn.a(arrayList);
    }

    private List<String> b() {
        try {
            if (this.c != null) {
                return this.c.getAllProviders();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
