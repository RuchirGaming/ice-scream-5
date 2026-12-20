package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.Queue;

/* JADX INFO: compiled from: BackgroundRunnable.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class t<T> implements Runnable {
    private static final String a = t.class.getSimpleName();
    private Handler b = new Handler(Looper.getMainLooper());
    private byte c;
    WeakReference<T> f;

    public abstract void a();

    protected t(T t, byte b) {
        this.c = (byte) -1;
        this.c = b;
        this.f = new WeakReference<>(t);
    }

    @Override // java.lang.Runnable
    public final void run() {
        a();
        this.b.post(new Runnable() { // from class: com.inmobi.media.t.1
            @Override // java.lang.Runnable
            public final void run() {
                T t = t.this.f.get();
                if (t != null) {
                    gw gwVarA = gw.a();
                    int iHashCode = t.hashCode();
                    Queue<t> queue = gwVarA.a.get(iHashCode);
                    if (queue != null) {
                        queue.poll();
                        t tVarPeek = queue.peek();
                        if (queue.size() > 0 && tVarPeek != null) {
                            gwVarA.a(tVarPeek);
                        }
                        if (queue.size() == 0) {
                            gwVarA.a.remove(iHashCode);
                        }
                    }
                }
            }
        });
    }

    public void b() {
        ha.a((byte) 1, a, "Could not execute runnable due to OutOfMemory.");
        T t = this.f.get();
        if (t != null) {
            gw.a().a(t.hashCode());
        }
    }
}
