package com.adcolony.sdk;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
class k0<T> {
    private final List<Callable<T>> a = new ArrayList();
    private boolean b = false;

    interface a<T> extends Callable<T> {
        T a();
    }

    k0() {
    }

    void a(Callable<T> callable) {
        if (this.b) {
            return;
        }
        this.a.add(callable);
    }

    List<T> a() {
        return a(-1L);
    }

    List<T> a(long j) {
        List<Future<T>> listInvokeAll;
        this.b = true;
        ArrayList arrayList = new ArrayList();
        ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(this.a.size());
        ArrayList arrayList2 = new ArrayList();
        try {
            if (j > 0) {
                listInvokeAll = executorServiceNewFixedThreadPool.invokeAll(this.a, j, TimeUnit.MILLISECONDS);
            } else {
                listInvokeAll = executorServiceNewFixedThreadPool.invokeAll(this.a);
            }
            arrayList2.addAll(listInvokeAll);
            executorServiceNewFixedThreadPool.shutdownNow();
        } catch (Exception unused) {
        }
        for (int i = 0; i < arrayList2.size(); i++) {
            Future future = (Future) arrayList2.get(i);
            if (!future.isCancelled()) {
                try {
                    arrayList.add(future.get());
                } catch (Exception unused2) {
                }
            } else if (this.a.get(i) instanceof a) {
                arrayList.add(((a) this.a.get(i)).a());
            }
        }
        return arrayList;
    }
}
