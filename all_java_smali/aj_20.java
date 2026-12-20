package com.yandex.mobile.ads.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aj {
    private static final Object a = new Object();
    private static volatile aj b;
    private final List<Executor> c = new ArrayList();
    private final fj d = new fj("YandexMobileAds.BaseController");
    private int e = 0;

    private aj() {
    }

    public static aj a() {
        if (b == null) {
            synchronized (a) {
                if (b == null) {
                    b = new aj();
                }
            }
        }
        return b;
    }

    public final Executor b() {
        Executor executorNewSingleThreadExecutor;
        synchronized (a) {
            if (this.c.size() < 4) {
                executorNewSingleThreadExecutor = Executors.newSingleThreadExecutor(this.d);
                this.c.add(executorNewSingleThreadExecutor);
            } else {
                executorNewSingleThreadExecutor = this.c.get(this.e);
                int i = this.e + 1;
                this.e = i;
                if (i == 4) {
                    this.e = 0;
                }
            }
        }
        return executorNewSingleThreadExecutor;
    }
}
