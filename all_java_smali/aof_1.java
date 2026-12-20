package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class aof {
    private final String a;
    private final PackageManager b;

    public aof(Context context) {
        this.a = context.getPackageName();
        this.b = context.getPackageManager();
    }

    public final boolean a(String str) {
        try {
            return this.b.checkPermission(str, this.a) == 0;
        } catch (Exception unused) {
        }
    }

    public final boolean a(Intent intent) {
        List<ResolveInfo> listQueryIntentActivities = this.b.queryIntentActivities(intent, 0);
        return (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty()) ? false : true;
    }
}
