package com.inmobi.media;

import android.os.SystemClock;

/* JADX INFO: compiled from: AdNetworkClient.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class by {
    private static final String a = by.class.getSimpleName();
    private bz b;

    public by(bz bzVar) {
        this.b = bzVar;
    }

    public final ca a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            gi giVarA = new gk(this.b).a();
            ca caVar = new ca(this.b, giVarA);
            try {
                ic.a().a(this.b.h());
                ic.a().b(giVarA.d());
                if (giVarA.a()) {
                    return caVar;
                }
                ic.a().c(SystemClock.elapsedRealtime() - jElapsedRealtime);
                return caVar;
            } catch (Exception unused) {
                return caVar;
            }
        } catch (Exception unused2) {
            return null;
        }
    }
}
