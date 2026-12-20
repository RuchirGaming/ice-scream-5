package com.yandex.mobile.ads.impl;

import android.location.Location;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class jn {
    private final jj a = new jj();

    public static Location a(List<Location> list) {
        Location location = null;
        for (Location location2 : list) {
            if (jj.a(location2, location)) {
                location = location2;
            }
        }
        return location;
    }
}
