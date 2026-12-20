package com.yandex.metrica.impl.ob;

import android.location.Location;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class Ed extends Location {
    private final String a;

    private Ed(Location location, String str) {
        super(location);
        this.a = str;
    }

    public static Ed b(Location location) {
        return new Ed(new Location(location), "");
    }

    public String a() {
        return this.a;
    }

    public static Ed a(Location location) {
        Location location2 = new Location(location);
        String provider = location2.getProvider();
        location2.setProvider("");
        return new Ed(location2, provider);
    }
}
