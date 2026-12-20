package com.yandex.metrica.impl.ob;

import android.location.Location;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Fm extends U<Location> {
    private final C1672mn b;

    public Fm(T<Location> t, C1672mn c1672mn) {
        super(t);
        this.b = c1672mn;
    }

    @Override // com.yandex.metrica.impl.ob.U
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void b(Location location) {
        if (location != null) {
            this.b.b(location);
        }
    }
}
