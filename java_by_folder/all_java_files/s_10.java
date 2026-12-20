package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;

/* JADX INFO: compiled from: SecSdkHelperUtil.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class s {
    public static void a(String str) {
        if (TextUtils.isEmpty(str) || !n.h().w()) {
            return;
        }
        q.a().a(str);
    }

    public static String b(String str) {
        if (!n.h().w() || TextUtils.isEmpty(str)) {
            return null;
        }
        return q.a().b();
    }

    public static String c(String str) {
        if (!n.h().w() || TextUtils.isEmpty(i.a(n.a()))) {
            return null;
        }
        return q.a().c(str);
    }

    public static void a() {
        if (!n.h().w() || TextUtils.isEmpty(i.a(n.a()))) {
            return;
        }
        q.a().b("AdShow");
    }
}
