package com.bytedance.sdk.a.a;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: compiled from: SegmentPool.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class p {
    static o a;
    static long b;

    private p() {
    }

    static o a() {
        synchronized (p.class) {
            if (a != null) {
                o oVar = a;
                a = oVar.f;
                oVar.f = null;
                b -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                return oVar;
            }
            return new o();
        }
    }

    static void a(o oVar) {
        if (oVar.f != null || oVar.g != null) {
            throw new IllegalArgumentException();
        }
        if (oVar.d) {
            return;
        }
        synchronized (p.class) {
            if (b + PlaybackStateCompat.ACTION_PLAY_FROM_URI > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                return;
            }
            b += PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            oVar.f = a;
            oVar.c = 0;
            oVar.b = 0;
            a = oVar;
        }
    }
}
