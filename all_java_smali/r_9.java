package com.bytedance.sdk.openadsdk.core;

import android.net.wifi.WifiInfo;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SecSdkHelperInner.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class r {
    private static r a;
    private volatile boolean c = false;
    private String d = null;
    private AtomicBoolean e = new AtomicBoolean(true);
    private com.pgl.sys.ces.d.b b = com.pgl.sys.ces.d.c.a(n.a(), "df979cdb-05a7-448c-bece-92d5005a1247", 0, d());

    private r() {
        if (TextUtils.isEmpty(g.b().d())) {
            return;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("app_id", g.b().d());
        this.b.setCustomInfo(map);
    }

    private com.pgl.sys.ces.d.a d() {
        return new com.pgl.sys.ces.d.a() { // from class: com.bytedance.sdk.openadsdk.core.r.1
            @Override // com.pgl.sys.ces.d.a
            public WifiInfo a() {
                return null;
            }
        };
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.d = str;
        try {
            this.b.setParams(str, null);
            if (TextUtils.isEmpty(g.b().d())) {
                return;
            }
            HashMap<String, Object> map = new HashMap<>();
            map.put("app_id", g.b().d());
            this.b.setCustomInfo(map);
        } catch (Throwable unused) {
            this.e.set(false);
        }
    }

    public static r a() {
        if (a == null) {
            synchronized (r.class) {
                if (a == null) {
                    a = new r();
                }
            }
        }
        return a;
    }

    public void b(String str) {
        if (this.c) {
            return;
        }
        try {
            this.b.reportNow(str);
            this.c = true;
        } catch (Throwable unused) {
            this.e.set(false);
        }
    }

    public String b() {
        String strPullSg;
        try {
            try {
                strPullSg = this.b.pullSg();
            } catch (Throwable unused) {
                this.e.set(false);
                strPullSg = "";
            }
            if (d(strPullSg)) {
                return strPullSg.toUpperCase();
            }
            String strA = com.bytedance.sdk.openadsdk.utils.d.a(n.a());
            return d(strA) ? strA.toUpperCase() : "";
        } catch (Exception unused2) {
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
        try {
            return this.b.pullVer(strA);
        } catch (Throwable unused) {
            this.e.set(false);
            return "";
        }
    }

    public boolean c() {
        return this.e.get();
    }
}
