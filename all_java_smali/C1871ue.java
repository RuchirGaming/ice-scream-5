package com.yandex.metrica.impl.ob;

import com.yandex.metrica.impl.ob.C1793re;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ue, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1871ue<T extends C1793re> {
    private final InterfaceC1819se<T> a;
    private final InterfaceC1768qe<T> b;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ue$a */
    public static final class a<T extends C1793re> {
        final InterfaceC1819se<T> a;
        InterfaceC1768qe<T> b;

        a(InterfaceC1819se<T> interfaceC1819se) {
            this.a = interfaceC1819se;
        }

        public a<T> a(InterfaceC1768qe<T> interfaceC1768qe) {
            this.b = interfaceC1768qe;
            return this;
        }

        public C1871ue<T> a() {
            return new C1871ue<>(this);
        }
    }

    final boolean a(C1793re c1793re) {
        InterfaceC1768qe<T> interfaceC1768qe = this.b;
        if (interfaceC1768qe == null) {
            return false;
        }
        return interfaceC1768qe.a(c1793re);
    }

    public void b(C1793re c1793re) {
        this.a.a(c1793re);
    }

    private C1871ue(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
    }

    public static <T extends C1793re> a<T> a(InterfaceC1819se<T> interfaceC1819se) {
        return new a<>(interfaceC1819se);
    }
}
