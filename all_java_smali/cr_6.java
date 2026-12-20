package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: compiled from: TimeOutManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class cr {
    private static final String a = cr.class.getSimpleName();
    private static byte d = -1;
    private cq b;
    private HashMap<Byte, Timer> c = new HashMap<>();

    public cr(cq cqVar) {
        this.b = cqVar;
    }

    public final boolean a(final byte b, long j) {
        if (this.c.containsKey(Byte.valueOf(b))) {
            a(b);
        }
        try {
            Timer timer = new Timer(a);
            this.c.put(Byte.valueOf(b), timer);
            timer.schedule(new TimerTask() { // from class: com.inmobi.media.cr.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    cr.a(cr.this, b);
                }
            }, j);
            return true;
        } catch (OutOfMemoryError unused) {
            ha.a((byte) 1, a, "Could not execute timer due to OutOfMemory.");
            this.b.d(b);
            return false;
        }
    }

    public final void a(byte b) {
        Timer timer = this.c.get(Byte.valueOf(b));
        if (timer != null) {
            timer.cancel();
            this.c.remove(Byte.valueOf(b));
        }
    }

    static /* synthetic */ void a(cr crVar, final byte b) {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.inmobi.media.cr.2
            @Override // java.lang.Runnable
            public final void run() {
                cr.this.b.c(b);
            }
        });
    }
}
