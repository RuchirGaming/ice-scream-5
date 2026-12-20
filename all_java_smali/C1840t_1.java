package com.yandex.metrica.impl.ob;

import android.app.usage.UsageStatsManager;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1840t implements InterfaceC1683my<UsageStatsManager, r.a> {
    final /* synthetic */ C1866u a;

    C1840t(C1866u c1866u) {
        this.a = c1866u;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public r.a apply(UsageStatsManager usageStatsManager) {
        return this.a.b.a(usageStatsManager.getAppStandbyBucket());
    }
}
