package com.yandex.metrica.impl.ob;

import java.util.Comparator;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.me, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1663me implements Comparator<Thread> {
    final /* synthetic */ C1690ne a;

    C1663me(C1690ne c1690ne) {
        this.a = c1690ne;
    }

    @Override // java.util.Comparator
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compare(Thread thread, Thread thread2) {
        if (thread == thread2) {
            return 0;
        }
        return C1662md.a(thread.getName(), thread2.getName());
    }
}
