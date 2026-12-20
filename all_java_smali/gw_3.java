package com.inmobi.media;

import android.util.SparseArray;
import java.util.LinkedList;
import java.util.Queue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AdExecutorService.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class gw {
    private static final String b = gw.class.getSimpleName();
    public SparseArray<Queue<t>> a;
    private final ExecutorService c;
    private byte d;

    /* JADX INFO: compiled from: AdExecutorService.java */
    static class a {
        static final gw a = new gw(0);
    }

    /* synthetic */ gw(byte b2) {
        this();
    }

    private gw() {
        this.d = (byte) -1;
        this.a = new SparseArray<>();
        ez ezVar = (ez) fb.a("ads", gu.f(), null);
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(ezVar.maxPoolSize, ezVar.maxPoolSize, 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new gz(b + "-AD"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.c = threadPoolExecutor;
    }

    public static gw a() {
        return a.a;
    }

    public final void a(int i, t tVar) {
        Queue<t> linkedList = this.a.get(i);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.a.put(i, linkedList);
        }
        linkedList.add(tVar);
        t tVarPeek = linkedList.peek();
        if (linkedList.size() != 1 || tVarPeek == null) {
            return;
        }
        a(tVarPeek);
    }

    public final void a(t tVar) {
        try {
            this.c.execute(tVar);
        } catch (OutOfMemoryError unused) {
            tVar.b();
        }
    }

    public final void a(int i) {
        this.a.remove(i);
        this.a.size();
    }
}
