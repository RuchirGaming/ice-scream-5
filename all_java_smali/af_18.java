package com.my.target;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public abstract class af {
    private static final Executor v = Executors.newSingleThreadExecutor();
    private static final Executor w = Executors.newSingleThreadExecutor();
    private static final Executor x = new Executor() { // from class: com.my.target.af.1
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            af.handler.post(runnable);
        }
    };
    private static final Handler handler = new Handler(Looper.getMainLooper());

    public static void a(Runnable runnable) {
        v.execute(runnable);
    }

    public static void b(Runnable runnable) {
        w.execute(runnable);
    }

    public static void c(Runnable runnable) {
        x.execute(runnable);
    }

    public static boolean isMainThread() {
        return Looper.myLooper() == Looper.getMainLooper();
    }
}
