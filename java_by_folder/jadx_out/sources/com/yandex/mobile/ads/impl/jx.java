package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class jx {
    private static final Set<String> a = new HashSet(Collections.singletonList("gps"));
    private static final Set<String> b = new HashSet(Arrays.asList("gps", "passive"));
    private final LocationManager c;
    private final jo d;

    jx(Context context, LocationManager locationManager) {
        this.c = locationManager;
        this.d = new jo(context);
    }

    private Location b(String str) {
        try {
            if (this.c != null) {
                return this.c.getLastKnownLocation(str);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public final Location a(String str) {
        boolean zA = this.d.a();
        boolean zB = this.d.b();
        boolean z = true;
        boolean z2 = !a.contains(str);
        if (!b.contains(str) ? !z2 || !zA : !z2 || !zA || !zB) {
            z = false;
        }
        if (z) {
            return b(str);
        }
        return null;
    }
}
