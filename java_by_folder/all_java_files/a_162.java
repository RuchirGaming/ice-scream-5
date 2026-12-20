package com.bytedance.sdk.openadsdk.i;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.c;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.i.a.b;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: compiled from: StatsLogManager.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a {
    private static volatile a a;
    private ExecutorService b = Executors.newFixedThreadPool(5);

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(b bVar) {
        return bVar == null;
    }

    private a() {
    }

    public static a a() {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a();
                }
            }
        }
        return a;
    }

    public void a(b bVar) {
        if (g(bVar)) {
            return;
        }
        bVar.a(System.currentTimeMillis() / 1000);
        n.i().a(bVar);
    }

    public void b(b bVar) {
        if (g(bVar)) {
            return;
        }
        bVar.a("express_ad_render");
        bVar.a(System.currentTimeMillis() / 1000);
        n.i().a(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str, int i) {
        c cVarA = c.a(n.a());
        int iB = cVarA.b(str, 0);
        boolean z = (iB & 2) == 0 || (iB & 1) != i;
        if (z) {
            cVarA.a(str, i + 2);
        }
        return z;
    }

    public void c(final b bVar) {
        if (g(bVar)) {
            return;
        }
        this.b.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.i.a.1
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.g(bVar) || !a.this.a(bVar.e(), 1)) {
                    return;
                }
                bVar.a("reg_creative");
                n.i().a(bVar);
            }
        });
    }

    public void d(final b bVar) {
        if (g(bVar)) {
            return;
        }
        this.b.execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.i.a.2
            @Override // java.lang.Runnable
            public void run() {
                if (a.this.g(bVar) || !a.this.a(bVar.e(), 0)) {
                    return;
                }
                bVar.a("no_reg_creative");
                n.i().a(bVar);
            }
        });
    }

    public void e(b bVar) {
        if (g(bVar)) {
            return;
        }
        bVar.a("load_icon_error");
        n.i().a(bVar);
    }

    public void f(b bVar) {
        if (g(bVar)) {
            return;
        }
        bVar.a("show_backup_endcard");
        bVar.a(System.currentTimeMillis() / 1000);
        n.i().a(bVar);
    }

    public void a(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_url", str);
        } catch (Throwable unused) {
        }
        n.i().a(b.b().a("click_playable_test_tool").b(jSONObject.toString()), false);
    }

    public void b(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_url", str);
        } catch (Throwable unused) {
        }
        n.i().a(b.b().a("close_playable_test_tool").b(jSONObject.toString()), false);
    }

    public void a(String str, int i, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("playable_url", str);
            jSONObject.put("error_code", i);
            jSONObject.put("error_message", str2);
        } catch (Throwable unused) {
        }
        n.i().a(b.b().a("use_playable_test_tool_error").b(jSONObject.toString()), false);
    }

    public void a(long j, long j2, int i) {
        long j3 = j2 - j;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("starttime", j);
            jSONObject.put("endtime", j2);
            jSONObject.put("start_type", i);
        } catch (Throwable unused) {
        }
        n.i().a(b.b().a("general_label").h(j3 + "").b(jSONObject.toString()), false);
    }

    public void a(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        n.i().a(b.b().a(str).b(jSONObject.toString()), false);
    }
}
