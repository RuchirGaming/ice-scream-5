package com.yandex.metrica.impl.ob;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.dy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1441dy implements InterfaceC1468ey {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1468ey
    public long a() {
        return System.currentTimeMillis();
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1468ey
    public long b() {
        return System.currentTimeMillis() / 1000;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1468ey
    public long c() {
        return SystemClock.elapsedRealtime();
    }

    public long d() {
        return System.nanoTime();
    }
}
