package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTSecAbs;

/* JADX INFO: compiled from: SecSdkHelper.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class q {
    private static q a;
    private static r b;
    private volatile boolean c = false;
    private volatile boolean d = false;
    private String e = null;
    private String f = null;

    private q() {
        if (d() == null) {
            b = r.a();
        }
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        r rVar = b;
        if (rVar != null) {
            rVar.a(str);
        }
        this.e = str;
        if (d() != null) {
            d().NM_setParams(str);
        }
    }

    public static q a() {
        if (a == null) {
            synchronized (q.class) {
                if (a == null) {
                    a = new q();
                }
            }
        }
        return a;
    }

    public void b(String str) {
        r rVar = b;
        if (rVar != null) {
            rVar.b(str);
        }
        if (this.c || d() == null) {
            return;
        }
        d().NM_reportNow(str);
        this.c = true;
    }

    public String b() {
        try {
            if (!TextUtils.isEmpty(this.f)) {
                return this.f;
            }
            String strA = g.a("sdk_app_sha1", 2592000000L);
            this.f = strA;
            if (!TextUtils.isEmpty(strA)) {
                return this.f;
            }
            if (d() != null) {
                this.f = d().NM_pullSg();
            } else if (b != null) {
                this.f = b.b();
            }
            if (d(this.f)) {
                String upperCase = this.f.toUpperCase();
                this.f = upperCase;
                g.a("sdk_app_sha1", upperCase);
                return this.f;
            }
            String strA2 = com.bytedance.sdk.openadsdk.utils.d.a(n.a());
            this.f = strA2;
            if (!d(strA2)) {
                return "";
            }
            String upperCase2 = this.f.toUpperCase();
            this.f = upperCase2;
            g.a("sdk_app_sha1", upperCase2);
            return this.f;
        } catch (Exception unused) {
            return "";
        }
    }

    private boolean d(String str) {
        String[] strArrSplit;
        if (TextUtils.isEmpty(str) || (strArrSplit = str.split(":")) == null || strArrSplit.length < 20) {
            return false;
        }
        for (String str2 : strArrSplit) {
            if (!"00".equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strA = com.bytedance.sdk.openadsdk.utils.i.a(str);
        if (TextUtils.isEmpty(strA)) {
            return "";
        }
        if (d() != null) {
            return d().NM_pullVer(strA);
        }
        r rVar = b;
        return rVar != null ? rVar.c(str) : "";
    }

    private TTSecAbs d() {
        return g.b().r();
    }

    public boolean c() {
        return b.c();
    }
}
