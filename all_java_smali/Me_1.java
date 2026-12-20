package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.InterfaceC1898vf;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class Me<CU extends InterfaceC1898vf> implements Xe<CU> {
    private final List<CU> a = new CopyOnWriteArrayList();

    public void a(CU cu) {
        this.a.add(cu);
    }

    public void b(CU cu) {
        this.a.remove(cu);
    }

    public List<CU> a() {
        return this.a;
    }
}
