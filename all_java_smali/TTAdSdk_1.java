package com.bytedance.sdk.openadsdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.f;
import com.bytedance.sdk.openadsdk.core.h.c;
import com.bytedance.sdk.openadsdk.core.h.d;
import com.bytedance.sdk.openadsdk.core.k;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.core.u;
import com.bytedance.sdk.openadsdk.j.e;
import com.bytedance.sdk.openadsdk.l.g;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.bytedance.sdk.openadsdk.utils.h;
import com.bytedance.sdk.openadsdk.utils.m;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.v;
import com.bytedance.sdk.openadsdk.utils.w;
import com.bytedance.sdk.openadsdk.utils.z;
import com.bytedance.sdk.openadsdk.video.d.a;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class TTAdSdk {
    private static SharedPreferences.OnSharedPreferenceChangeListener c;
    private static AtomicBoolean a = new AtomicBoolean(false);
    private static volatile boolean b = false;
    private static final TTAdManager d = new u();

    public interface InitCallback {
        void fail(int i, String str);

        void success();
    }

    public static boolean isInitSuccess() {
        return b;
    }

    public static TTAdManager init(Context context, TTAdConfig tTAdConfig) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        k.c = true;
        if (b) {
            return d;
        }
        try {
            b(context, tTAdConfig);
            b(context, tTAdConfig, false);
            b(context, tTAdConfig, (InitCallback) null);
            a(SystemClock.elapsedRealtime() - jElapsedRealtime, false, tTAdConfig);
            b = true;
        } catch (Throwable th) {
            th.printStackTrace();
            b = false;
        }
        return d;
    }

    public static void init(final Context context, final TTAdConfig tTAdConfig, final InitCallback initCallback) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        k.c = true;
        b(context, tTAdConfig);
        a(SystemClock.elapsedRealtime() - jElapsedRealtime, true, tTAdConfig);
        k.b().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.TTAdSdk.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (!TTAdSdk.b) {
                        TTAdSdk.b(context, tTAdConfig, true);
                        if (initCallback != null) {
                            initCallback.success();
                        }
                        TTAdSdk.b(context, tTAdConfig, initCallback);
                        boolean unused = TTAdSdk.b = true;
                        return;
                    }
                    if (initCallback != null) {
                        initCallback.success();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                    InitCallback initCallback2 = initCallback;
                    if (initCallback2 != null) {
                        initCallback2.fail(4000, th.getMessage());
                    }
                    boolean unused2 = TTAdSdk.b = false;
                }
            }
        });
    }

    public static TTAdManager getAdManager() {
        return d;
    }

    private static void a(final Context context, TTAdConfig tTAdConfig) {
        if (tTAdConfig.getHttpStack() != null) {
            e.a(tTAdConfig.getHttpStack());
        }
        k.a = tTAdConfig.isAsyncInit();
        d.setAppId(tTAdConfig.getAppId()).setCoppa(tTAdConfig.getCoppa()).setGdpr(tTAdConfig.getGDPR()).setName(tTAdConfig.getAppName()).setPaid(tTAdConfig.isPaid()).setKeywords(tTAdConfig.getKeywords()).setData(tTAdConfig.getData()).setTitleBarTheme(tTAdConfig.getTitleBarTheme()).setAllowShowNotifiFromSDK(tTAdConfig.isAllowShowNotify()).isUseTextureView(tTAdConfig.isUseTextureView()).setNeedClearTaskReset(tTAdConfig.getNeedClearTaskReset()).setTTSecAbs(tTAdConfig.getTTSecAbs());
        try {
            if (tTAdConfig.isDebug()) {
                q.b();
                d.openDebugMode();
                m.a();
                a.a();
            }
        } catch (Throwable unused) {
        }
        com.bytedance.sdk.openadsdk.core.h.e.a = c.b(context);
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context.getApplicationContext());
        SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: com.bytedance.sdk.openadsdk.TTAdSdk.2
            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
            public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
                if (com.bytedance.sdk.openadsdk.core.h.e.b.equals(str)) {
                    String strB = c.b(context);
                    if ((TextUtils.isEmpty(strB) && !TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.h.e.a)) || !strB.equals(com.bytedance.sdk.openadsdk.core.h.e.a)) {
                        c.a(n.h()).a(true);
                        com.bytedance.sdk.openadsdk.core.h.e.a = strB;
                    }
                }
            }
        };
        c = onSharedPreferenceChangeListener;
        defaultSharedPreferences.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    private static void b(Context context, TTAdConfig tTAdConfig) {
        v.a((Object) context, "Context is null, please check.");
        v.a(tTAdConfig, "TTAdConfig is null, please check.");
        n.a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, TTAdConfig tTAdConfig, boolean z) {
        if (d.a()) {
            k.b.set(true);
            com.bytedance.sdk.openadsdk.multipro.d.a(context);
            if (tTAdConfig.isSupportMultiProcess()) {
                b.a();
            }
            updateAdConfig(tTAdConfig);
            a(context, tTAdConfig);
            k.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final Context context, final TTAdConfig tTAdConfig, final InitCallback initCallback) {
        com.bytedance.sdk.openadsdk.l.e.a(new g("init sync") { // from class: com.bytedance.sdk.openadsdk.TTAdSdk.3
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.core.h.e eVarH = n.h();
                if (!eVarH.y()) {
                    synchronized (eVarH) {
                        if (!eVarH.y()) {
                            eVarH.a();
                        }
                    }
                }
                e.c().f();
                h.f();
                e.c().e();
                e.c().d();
                k.a(context);
                if (!com.bytedance.sdk.openadsdk.core.q.a().c()) {
                    boolean unused = TTAdSdk.b = false;
                    InitCallback initCallback2 = initCallback;
                    if (initCallback2 != null) {
                        initCallback2.fail(4001, f.a(4001));
                    }
                }
                com.bytedance.sdk.openadsdk.l.e.a(true);
                if (Build.VERSION.SDK_INT != 29 || !z.r()) {
                    h.a(context);
                }
                com.bytedance.sdk.openadsdk.video.a.b.a.a(context, 20);
            }
        }, 10);
        k.b().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.TTAdSdk.4
            @Override // java.lang.Runnable
            public void run() {
                if (tTAdConfig.isSupportMultiProcess()) {
                    if (w.a(context)) {
                        c.a(n.h()).a(true);
                        q.c("TTAdSdk", "Load setting in main process");
                    }
                } else {
                    c.a(n.h()).a(true);
                }
                n.c().a();
                n.e().a();
                n.d().a();
            }
        }, 10000L);
    }

    public static void updateAdConfig(TTAdConfig tTAdConfig) {
        if (tTAdConfig == null) {
            return;
        }
        if (!TextUtils.isEmpty(tTAdConfig.getData())) {
            com.bytedance.sdk.openadsdk.core.g.b().d(tTAdConfig.getData());
        }
        if (TextUtils.isEmpty(tTAdConfig.getKeywords())) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.g.b().c(tTAdConfig.getKeywords());
    }

    public static void setCoppa(int i) {
        d.setCoppa(i);
        c.a(n.h()).a(true);
    }

    public static int getCoppa() {
        return d.getCoppa();
    }

    public static void setGdpr(int i) {
        d.setGdpr(i);
        c.a(n.h()).a(true);
    }

    public static int getGdpr() {
        return d.getCoppa();
    }

    private static void a(final long j, final boolean z, final TTAdConfig tTAdConfig) {
        com.bytedance.sdk.openadsdk.l.e.a(new g("initMustBeCall") { // from class: com.bytedance.sdk.openadsdk.TTAdSdk.5
            @Override // java.lang.Runnable
            public void run() {
                if (n.h().z()) {
                    try {
                        boolean zC = com.bytedance.sdk.openadsdk.core.g.b().c();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(IronSourceConstants.EVENTS_DURATION, j);
                        jSONObject.put("is_async", z);
                        jSONObject.put("is_multi_process", tTAdConfig.isSupportMultiProcess());
                        jSONObject.put("is_debug", tTAdConfig.isDebug());
                        jSONObject.put("is_use_texture_view", tTAdConfig.isUseTextureView());
                        jSONObject.put("is_activate_init", zC);
                        com.bytedance.sdk.openadsdk.core.g.b().a(false);
                        com.bytedance.sdk.openadsdk.i.a.a().a("pangle_sdk_init", jSONObject);
                        q.a("TTAdSdk", "pangle_sdk_init = ", jSONObject);
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
            }
        });
    }

    public static void setCCPA(int i) {
        com.bytedance.sdk.openadsdk.core.g.b().e(i);
        c.a(n.h()).a(true);
    }

    public static int getCCPA() {
        return com.bytedance.sdk.openadsdk.core.g.b().v();
    }
}
