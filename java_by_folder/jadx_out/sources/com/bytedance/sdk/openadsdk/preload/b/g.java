package com.bytedance.sdk.openadsdk.preload.b;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: ParallelInterceptor.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class g<T> extends d<List<T>, T> {
    private Executor d;

    @Override // com.bytedance.sdk.openadsdk.preload.b.d
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Object a_(final b<T> bVar, List<T> list) throws Throwable {
        final CountDownLatch countDownLatch = new CountDownLatch(list.size());
        final CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        final CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        for (final T t : list) {
            this.d.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.preload.b.g.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        try {
                            try {
                                copyOnWriteArrayList.add(bVar.a(t));
                            } catch (Throwable th) {
                                copyOnWriteArrayList2.add(th);
                                g.this.d(th);
                            }
                        } catch (i.a e) {
                            Throwable cause = e.getCause();
                            copyOnWriteArrayList2.add(cause);
                            g.this.d(cause);
                        }
                    } finally {
                        countDownLatch.countDown();
                    }
                }
            });
        }
        countDownLatch.await();
        if (copyOnWriteArrayList2.isEmpty()) {
            return copyOnWriteArrayList;
        }
        throw new com.bytedance.sdk.openadsdk.preload.b.a.a(copyOnWriteArrayList2);
    }

    @Override // com.bytedance.sdk.openadsdk.preload.b.d
    protected void a(Object... objArr) {
        super.a(objArr);
        if (objArr != null) {
            if (objArr.length != 1) {
                throw new IllegalArgumentException("ParallelInterceptor only need one param");
            }
            if (!(objArr[0] instanceof Executor)) {
                throw new IllegalArgumentException("ParallelInterceptor args must be instance of Executor");
            }
            this.d = (Executor) objArr[0];
            return;
        }
        this.d = com.bytedance.sdk.openadsdk.l.e.a();
    }
}
