package com.yandex.metrica.impl.ob;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ne, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1690ne {
    private final a a;
    private final InterfaceC1575iy<Thread, StackTraceElement[], C1720oi> b;
    private final Vx c;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ne$a */
    interface a {
        Map<Thread, StackTraceElement[]> a();

        Thread b();
    }

    public C1690ne() {
        this(new C1636le(), new C1609ke(), L.d().f());
    }

    private C1720oi b(Thread thread) {
        StackTraceElement[] stackTrace;
        try {
            stackTrace = thread.getStackTrace();
        } catch (SecurityException unused) {
            stackTrace = null;
        }
        return this.b.apply(thread, stackTrace);
    }

    public C1559ii a() {
        Thread threadB = this.a.b();
        return new C1559ii(b(threadB), a(threadB, null), this.c.a());
    }

    C1690ne(a aVar, InterfaceC1575iy<Thread, StackTraceElement[], C1720oi> interfaceC1575iy, Vx vx) {
        this.a = aVar;
        this.b = interfaceC1575iy;
        this.c = vx;
    }

    public List<C1720oi> a(Thread thread) {
        Thread threadB = this.a.b();
        List<C1720oi> listA = a(threadB, thread);
        if (thread != threadB) {
            listA.add(0, b(threadB));
        }
        return listA;
    }

    private List<C1720oi> a(Thread thread, Thread thread2) {
        Map<Thread, StackTraceElement[]> mapA;
        ArrayList arrayList = new ArrayList();
        TreeMap treeMap = new TreeMap(new C1663me(this));
        try {
            mapA = this.a.a();
        } catch (SecurityException unused) {
            mapA = null;
        }
        if (mapA != null) {
            treeMap.putAll(mapA);
        }
        if (thread2 != null) {
            treeMap.remove(thread2);
        }
        for (Map.Entry entry : treeMap.entrySet()) {
            Thread thread3 = (Thread) entry.getKey();
            if (thread3 != thread && thread3 != thread2) {
                arrayList.add(this.b.apply(thread3, (StackTraceElement[]) entry.getValue()));
            }
        }
        return arrayList;
    }
}
