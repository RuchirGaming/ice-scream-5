package com.yandex.metrica.impl.ob;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Zl implements _l, InterfaceC1349am {
    private final Set<Integer> a;
    private AtomicLong b;

    public Zl(Hi hi) {
        HashSet hashSet = new HashSet();
        this.a = hashSet;
        hashSet.add(Integer.valueOf(C1789ra.a.EVENT_TYPE_FIRST_ACTIVATION.b()));
        this.a.add(Integer.valueOf(C1789ra.a.EVENT_TYPE_APP_UPDATE.b()));
        this.a.add(Integer.valueOf(C1789ra.a.EVENT_TYPE_INIT.b()));
        this.a.add(Integer.valueOf(C1789ra.a.EVENT_TYPE_IDENTITY.b()));
        this.a.add(Integer.valueOf(C1789ra.a.EVENT_TYPE_SEND_REFERRER.b()));
        hi.a(this);
        this.b = new AtomicLong(hi.a(this.a));
    }

    @Override // com.yandex.metrica.impl.ob._l
    public boolean a() {
        return this.b.get() > 0;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1349am
    public void b(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.a.contains(Integer.valueOf(it.next().intValue()))) {
                i++;
            }
        }
        this.b.addAndGet(-i);
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1349am
    public void a(List<Integer> list) {
        Iterator<Integer> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (this.a.contains(Integer.valueOf(it.next().intValue()))) {
                i++;
            }
        }
        this.b.addAndGet(i);
    }
}
