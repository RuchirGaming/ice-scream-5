package com.yandex.metrica.impl.ob;

import android.content.Context;
import java.io.File;
import java.util.HashMap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
class Ha extends HashMap<String, Object> {
    final /* synthetic */ File a;
    final /* synthetic */ Context b;

    Ha(File file, Context context) {
        this.a = file;
        this.b = context;
        put("file_name", this.a.getName());
        put("applicationId", this.b.getPackageName());
    }
}
