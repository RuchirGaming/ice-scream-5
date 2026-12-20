package androidx.work.impl.utils;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class SynchronousExecutor implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        runnable.run();
    }
}
