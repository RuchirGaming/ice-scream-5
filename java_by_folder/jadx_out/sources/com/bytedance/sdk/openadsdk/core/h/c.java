package com.bytedance.sdk.openadsdk.core.h;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Build;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.bytedance.sdk.adnet.core.m;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.g;
import com.bytedance.sdk.openadsdk.core.i;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.ab;
import com.bytedance.sdk.openadsdk.utils.ag;
import com.bytedance.sdk.openadsdk.utils.h;
import com.bytedance.sdk.openadsdk.utils.k;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.utils.t;
import com.ironsource.sdk.constants.Constants;
import com.tapjoy.TJAdUnitConstants;
import com.tapjoy.TapjoyConstants;
import com.yodo1.mas.mediation.pangle.BuildConfig;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: compiled from: SdkSettingsHelper.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class c implements Runnable {
    private static volatile c e;
    private final b a;
    private final Context b;
    private final Executor c;
    private static final AtomicLong d = new AtomicLong(0);
    private static volatile boolean f = false;
    private static boolean g = true;

    public static c a(b bVar) {
        if (e == null) {
            synchronized (c.class) {
                if (e == null) {
                    e = new c(bVar);
                }
            }
        }
        return e;
    }

    public static void a() {
        File file;
        try {
            Context contextA = n.a();
            if (Build.VERSION.SDK_INT >= 24) {
                file = new File(contextA.getDataDir(), "shared_prefs");
            } else {
                file = new File(contextA.getDatabasePath("1").getParentFile().getParentFile(), "shared_prefs");
            }
            File file2 = new File(file, "tt_sdk_settings.xml");
            if (file2.exists() && file2.isFile()) {
                String strReplace = file2.getName().replace(".xml", "");
                if (Build.VERSION.SDK_INT >= 24) {
                    contextA.deleteSharedPreferences(strReplace);
                } else {
                    contextA.getSharedPreferences(strReplace, 0).edit().clear().apply();
                    k.c(file2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    private c(b bVar) {
        this.a = bVar == null ? n.h() : bVar;
        this.b = n.a();
        this.c = Executors.newSingleThreadExecutor();
        if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
            try {
                this.b.registerReceiver(new a(), new IntentFilter("com.bytedance.openadsdk.settingReceiver"));
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: compiled from: SdkSettingsHelper.java */
    private class a extends BroadcastReceiver {
        private a() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            int intExtra = intent.getIntExtra("b_msg_id", -1);
            if (intExtra == 1) {
                long longExtra = intent.getLongExtra("b_msg_time", -1L);
                if (longExtra > 0) {
                    c.d.set(longExtra);
                    return;
                }
                return;
            }
            if (intExtra == 2) {
                try {
                    if (c.this.a != null) {
                        c.this.a.a();
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public static void b() {
        if (n.a() != null) {
            try {
                Intent intent = new Intent();
                intent.setAction("com.bytedance.openadsdk.settingReceiver");
                intent.putExtra("b_msg_id", 2);
                n.a().sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    public static void a(long j) {
        if (j > 0 && n.a() != null) {
            try {
                Intent intent = new Intent();
                intent.setAction("com.bytedance.openadsdk.settingReceiver");
                intent.putExtra("b_msg_id", 1);
                intent.putExtra("b_msg_time", j);
                n.a().sendBroadcast(intent);
            } catch (Throwable unused) {
            }
        }
    }

    public void a(boolean z) {
        try {
            if (e()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (z || jCurrentTimeMillis - d.get() >= TTAdConstant.AD_MAX_EVENT_TIME) {
                d.set(jCurrentTimeMillis);
                if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                    a(jCurrentTimeMillis);
                }
                this.c.execute(this);
            }
        } catch (Throwable th) {
            q.a("SdkSettingsHelper", "load sdk settings error: ", th);
        }
    }

    private boolean e() {
        return TextUtils.isEmpty(g.b().d());
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!t.a(this.b)) {
            try {
                this.a.a();
            } catch (Throwable unused) {
            }
        } else {
            if (e()) {
                return;
            }
            q.c("SdkSettingsHelper", "Fetch setting request start");
            new com.bytedance.sdk.adnet.b.f(1, ag.i("/api/ad/union/sdk/settings/"), a(f()), new m.a<JSONObject>() { // from class: com.bytedance.sdk.openadsdk.core.h.c.1
                @Override // com.bytedance.sdk.adnet.core.m.a
                public void a(m<JSONObject> mVar) {
                    String strB;
                    if (mVar == null || mVar.a == null) {
                        try {
                            c.this.a.a();
                            return;
                        } catch (Throwable unused2) {
                            return;
                        }
                    }
                    int iOptInt = mVar.a.optInt("cypher", -1);
                    JSONObject jSONObject = mVar.a;
                    Map<String, String> map = null;
                    if (iOptInt == 3) {
                        strB = com.bytedance.sdk.openadsdk.utils.a.b(mVar.a.optString(TJAdUnitConstants.String.MESSAGE));
                        if (!TextUtils.isEmpty(strB)) {
                            try {
                                jSONObject = new JSONObject(strB);
                            } catch (Throwable th) {
                                q.a("SdkSettingsHelper", "setting data error: ", th);
                            }
                        }
                    } else {
                        strB = null;
                    }
                    try {
                        if (mVar.b != null) {
                            map = mVar.b.h;
                        }
                        c.this.a(strB, map);
                    } catch (Throwable unused3) {
                    }
                    try {
                        if (!c.f) {
                            boolean unused4 = c.f = true;
                        }
                        c.this.a.a(jSONObject);
                        q.c("SdkSettingsHelper", "Fetch setting success");
                    } catch (Throwable unused5) {
                    }
                    if (com.bytedance.sdk.openadsdk.multipro.b.b()) {
                        c.b();
                    }
                }

                @Override // com.bytedance.sdk.adnet.core.m.a
                public void b(m<JSONObject> mVar) {
                    try {
                        c.this.a.a();
                        q.c("SdkSettingsHelper", "Fetch setting fail");
                    } catch (Throwable unused2) {
                    }
                }
            }).setResponseOnMain(false).build(com.bytedance.sdk.openadsdk.j.e.c().e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, Map<String, String> map) {
        int i = 1;
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                int iIntValue = Integer.valueOf(map.get("active-control")).intValue();
                long jLongValue = Long.valueOf(map.get("ts")).longValue();
                String str2 = map.get("pst");
                String strA = com.bytedance.sdk.openadsdk.k.g.b.a(str + iIntValue + jLongValue);
                if (strA != null && strA.equalsIgnoreCase(str2)) {
                    i = iIntValue;
                }
            }
        } catch (Throwable unused) {
        }
        d.a(i);
    }

    private JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        int i = 1;
        ag.a(jSONObject, true);
        try {
            int iG = g.b().g();
            q.b("setting", "Settings().isGdprUser =" + n.h().s());
            jSONObject.put("ip", h.a(true));
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("device_city", ag.n());
            e eVarH = n.h();
            if (eVarH.s("gaid")) {
                jSONObject.put("gaid", com.a.a.a.a.b.a.a().b());
            }
            jSONObject.put("gdpr", iG);
            jSONObject.put("coppa", g.b().f());
            jSONObject.put("ccpa", g.b().v());
            q.c("SdkSettingsHelper", "coppa =" + g.b().f());
            if (eVarH.s("mcc")) {
                jSONObject.put("mcc", ab.b());
            }
            jSONObject.put("conn_type", t.b(this.b));
            jSONObject.put("os", 1);
            jSONObject.put("oversea_version_type", 1);
            jSONObject.put(TapjoyConstants.TJC_DEVICE_OS_VERSION_NAME, String.valueOf(Build.VERSION.RELEASE));
            jSONObject.put("sdk_version", BuildConfig.SDK_VERSION_NAME);
            jSONObject.put("language", i.a());
            jSONObject.put("time_zone", ag.r());
            jSONObject.put("package_name", ag.d());
            boolean zC = ag.c(this.b, ag.d());
            q.c("isApplicationForeground", "isApplicationForeground:" + zC);
            if (!zC) {
                i = 2;
            }
            jSONObject.put(Constants.ParametersKeys.POSITION, i);
            jSONObject.put(TapjoyConstants.TJC_APP_VERSION_NAME, ag.f());
            jSONObject.put("vendor", Build.MANUFACTURER);
            jSONObject.put("uuid", i.c(this.b));
            if (g.b() != null && g.b().d() != null) {
                jSONObject.put("app_id", g.b().d());
            }
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put("ts", jCurrentTimeMillis);
            String strConcat = "";
            if (g.b() != null && g.b().d() != null) {
                strConcat = g.b().d().concat(String.valueOf(jCurrentTimeMillis)).concat(BuildConfig.SDK_VERSION_NAME);
            }
            jSONObject.put("req_sign", com.bytedance.sdk.openadsdk.utils.i.a(strConcat));
            jSONObject.put("tcstring", b(this.b));
            jSONObject.put("tcf_gdpr", a(this.b));
            jSONObject.put("lmt", h.b());
            jSONObject.put("locale_language", h.c());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONObject a(JSONObject jSONObject) {
        return g ? com.bytedance.sdk.openadsdk.utils.a.a(jSONObject) : jSONObject;
    }

    public static int a(Context context) {
        if (context == null || !c(context)) {
            return -2;
        }
        return PreferenceManager.getDefaultSharedPreferences(context).getInt("IABTCF_gdprApplies", -1);
    }

    public static String b(Context context) {
        return context != null ? PreferenceManager.getDefaultSharedPreferences(context).getString(e.b, "") : "";
    }

    private static boolean c(Context context) {
        if (context == null) {
            return true;
        }
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        return (defaultSharedPreferences.getInt("IABTCF_CmpSdkID", Integer.MIN_VALUE) == Integer.MIN_VALUE && defaultSharedPreferences.getInt("IABTCF_CmpSdkVersion", Integer.MIN_VALUE) == Integer.MIN_VALUE) ? false : true;
    }
}
