package com.applovin.impl.sdk.utils;

import android.os.Bundle;
import android.text.TextUtils;
import com.vungle.warren.model.ReportDBAdapter;
import java.util.Locale;
import java.util.UUID;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class n {
    private final com.applovin.impl.sdk.k a;
    private String b;
    private final String c;
    private final String d;

    public n(com.applovin.impl.sdk.k kVar) {
        this.a = kVar;
        this.c = a(com.applovin.impl.sdk.c.d.g, (String) com.applovin.impl.sdk.c.e.b(com.applovin.impl.sdk.c.d.f, (Object) null, kVar.J()));
        this.d = a(com.applovin.impl.sdk.c.d.h, (String) kVar.a(com.applovin.impl.sdk.c.b.V));
        a(d());
    }

    private String a(com.applovin.impl.sdk.c.d<String> dVar, String str) {
        String str2 = (String) com.applovin.impl.sdk.c.e.b(dVar, (Object) null, this.a.J());
        if (StringUtils.isValidString(str2)) {
            return str2;
        }
        if (!StringUtils.isValidString(str)) {
            str = UUID.randomUUID().toString().toLowerCase(Locale.US);
        }
        com.applovin.impl.sdk.c.e.a(dVar, str, this.a.J());
        return str;
    }

    public static String a(com.applovin.impl.sdk.k kVar) {
        String str = (String) kVar.a(com.applovin.impl.sdk.c.d.i);
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String strValueOf = String.valueOf(((int) (Math.random() * 100.0d)) + 1);
        kVar.a(com.applovin.impl.sdk.c.d.i, strValueOf);
        return strValueOf;
    }

    private String d() {
        if (!((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dx)).booleanValue()) {
            this.a.b(com.applovin.impl.sdk.c.d.e);
        }
        String str = (String) this.a.a(com.applovin.impl.sdk.c.d.e);
        if (!StringUtils.isValidString(str)) {
            return null;
        }
        this.a.z().b("AppLovinSdk", "Using identifier (" + str + ") from previous session");
        return str;
    }

    public String a() {
        return this.b;
    }

    public void a(String str) {
        if (((Boolean) this.a.a(com.applovin.impl.sdk.c.b.dx)).booleanValue()) {
            this.a.a(com.applovin.impl.sdk.c.d.e, str);
        }
        this.b = str;
        Bundle bundle = new Bundle();
        bundle.putString(ReportDBAdapter.ReportColumns.COLUMN_USER_ID, StringUtils.emptyIfNull(str));
        bundle.putString("applovin_random_token", c());
        this.a.af().a(bundle, "user_info");
    }

    public String b() {
        return this.c;
    }

    public String c() {
        return this.d;
    }
}
