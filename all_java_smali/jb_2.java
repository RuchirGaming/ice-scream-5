package com.tapjoy.internal;

import android.support.v4.media.session.PlaybackStateCompat;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class jb {
    static ja a;
    static long b;

    private jb() {
    }

    static ja a() {
        synchronized (jb.class) {
            if (a != null) {
                ja jaVar = a;
                a = jaVar.f;
                jaVar.f = null;
                b -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                return jaVar;
            }
            return new ja();
        }
    }

    static void a(ja jaVar) {
        if (jaVar.f != null || jaVar.g != null) {
            throw new IllegalArgumentException();
        }
        if (jaVar.d) {
            return;
        }
        synchronized (jb.class) {
            if (b + PlaybackStateCompat.ACTION_PLAY_FROM_URI > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                return;
            }
            b += PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            jaVar.f = a;
            jaVar.c = 0;
            jaVar.b = 0;
            a = jaVar;
        }
    }
}
