package com.bytedance.sdk.openadsdk.l;

import android.os.SystemClock;
import com.bytedance.sdk.openadsdk.utils.q;

/* JADX INFO: compiled from: DelegateRunnable.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
class b implements Comparable, Runnable {
    private g a;
    private a b;
    private long c;
    private Thread d = null;

    public b(g gVar, a aVar) {
        this.a = null;
        this.b = null;
        this.c = 0L;
        this.a = gVar;
        this.b = aVar;
        this.c = SystemClock.uptimeMillis();
    }

    @Override // java.lang.Runnable
    public void run() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - this.c;
        this.d = Thread.currentThread();
        g gVar = this.a;
        if (gVar != null) {
            gVar.run();
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        a aVar = this.b;
        if (aVar != null) {
            d.a(aVar, j, jUptimeMillis2);
        }
        Object[] objArr = new Object[8];
        objArr[0] = "run: pool  = ";
        a aVar2 = this.b;
        objArr[1] = aVar2 != null ? aVar2.a() : "null";
        objArr[2] = " waitTime =";
        objArr[3] = Long.valueOf(j);
        objArr[4] = " taskCost = ";
        objArr[5] = Long.valueOf(jUptimeMillis2);
        objArr[6] = " name=";
        g gVar2 = this.a;
        objArr[7] = gVar2 != null ? gVar2.b() : "null";
        q.a("DelegateRunnable", objArr);
    }

    public g a() {
        return this.a;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof b) {
            return this.a.compareTo(((b) obj).a());
        }
        return 0;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public boolean equals(Object obj) {
        g gVar;
        return (obj instanceof b) && (gVar = this.a) != null && gVar.equals(((b) obj).a());
    }
}
