package com.yandex.metrica.impl.ob;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ov implements Bw {
    private final Bundle a;

    Ov(Context context) {
        this(context, new C1657lz());
    }

    @Override // com.yandex.metrica.impl.ob.Bw
    public Bundle a(Activity activity) {
        return this.a;
    }

    Ov(Context context, C1657lz c1657lz) {
        ApplicationInfo applicationInfoA = c1657lz.a(context, context.getPackageName(), 128);
        if (applicationInfoA != null) {
            this.a = applicationInfoA.metaData;
        } else {
            this.a = null;
        }
    }
}
