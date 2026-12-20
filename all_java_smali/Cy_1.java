package com.yandex.metrica.impl.ob;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Cy implements Executor {
    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }
}
