package com.inmobi.media;

import java.util.HashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: EventSubmitter.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class fy {
    private static final String a = fy.class.getSimpleName();
    private static ScheduledExecutorService b;

    /* JADX INFO: compiled from: EventSubmitter.java */
    static class a {
        static final fy a = new fy(0);
    }

    /* synthetic */ fy(byte b2) {
        this();
    }

    public static fy a() {
        return a.a;
    }

    private fy() {
        b = Executors.newSingleThreadScheduledExecutor();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final void a(final fw fwVar, final String str, final int i, final int i2, final long j, final hy hyVar, final fz fzVar, final boolean z) {
        if (!hb.a() || !gu.j()) {
            fzVar.a(fwVar, false);
            return;
        }
        final gh ghVar = new gh("POST", str, hyVar);
        HashMap map = new HashMap();
        map.put("payload", fwVar.b);
        ghVar.c(map);
        int i3 = i - i2;
        if (i3 > 0) {
            HashMap map2 = new HashMap();
            map2.put("X-im-retry-count", String.valueOf(i3));
            ghVar.a(map2);
        }
        ghVar.w = false;
        ghVar.q = false;
        long jPow = 0;
        if (z) {
            if (i2 != i) {
                jPow = ((long) Math.pow(2.0d, i3)) * j;
            }
        } else if (i2 != i) {
            jPow = j;
        }
        b.schedule(new Runnable() { // from class: com.inmobi.media.fy.1
            @Override // java.lang.Runnable
            public final void run() {
                gi giVarA = new gk(ghVar).a();
                if (giVarA.a()) {
                    if (i2 > 1) {
                        String unused = fy.a;
                        giVarA.b();
                        fy.this.a(fwVar, str, i, i2 - 1, j, hyVar, fzVar, z);
                        return;
                    }
                    fzVar.a(fwVar, true);
                    return;
                }
                fzVar.a(fwVar);
            }
        }, jPow, TimeUnit.SECONDS);
    }
}
