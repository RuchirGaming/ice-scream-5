package com.tapjoy.internal;

import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class gz implements Runnable {
    final hn a;
    by b;
    private final Object c;
    private final Thread d;
    private boolean e;

    public gz(File file) {
        hn hnVar = new hn(file);
        this.a = hnVar;
        this.c = hnVar;
        Integer.valueOf(hnVar.a());
        Thread thread = new Thread(this, "5Rocks");
        this.d = thread;
        thread.start();
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        while (true) {
            long j = 0;
            while (this.b != null && this.a.a() > 0 && j <= 0) {
                try {
                    if (this.a.a() > 10000) {
                        this.a.a(this.a.a() - 10000);
                    }
                    ew ewVarB = this.a.b(0);
                    if (ewVarB == null) {
                        break;
                    }
                    fi fiVar = ewVarB.w;
                    if (fiVar != null && fiVar.G == null) {
                        hp.c.await(3L, TimeUnit.SECONDS);
                    }
                    if (!u.c()) {
                        hp.b.await(3L, TimeUnit.SECONDS);
                    }
                    long jMin = (this.e || ewVarB.n == ez.APP || this.a.a() >= 100 || ewVarB.p.longValue() > System.currentTimeMillis()) ? 0L : Math.min(Math.max((ewVarB.p.longValue() + DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS) - System.currentTimeMillis(), 0L), DefaultLoadErrorHandlingPolicy.DEFAULT_TRACK_BLACKLIST_MS);
                    if (jMin <= 0) {
                        im imVar = new im();
                        imVar.a(ewVarB);
                        for (int i2 = 1; i2 < 100 && i2 < this.a.a(); i2++) {
                            ew ewVarB2 = this.a.b(i2);
                            if (ewVarB2 == null || !imVar.a(ewVarB2)) {
                                break;
                            }
                        }
                        i++;
                        try {
                            Integer.valueOf(imVar.g());
                            Integer.valueOf(i);
                            this.b.a(imVar);
                            this.a.a(imVar.g());
                            try {
                                Integer.valueOf(imVar.g());
                                j = jMin;
                                i = 0;
                            } catch (Exception unused) {
                                i = 0;
                                Integer.valueOf(imVar.g());
                                j = 300000;
                            }
                        } catch (Exception unused2) {
                        }
                    } else {
                        j = jMin;
                    }
                } catch (InterruptedException | Exception unused3) {
                    return;
                }
            }
            this.a.flush();
            a(j);
        }
    }

    private void a(long j) {
        if (j > 0) {
            synchronized (this.c) {
                this.e = false;
                Long.valueOf(j);
                this.c.wait(j);
            }
            return;
        }
        synchronized (this.c) {
            this.e = false;
            if (this.b == null || this.a.b()) {
                this.c.wait();
            }
        }
    }

    final void a(boolean z) {
        synchronized (this.c) {
            this.e = z;
            this.c.notify();
        }
    }

    public final void a() {
        if (this.b == null || this.a.b()) {
            return;
        }
        a(true);
    }
}
