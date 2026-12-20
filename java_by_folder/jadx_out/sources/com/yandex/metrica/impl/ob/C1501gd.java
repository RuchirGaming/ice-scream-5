package com.yandex.metrica.impl.ob;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import com.yandex.metrica.IMetricaService;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.gd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class C1501gd {
    private static final C1657lz a = new C1657lz();

    public static Intent a(Context context) {
        Intent intent = new Intent(IMetricaService.class.getName(), c(context));
        a(intent);
        return intent;
    }

    public static Intent b(Context context) {
        Intent intentPutExtras = a(context).putExtras(d(context));
        intentPutExtras.setData(intentPutExtras.getData().buildUpon().path("client").appendQueryParameter("pid", String.valueOf(Process.myPid())).appendQueryParameter("psid", Ee.a).build());
        return intentPutExtras.setPackage(context.getApplicationContext().getPackageName());
    }

    private static Uri c(Context context) {
        return new Uri.Builder().scheme("metrica").authority(context.getPackageName()).build();
    }

    private static Bundle d(Context context) {
        try {
            Bundle bundle = a.a(context, context.getPackageName(), 128).metaData;
            return bundle == null ? new Bundle() : bundle;
        } catch (Throwable unused) {
            return new Bundle();
        }
    }

    public static void a(Intent intent) {
        if (C1818sd.b(11)) {
            intent.addFlags(32);
        }
    }
}
