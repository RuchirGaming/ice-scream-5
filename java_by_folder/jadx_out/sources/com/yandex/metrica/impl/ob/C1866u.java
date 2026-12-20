package com.yandex.metrica.impl.ob;

import android.app.ActivityManager;
import android.app.usage.UsageStatsManager;
import android.content.Context;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1866u {
    private final Context a;
    private final C1711o b;

    public C1866u(Context context) {
        this(context, new C1711o());
    }

    private r b() {
        return new r((r.a) C1818sd.a(new C1840t(this), (UsageStatsManager) this.a.getSystemService("usagestats"), "getting app standby bucket", "usageStatsManager"), (Boolean) C1818sd.a(new C1814s(this), (ActivityManager) this.a.getSystemService("activity"), "getting is background restricted", "activityManager"));
    }

    C1866u(Context context, C1711o c1711o) {
        this.a = context;
        this.b = c1711o;
    }

    public r a() {
        if (C1818sd.a(28)) {
            return b();
        }
        return null;
    }
}
