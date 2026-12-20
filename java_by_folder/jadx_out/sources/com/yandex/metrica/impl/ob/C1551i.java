package com.yandex.metrica.impl.ob;

import android.os.Debug;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1551i {
    private static final long a = TimeUnit.SECONDS.toMillis(1);
    private final a b;
    private final Handler c = new Handler(Looper.getMainLooper());
    private final Thread d = new b();
    private final AtomicBoolean e = new AtomicBoolean();
    private final Runnable f = new RunnableC1524h(this);

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i$a */
    public interface a {
        void a();
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.i$b */
    private class b extends Thread {
        public b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean z = false;
            int i = 0;
            while (!isInterrupted()) {
                if (!z) {
                    C1551i.this.e.set(false);
                    C1551i.this.c.post(C1551i.this.f);
                    i = 0;
                }
                try {
                    Thread.sleep(C1551i.a);
                    if (C1551i.this.e.get()) {
                        z = false;
                    } else {
                        i++;
                        if (i == 4 && !Debug.isDebuggerConnected()) {
                            C1551i.this.b();
                        }
                        z = true;
                    }
                } catch (InterruptedException unused) {
                    return;
                }
            }
        }
    }

    public C1551i(a aVar) {
        this.b = aVar;
    }

    public void b() {
        this.b.a();
    }

    public void c() {
        try {
            this.d.setName("CR-WatchDog");
        } catch (SecurityException unused) {
        }
        this.d.start();
    }
}
