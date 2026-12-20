package com.yandex.metrica.impl.ob;

import android.app.ActivityManager;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1814s implements InterfaceC1683my<ActivityManager, Boolean> {
    final /* synthetic */ C1866u a;

    C1814s(C1866u c1866u) {
        this.a = c1866u;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public Boolean apply(ActivityManager activityManager) throws Throwable {
        return Boolean.valueOf(activityManager.isBackgroundRestricted());
    }
}
