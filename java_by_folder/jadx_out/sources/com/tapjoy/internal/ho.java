package com.tapjoy.internal;

import android.content.SharedPreferences;
import android.os.SystemClock;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class ho {
    final ha a;

    @Nullable
    private ScheduledFuture<?> d;
    final AtomicBoolean b = new AtomicBoolean();
    private final Runnable c = new Runnable() { // from class: com.tapjoy.internal.ho.1
        @Override // java.lang.Runnable
        public final void run() {
            if (ho.this.b.compareAndSet(true, false)) {
                gy.a("The session ended");
                ha haVar = ho.this.a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - haVar.c;
                he heVar = haVar.a;
                synchronized (heVar) {
                    long jA = heVar.c.i.a() + jElapsedRealtime;
                    heVar.c.i.a(jA);
                    heVar.b.i = Long.valueOf(jA);
                }
                ew.a aVarA = haVar.a(ez.APP, "session");
                aVarA.i = Long.valueOf(jElapsedRealtime);
                haVar.a(aVarA);
                haVar.c = 0L;
                he heVar2 = haVar.a;
                long jLongValue = aVarA.e.longValue();
                synchronized (heVar2) {
                    SharedPreferences.Editor editorA = heVar2.c.a();
                    heVar2.c.j.a(editorA, jLongValue);
                    heVar2.c.k.a(editorA, jElapsedRealtime);
                    editorA.apply();
                    heVar2.b.j = Long.valueOf(jLongValue);
                    heVar2.b.k = Long.valueOf(jElapsedRealtime);
                }
                final gz gzVar = haVar.b;
                if (gzVar.b != null) {
                    gzVar.a();
                    new io() { // from class: com.tapjoy.internal.gz.1
                        AnonymousClass1() {
                        }

                        @Override // com.tapjoy.internal.io
                        public final boolean a() {
                            return !gz.this.a.b();
                        }
                    }.run();
                }
                gzVar.a.flush();
                ft.d.notifyObservers();
            }
        }
    };
    private final Runnable e = new Runnable() { // from class: com.tapjoy.internal.ho.2
        @Override // java.lang.Runnable
        public final void run() {
        }
    };

    ho(ha haVar) {
        this.a = haVar;
    }

    final boolean a() {
        c();
        if (!this.b.compareAndSet(false, true)) {
            return false;
        }
        gy.a("New session started");
        this.a.a();
        ft.c.notifyObservers();
        return true;
    }

    final void b() {
        if (this.b.get()) {
            this.c.run();
        }
    }

    private void c() {
        ScheduledFuture<?> scheduledFuture = this.d;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
            this.d = null;
        }
    }
}
