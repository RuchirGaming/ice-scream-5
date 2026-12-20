package com.google.android.play.core.assetpacks;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class p implements com.google.android.play.core.internal.co<Executor> {
    public static Executor b() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(l.a);
        com.google.android.play.core.internal.br.j(executorServiceNewSingleThreadExecutor);
        return executorServiceNewSingleThreadExecutor;
    }

    @Override // com.google.android.play.core.internal.co
    public final /* bridge */ /* synthetic */ Executor a() {
        return b();
    }
}
