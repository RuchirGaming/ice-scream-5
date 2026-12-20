package com.yandex.mobile.ads.impl;

import android.location.Location;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class jj {
    private static final long a = TimeUnit.MINUTES.toMillis(2);

    jj() {
    }

    static boolean a(Location location, Location location2) {
        boolean zEquals;
        if (location2 != null) {
            long time = location.getTime() - location2.getTime();
            boolean z = time > a;
            boolean z2 = time < (-a);
            boolean z3 = time > 0;
            int accuracy = (int) (location.getAccuracy() - location2.getAccuracy());
            boolean z4 = accuracy > 0;
            boolean z5 = accuracy < 0;
            boolean z6 = ((long) accuracy) > 200;
            String provider = location.getProvider();
            String provider2 = location2.getProvider();
            if (provider == null) {
                zEquals = provider2 == null;
            } else {
                zEquals = provider.equals(provider2);
            }
            if (!(z || (!z2 && (z5 || ((z3 && !z4) || (z3 && !z6 && zEquals)))))) {
                return false;
            }
        }
        return true;
    }
}
