package com.yandex.metrica.impl.ob;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dm, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1430dm implements _l, InterfaceC1349am {
    private final C1610kf a;
    private AtomicLong b;

    public C1430dm(Hi hi, C1610kf c1610kf) {
        this.a = c1610kf;
        this.b = new AtomicLong(hi.c());
        hi.a(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.yandex.metrica.impl.ob._l
    public boolean a() {
        return this.b.get() >= ((long) ((C1650ls) this.a.a()).O());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1349am
    public void b(List<Integer> list) {
        this.b.addAndGet(-list.size());
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1349am
    public void a(List<Integer> list) {
        this.b.addAndGet(list.size());
    }
}
