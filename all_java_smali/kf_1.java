package com.yandex.mobile.ads.impl;

import android.os.Build;
import android.text.TextUtils;
import com.yodo1.mas.mediation.yodo1.BuildConfig;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class kf implements kg {
    kf() {
    }

    @Override // com.yandex.mobile.ads.impl.kg
    public final String a() {
        String property;
        try {
            property = System.getProperty("http.agent");
        } catch (Exception unused) {
            property = null;
        }
        if (!TextUtils.isEmpty(property)) {
            return property;
        }
        StringBuilder sb = new StringBuilder(64);
        sb.append("Dalvik/");
        sb.append(b());
        sb.append(" (Linux; U; Android ");
        String str = Build.VERSION.RELEASE;
        if (str.length() <= 0) {
            str = "1.0";
        }
        sb.append(str);
        if ("REL".equals(Build.VERSION.CODENAME)) {
            String str2 = Build.MODEL;
            if (str2.length() > 0) {
                sb.append("; ");
                sb.append(str2);
            }
        }
        String str3 = Build.ID;
        if (str3.length() > 0) {
            sb.append(" Build/");
            sb.append(str3);
        }
        sb.append(")");
        return sb.toString();
    }

    private static String b() {
        String property;
        try {
            property = System.getProperty("java.vm.version");
        } catch (Exception unused) {
            property = null;
        }
        return TextUtils.isEmpty(property) ? BuildConfig.SDK_VERSION_NAME : property;
    }
}
