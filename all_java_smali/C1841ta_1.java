package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ta, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1841ta {
    public File a(Context context, String str) {
        return context.getDatabasePath(str);
    }

    public File b(Context context, String str) {
        return new File(context.getNoBackupFilesDir(), str);
    }

    public File c(Context context) {
        return Ia.a() ? context.getNoBackupFilesDir() : context.getFilesDir();
    }

    public File a(Context context) {
        return new File(c(context), "appmetrica_crashes");
    }

    public File a(String str) {
        return new File(str);
    }

    public File b(Context context) {
        return new File(c(context), "YandexMetricaNativeCrashes");
    }

    public File a(File file, String str) {
        return new File(file, str);
    }

    public File c(Context context, String str) {
        return new File(c(context), str);
    }
}
