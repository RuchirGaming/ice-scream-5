package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class arn {
    private AtomicInteger a;
    private final Map<String, Queue<arm<?>>> b;
    private final Set<arm<?>> c;
    private final PriorityBlockingQueue<arm<?>> d;
    private final PriorityBlockingQueue<arm<?>> e;
    private final arf f;
    private final arj g;
    private final arp h;
    private ark[] i;
    private arg j;
    private List<Object> k;

    public interface a {
        boolean a(arm<?> armVar);
    }

    private arn(arf arfVar, arj arjVar, int i, arp arpVar) {
        this.a = new AtomicInteger();
        this.b = new HashMap();
        this.c = new HashSet();
        this.d = new PriorityBlockingQueue<>();
        this.e = new PriorityBlockingQueue<>();
        this.k = new ArrayList();
        this.f = arfVar;
        this.g = arjVar;
        this.i = new ark[i];
        this.h = arpVar;
    }

    public arn(arf arfVar, arj arjVar, int i) {
        this(arfVar, arjVar, i, new ari(new Handler(Looper.getMainLooper())));
    }

    public final void a(a aVar) {
        synchronized (this.c) {
            for (arm<?> armVar : this.c) {
                if (aVar.a(armVar)) {
                    armVar.i();
                }
            }
        }
    }

    public final void a(final Object obj) {
        if (obj == null) {
            throw new IllegalArgumentException("Cannot cancelAll with a null tag");
        }
        a(new a() { // from class: com.yandex.mobile.ads.impl.arn.1
            @Override // com.yandex.mobile.ads.impl.arn.a
            public final boolean a(arm<?> armVar) {
                return armVar.e() == obj;
            }
        });
    }

    public final <T> arm<T> a(arm<T> armVar) {
        armVar.a(this);
        synchronized (this.c) {
            this.c.add(armVar);
        }
        armVar.b(this.a.incrementAndGet());
        if (!armVar.m()) {
            this.e.add(armVar);
            return armVar;
        }
        synchronized (this.b) {
            String strB = armVar.b();
            if (this.b.containsKey(strB)) {
                Queue<arm<?>> linkedList = this.b.get(strB);
                if (linkedList == null) {
                    linkedList = new LinkedList<>();
                }
                linkedList.add(armVar);
                this.b.put(strB, linkedList);
                if (arr.b) {
                    arr.a("Request for cacheKey=%s is in flight, putting on hold.", strB);
                }
            } else {
                this.b.put(strB, null);
                this.d.add(armVar);
            }
        }
        return armVar;
    }

    final <T> void b(arm<T> armVar) {
        synchronized (this.c) {
            this.c.remove(armVar);
        }
        synchronized (this.k) {
            Iterator<Object> it = this.k.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        if (armVar.m()) {
            synchronized (this.b) {
                String strB = armVar.b();
                Queue<arm<?>> queueRemove = this.b.remove(strB);
                if (queueRemove != null) {
                    if (arr.b) {
                        arr.a("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(queueRemove.size()), strB);
                    }
                    this.d.addAll(queueRemove);
                }
            }
        }
    }

    public final void a() {
        arg argVar = this.j;
        if (argVar != null) {
            argVar.a();
        }
        int i = 0;
        while (true) {
            ark[] arkVarArr = this.i;
            if (i >= arkVarArr.length) {
                break;
            }
            if (arkVarArr[i] != null) {
                arkVarArr[i].a();
            }
            i++;
        }
        arg argVar2 = new arg(this.d, this.e, this.f, this.h);
        this.j = argVar2;
        argVar2.start();
        for (int i2 = 0; i2 < this.i.length; i2++) {
            ark arkVar = new ark(this.e, this.g, this.f, this.h);
            this.i[i2] = arkVar;
            arkVar.start();
        }
    }
}
