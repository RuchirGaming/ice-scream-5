package com.bytedance.sdk.openadsdk.preload.geckox.utils;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: IOSerialExecutor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class f implements Executor {
    private static volatile f a;
    private ExecutorService b = com.bytedance.sdk.openadsdk.l.e.a();

    private f() {
    }

    public static f a() {
        if (a == null) {
            synchronized (f.class) {
                if (a == null) {
                    a = new f();
                }
            }
        }
        return a;
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        this.b.execute(runnable);
    }
}
