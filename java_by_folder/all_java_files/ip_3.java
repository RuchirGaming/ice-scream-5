package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: compiled from: Task.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ip {
    private static final Object a = new Object();
    private final Handler b;

    /* JADX INFO: compiled from: Task.java */
    static class a {
        static final ip a = new ip(0);
    }

    /* synthetic */ ip(byte b) {
        this();
    }

    private ip() {
        this.b = new Handler(Looper.getMainLooper());
    }

    public static ip a() {
        return a.a;
    }

    public final void a(Runnable runnable) {
        this.b.post(runnable);
    }
}
