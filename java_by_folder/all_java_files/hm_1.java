package com.tapjoy.internal;

import android.os.SystemClock;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class hm {
    protected static a a;
    private static hm b;

    protected abstract void a(a aVar);

    protected abstract boolean b();

    public static class a {
        public final String a;
        public final String b;
        public final long c = SystemClock.elapsedRealtime();
        public final fj d = new fj(DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS);

        public a(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public static void a(hm hmVar) {
        synchronized (hm.class) {
            b = hmVar;
            a aVar = a;
            if (aVar != null) {
                a = null;
                hmVar.a(aVar);
            }
        }
    }

    public static void a(String str, String str2) {
        synchronized (hm.class) {
            a aVar = new a(str, str2);
            if (b != null) {
                a = null;
                b.a(aVar);
            } else {
                a = aVar;
            }
        }
    }

    public static boolean c() {
        hm hmVar = b;
        if (hmVar != null && hmVar.b()) {
            return true;
        }
        a aVar = a;
        return (aVar == null || aVar.d.a()) ? false : true;
    }
}
