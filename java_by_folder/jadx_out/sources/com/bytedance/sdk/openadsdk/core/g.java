package com.bytedance.sdk.openadsdk.core;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTSecAbs;
import com.bytedance.sdk.openadsdk.utils.aa;
import com.bytedance.sdk.openadsdk.utils.ag;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: GlobalInfo.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class g {
    private static final g r = new g();
    private String a;
    private String b;
    private boolean c;
    private String d;
    private String e;
    private String[] m;
    private TTSecAbs p;
    private String q;
    private com.bytedance.sdk.openadsdk.b.c s;
    private com.bytedance.sdk.openadsdk.core.video.b.c t;
    private AtomicBoolean f = new AtomicBoolean(false);
    private int g = 0;
    private boolean h = true;
    private final Set<Integer> i = Collections.synchronizedSet(new HashSet());
    private boolean j = false;
    private Bitmap k = null;
    private com.bytedance.sdk.openadsdk.utils.b l = new com.bytedance.sdk.openadsdk.utils.b();
    private int n = 0;
    private int o = 0;

    public boolean a() {
        return this.l.a();
    }

    private g() {
        com.bytedance.sdk.openadsdk.k.g.a.a(n.a());
        this.i.add(4);
        Context contextA = n.a();
        if (contextA instanceof Application) {
            ((Application) contextA).registerActivityLifecycleCallbacks(this.l);
        } else {
            if (contextA == null || contextA.getApplicationContext() == null) {
                return;
            }
            ((Application) contextA.getApplicationContext()).registerActivityLifecycleCallbacks(this.l);
        }
    }

    public static g b() {
        return r;
    }

    public boolean c() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "sdk_activate_init", true);
        }
        return aa.a((String) null, n.a()).b("sdk_activate_init", true);
    }

    public void a(boolean z) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "sdk_activate_init", Boolean.valueOf(z));
        }
        aa.a((String) null, n.a()).a("sdk_activate_init", z);
    }

    public String d() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_global_info", "app_id", (String) null);
        }
        return this.a;
    }

    public void a(String str) {
        e(str);
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "app_id", str);
        }
        this.a = str;
    }

    public String e() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_global_info", "name", (String) null);
        }
        return this.b;
    }

    public void b(String str) {
        f(str);
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "name", str);
        }
        this.b = str;
    }

    public void a(int i) {
        if (i == 0 || i == 1) {
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "sdk_coppa", Integer.valueOf(i));
            } else {
                aa.a((String) null, n.a()).a("sdk_coppa", i);
            }
            this.n = i;
        }
    }

    public int f() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "sdk_coppa", 0);
        }
        int iB = aa.a((String) null, n.a()).b("sdk_coppa", 0);
        this.n = iB;
        return iB;
    }

    public int g() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "tt_gdrp", -1);
        }
        return aa.a((String) null, n.a()).b("tt_gdrp", -1);
    }

    public void b(int i) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "tt_gdrp", Integer.valueOf(i));
        } else {
            aa.a((String) null, n.a()).a("tt_gdrp", i);
        }
    }

    public void c(int i) {
        if (i != 0 && i != 1) {
            i = -99;
        }
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "global_coppa", Integer.valueOf(i));
        } else {
            aa.a((String) null, n.a()).a("global_coppa", i);
        }
        this.o = i;
    }

    public int h() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            this.o = com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "global_coppa", -99);
        } else {
            this.o = aa.a((String) null, n.a()).b("global_coppa", -99);
        }
        if (this.o == -99) {
            this.o = f();
        }
        return this.o;
    }

    public boolean i() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "is_paid", false);
        }
        return this.c;
    }

    public void b(boolean z) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "is_paid", Boolean.valueOf(z));
        }
        this.c = z;
    }

    public String j() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_global_info", "keywords", (String) null);
        }
        return this.d;
    }

    public void c(String str) {
        g(str);
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "keywords", str);
        }
        this.d = str;
    }

    public String k() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_global_info", "extra_data", (String) null);
        }
        return this.e;
    }

    public void d(String str) {
        h(str);
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "extra_data", str);
        }
        this.e = str;
    }

    public void d(int i) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "title_bar_theme", Integer.valueOf(i));
        }
        this.g = i;
    }

    public int l() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "title_bar_theme", 0);
        }
        return this.g;
    }

    public void c(boolean z) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "allow_show_notify", Boolean.valueOf(z));
        }
        this.h = z;
    }

    public void m() {
        e(this.a);
        f(this.b);
    }

    private static void e(String str) {
        com.bytedance.sdk.openadsdk.utils.v.a(str, "appid cannot be empty");
    }

    private static void f(String str) {
        com.bytedance.sdk.openadsdk.utils.v.a(str, "name cannot be empty");
    }

    private static void g(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.v.a(str.length() <= 1000, "keyword is super long, the longest is 1000");
    }

    private static void h(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.utils.v.a(str.length() <= 1000, "Data is very long, the longest is 1000");
    }

    public com.bytedance.sdk.openadsdk.b.c n() {
        if (this.s == null) {
            this.s = new com.bytedance.sdk.openadsdk.b.c(10, 8);
        }
        return this.s;
    }

    public com.bytedance.sdk.openadsdk.core.video.b.c o() {
        if (this.t == null) {
            this.t = new com.bytedance.sdk.openadsdk.core.video.b.c(10, 8);
        }
        return this.t;
    }

    public boolean p() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "is_use_texture", false);
        }
        return this.j;
    }

    public void d(boolean z) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "is_use_texture", Boolean.valueOf(z));
        }
        this.j = z;
    }

    public Bitmap q() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            return com.bytedance.sdk.openadsdk.utils.e.a(com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_global_info", "pause_icon", (String) null));
        }
        return this.k;
    }

    public void a(Bitmap bitmap) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            String strA = com.bytedance.sdk.openadsdk.utils.e.a(bitmap);
            if (!TextUtils.isEmpty(strA)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "pause_icon", strA);
            }
        }
        this.k = bitmap;
    }

    public void a(String[] strArr) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b() && strArr != null && strArr.length > 0) {
            StringBuilder sb = new StringBuilder();
            int i = 0;
            for (String str : strArr) {
                if (!TextUtils.isEmpty(str)) {
                    int i2 = i + 1;
                    if (i > 0) {
                        sb.append(",");
                    }
                    sb.append(str);
                    i = i2;
                }
            }
            String string = sb.toString();
            if (!TextUtils.isEmpty(string)) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "need_clear_task_reset", string);
            }
        }
        this.m = strArr;
    }

    public TTSecAbs r() {
        return this.p;
    }

    public void a(TTSecAbs tTSecAbs) {
        this.p = tTSecAbs;
    }

    public boolean s() {
        return "5001121".equals(this.a);
    }

    public boolean t() {
        return "com.union_test.internationad".equals(ag.d());
    }

    public String u() {
        if (!TextUtils.isEmpty(this.q)) {
            return this.q;
        }
        String strA = com.bytedance.sdk.openadsdk.utils.j.a();
        this.q = strA;
        if (!TextUtils.isEmpty(strA)) {
            return this.q;
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        com.bytedance.sdk.openadsdk.utils.j.a(strValueOf);
        this.q = strValueOf;
        return strValueOf;
    }

    private static JSONObject i(String str) {
        String strB;
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            strB = com.bytedance.sdk.openadsdk.multipro.d.a.b("sp_global_info", str, (String) null);
        } else {
            strB = aa.a((String) null, n.a()).b(str, (String) null);
        }
        if (TextUtils.isEmpty(strB)) {
            return null;
        }
        try {
            return new JSONObject(strB);
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", str2);
            jSONObject.put("time", System.currentTimeMillis());
            if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", str, jSONObject.toString());
            } else {
                aa.a((String) null, n.a()).a(str, jSONObject.toString());
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public static String a(String str, long j) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObjectI = i(str);
            if (jSONObjectI == null) {
                return null;
            }
            if (System.currentTimeMillis() - jSONObjectI.getLong("time") <= j) {
                return jSONObjectI.getString("value");
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return null;
    }

    public int v() {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            return com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "global_ccpa", -1);
        }
        return aa.a((String) null, n.a()).b("global_ccpa", -1);
    }

    public void e(int i) {
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            com.bytedance.sdk.openadsdk.multipro.d.a.a("sp_global_info", "global_ccpa", Integer.valueOf(i));
        } else {
            aa.a((String) null, n.a()).a("global_ccpa", i);
        }
    }
}
