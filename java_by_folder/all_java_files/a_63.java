package com.bytedance.sdk.adnet.a;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.adnet.c.f;
import com.bytedance.sdk.adnet.core.m;
import com.bytedance.sdk.adnet.d.d;
import com.bytedance.sdk.adnet.d.g;
import com.bytedance.sdk.adnet.d.h;
import com.bytedance.sdk.adnet.d.i;
import com.bytedance.sdk.openadsdk.l.e;
import com.ironsource.sdk.controller.BannerJSAdapter;
import com.tapjoy.TJAdUnitConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: compiled from: AppConfig.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class a implements com.bytedance.sdk.adnet.c.a, i.a {
    private static a b;
    private final boolean c;
    private final Context j;
    private volatile boolean d = false;
    private boolean e = true;
    private boolean f = false;
    private long g = 0;
    private long h = 0;
    private AtomicBoolean i = new AtomicBoolean(false);
    private volatile boolean k = false;
    final i a = new i(Looper.getMainLooper(), this);

    public static a a(Context context) {
        a aVar;
        synchronized (a.class) {
            if (b == null) {
                a aVar2 = new a(context.getApplicationContext(), g.b(context));
                b = aVar2;
                com.bytedance.sdk.adnet.a.a(aVar2);
            }
            aVar = b;
        }
        return aVar;
    }

    private a(Context context, boolean z) {
        this.j = context;
        this.c = z;
    }

    public void a() {
        a(false);
    }

    public synchronized void a(boolean z) {
        if (this.c) {
            d(z);
        } else if (this.g <= 0) {
            try {
                e.b(new com.bytedance.sdk.openadsdk.l.g("adnet tryRefreshConfig") { // from class: com.bytedance.sdk.adnet.a.a.1
                    @Override // java.lang.Runnable
                    public void run() {
                        a.this.b();
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    public static void b(Context context) {
        a aVar = b;
        if (aVar != null) {
            if (g.b(context)) {
                aVar.a(true);
            } else {
                aVar.a();
            }
        }
    }

    synchronized void b() {
        if (System.currentTimeMillis() - this.g > 3600000) {
            this.g = System.currentTimeMillis();
            try {
                if (f.a().e() != null) {
                    f.a().e().b();
                }
            } catch (Exception unused) {
            }
        }
    }

    private void d(boolean z) {
        if (this.f) {
            return;
        }
        if (this.e) {
            this.e = false;
            this.g = 0L;
            this.h = 0L;
        }
        long j = z ? 10800000L : 43200000L;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.g <= j || jCurrentTimeMillis - this.h <= 120000) {
            return;
        }
        boolean zA = com.bytedance.sdk.adnet.d.f.a(this.j);
        if (!this.k || zA) {
            b(zA);
        }
    }

    public boolean b(final boolean z) {
        d.b("TNCManager", "doRefresh: updating state " + this.i.get());
        if (!this.i.compareAndSet(false, true)) {
            d.b("TNCManager", "doRefresh, already running");
            return false;
        }
        if (z) {
            this.h = System.currentTimeMillis();
        }
        e.b(new com.bytedance.sdk.openadsdk.l.g("adnet doRefresh") { // from class: com.bytedance.sdk.adnet.a.a.2
            @Override // java.lang.Runnable
            public void run() {
                a.this.c(z);
            }
        });
        return true;
    }

    @Override // com.bytedance.sdk.adnet.d.i.a
    public void a(Message message) {
        int i = message.what;
        if (i == 101) {
            this.f = false;
            this.g = System.currentTimeMillis();
            d.b("TNCManager", "doRefresh, succ");
            if (this.e) {
                a();
            }
            this.i.set(false);
            return;
        }
        if (i != 102) {
            return;
        }
        this.f = false;
        if (this.e) {
            a();
        }
        d.b("TNCManager", "doRefresh, error");
        this.i.set(false);
    }

    public synchronized void c() {
        if (this.k) {
            return;
        }
        this.k = true;
        long j = this.j.getSharedPreferences("ss_app_config", 0).getLong("last_refresh_time", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (j > jCurrentTimeMillis) {
            j = jCurrentTimeMillis;
        }
        this.g = j;
        if (f.a().e() != null) {
            f.a().e().a();
        }
    }

    @Override // com.bytedance.sdk.adnet.c.a
    public String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            try {
                return f.a().a(str);
            } catch (Throwable unused) {
                return str;
            }
        }
        try {
            if (this.c) {
                c();
            } else {
                b();
            }
            return f.a().a(str);
        } catch (Throwable unused2) {
            return str;
        }
    }

    void c(boolean z) {
        d.b("TNCManager", "doRefresh, actual request");
        c();
        this.f = true;
        if (!z) {
            this.a.sendEmptyMessage(102);
            return;
        }
        try {
            e();
        } catch (Exception unused) {
            this.i.set(false);
        }
    }

    public String[] d() {
        String[] strArrF = com.bytedance.sdk.adnet.a.a().f();
        return (strArrF == null || strArrF.length <= 0) ? new String[0] : strArrF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Object obj) throws Exception {
        JSONObject jSONObject;
        if (obj instanceof String) {
            String str = (String) obj;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            jSONObject = new JSONObject(str);
            if (!BannerJSAdapter.SUCCESS.equals(jSONObject.getString(TJAdUnitConstants.String.MESSAGE))) {
                return false;
            }
        } else {
            jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        }
        if (jSONObject == null) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        synchronized (this) {
            SharedPreferences.Editor editorEdit = this.j.getSharedPreferences("ss_app_config", 0).edit();
            editorEdit.putLong("last_refresh_time", System.currentTimeMillis());
            editorEdit.apply();
        }
        if (f.a().e() == null) {
            return true;
        }
        f.a().e().a(jSONObject2);
        return true;
    }

    private boolean e() {
        String[] strArrD = d();
        if (strArrD != null && strArrD.length != 0) {
            a(0);
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final int i) {
        String[] strArrD = d();
        if (strArrD == null || strArrD.length <= i) {
            b(102);
            return;
        }
        String str = strArrD[i];
        if (TextUtils.isEmpty(str)) {
            b(102);
            return;
        }
        try {
            String strB = b(str);
            if (TextUtils.isEmpty(strB)) {
                b(102);
            } else {
                new com.bytedance.sdk.adnet.b.f(0, strB, new JSONObject(), new m.a<JSONObject>() { // from class: com.bytedance.sdk.adnet.a.a.3
                    @Override // com.bytedance.sdk.adnet.core.m.a
                    public void a(m<JSONObject> mVar) {
                        JSONObject jSONObject = mVar.a;
                        if (jSONObject == null) {
                            a.this.a(i + 1);
                            return;
                        }
                        String string = null;
                        try {
                            string = jSONObject.getString(TJAdUnitConstants.String.MESSAGE);
                        } catch (Exception unused) {
                        }
                        if (!BannerJSAdapter.SUCCESS.equals(string)) {
                            a.this.a(i + 1);
                            return;
                        }
                        try {
                            if (a.this.a(jSONObject)) {
                                a.this.b(101);
                            } else {
                                a.this.a(i + 1);
                            }
                        } catch (Exception unused2) {
                        }
                    }

                    @Override // com.bytedance.sdk.adnet.core.m.a
                    public void b(m<JSONObject> mVar) {
                        a.this.a(i + 1);
                    }
                }).setRetryPolicy(new com.bytedance.sdk.adnet.core.e().a(10000).b(0)).build(com.bytedance.sdk.adnet.a.a(this.j));
            }
        } catch (Throwable th) {
            d.b("AppConfig", "try app config exception: " + th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        i iVar = this.a;
        if (iVar != null) {
            iVar.sendEmptyMessage(i);
        }
    }

    private String b(String str) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Address addressA = com.bytedance.sdk.adnet.a.a().a(this.j);
        h hVar = new h("https://" + str + "/get_domains/v4/");
        if (addressA != null && addressA.hasLatitude() && addressA.hasLongitude()) {
            hVar.a("latitude", addressA.getLatitude());
            hVar.a("longitude", addressA.getLongitude());
            String locality = addressA.getLocality();
            if (!TextUtils.isEmpty(locality)) {
                hVar.a("city", Uri.encode(locality));
            }
        }
        if (this.d) {
            hVar.a("force", 1);
        }
        try {
            if (Build.VERSION.SDK_INT < 21) {
                str2 = Build.CPU_ABI;
            } else {
                str2 = Build.SUPPORTED_ABIS[0];
            }
            hVar.a("abi", str2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        hVar.a("aid", com.bytedance.sdk.adnet.a.a().a());
        hVar.a("device_platform", com.bytedance.sdk.adnet.a.a().c());
        hVar.a("channel", com.bytedance.sdk.adnet.a.a().b());
        hVar.a("version_code", com.bytedance.sdk.adnet.a.a().d());
        hVar.a("custom_info_1", com.bytedance.sdk.adnet.a.a().e());
        return hVar.toString();
    }
}
