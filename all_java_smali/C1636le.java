package com.yandex.metrica.impl.ob;

import android.os.Looper;
import java.util.Map;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.le, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1636le implements C1690ne.a {
    C1636le() {
    }

    @Override // com.yandex.metrica.impl.ob.C1690ne.a
    public Map<Thread, StackTraceElement[]> a() {
        return Thread.getAllStackTraces();
    }

    @Override // com.yandex.metrica.impl.ob.C1690ne.a
    public Thread b() {
        return Looper.getMainLooper().getThread();
    }
}
