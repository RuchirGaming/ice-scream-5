package com.yandex.metrica.impl.ob;

import android.app.ActivityManager;
import java.util.List;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.za, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class C1997za implements InterfaceC1683my<ActivityManager, List<ActivityManager.RunningServiceInfo>> {
    final /* synthetic */ Aa a;

    C1997za(Aa aa) {
        this.a = aa;
    }

    @Override // com.yandex.metrica.impl.ob.InterfaceC1683my
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public List<ActivityManager.RunningServiceInfo> apply(ActivityManager activityManager) throws Throwable {
        return activityManager.getRunningServices(Integer.MAX_VALUE);
    }
}
