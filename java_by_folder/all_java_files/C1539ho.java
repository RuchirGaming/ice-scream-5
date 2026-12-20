package com.yandex.metrica.impl.ob;

import android.net.Uri;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ho, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1539ho extends AbstractC1485fo {
    public C1539ho(String str) {
        super(a(str));
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        Uri uri = Uri.parse(str);
        return "http".equals(uri.getScheme()) ? uri.buildUpon().scheme("https").build().toString() : str;
    }

    @Override // com.yandex.metrica.impl.ob.AbstractC1485fo
    public boolean b() {
        return true;
    }
}
