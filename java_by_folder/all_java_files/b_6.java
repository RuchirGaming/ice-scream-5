package com.pgl.sys.ces;

import android.content.Context;
import android.util.Log;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.pgl.a.b.e;
import com.pgl.sys.ces.a.f;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class b extends Thread implements com.pgl.sys.ces.d.b {
    public static boolean c = false;
    public static boolean d = false;
    private static volatile b e = null;
    private static boolean f = false;
    private static boolean m = false;
    private static Map<String, Object> n;
    public Context b;
    private String g;
    private com.pgl.sys.ces.d.a l;
    public boolean a = false;
    private String h = "";
    private String i = "";
    private String j = "";
    private boolean k = false;

    private b(Context context, String str, com.pgl.sys.ces.d.a aVar) {
        this.b = null;
        this.g = "";
        this.l = null;
        setName("CZL-00");
        this.b = context;
        this.g = str;
        this.l = aVar;
    }

    public static b a() {
        return e;
    }

    public static b a(Context context, String str, int i, com.pgl.sys.ces.d.a aVar) {
        if (e == null) {
            synchronized (b.class) {
                if (e == null) {
                    if (context == null) {
                        context = com.pgl.sys.ces.a.a.a().getApplicationContext();
                    }
                    if (context == null) {
                        return null;
                    }
                    e = new b(context, str, aVar);
                }
                com.pgl.a.a.a.a(i);
                e.a(context, "nms");
                a(context);
            }
        }
        return e;
    }

    private static void a(Context context) {
        synchronized (b.class) {
            if (context != null) {
                if (!f) {
                    try {
                        a.meta(101, null, "1");
                        a.meta(1020, null, "" + b());
                        a.meta(105, null, "" + com.pgl.sys.ces.a.a.b(context));
                        a.meta(106, null, "" + com.pgl.sys.ces.a.a.a(context));
                        a.meta(107, null, "" + com.pgl.sys.ces.a.a.c(context));
                        a.meta(108, null, "" + com.pgl.sys.ces.a.a.d(context));
                        a.meta(109, null, "" + com.pgl.sys.ces.a.a.b());
                        a.meta(110, null, "" + com.pgl.sys.ces.a.a.c());
                        f = true;
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [com.pgl.sys.ces.b$1] */
    private void a(String str) {
        new Thread("CZL-" + str) { // from class: com.pgl.sys.ces.b.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                d.a = 0;
                d.a(b.this.b);
            }
        }.start();
    }

    public static String b() {
        return a().g;
    }

    public static String c() {
        return a().i;
    }

    public static String d() {
        return a().h;
    }

    public static com.pgl.sys.ces.d.a e() {
        return a().l;
    }

    private boolean f() {
        return this.k;
    }

    private void g() {
        com.pgl.sys.a.a.a(this.b, b(), new com.pgl.sys.a.a.a() { // from class: com.pgl.sys.ces.b.2
            @Override // com.pgl.sys.a.a.a
            public void a(String str) {
                boolean unused = b.m = true;
            }
        });
    }

    public void SetRegionType(int i) {
        com.pgl.a.a.a.a(i);
    }

    public Object a(int i, Object obj) {
        String strTrim;
        String string = null;
        if (i == 123) {
            return com.pgl.sys.ces.a.e.a(this.b);
        }
        if (i == 121) {
            return com.pgl.sys.ces.a.c.c(this.b);
        }
        if (i == 122) {
            return com.pgl.sys.ces.a.c.a();
        }
        if (i == 126) {
            return com.pgl.sys.ces.a.c.e(this.b);
        }
        if (i == 127) {
            return com.pgl.sys.ces.a.c.a(this.b);
        }
        if (i == 128) {
            return com.pgl.sys.ces.a.c.b(this.b);
        }
        if (i == 120) {
            return com.pgl.sys.ces.a.b.a();
        }
        if (i == 124) {
            return f.b(this.b);
        }
        if (i == 130) {
            return f.a(this.b);
        }
        if (i == 125) {
            return f.c(this.b);
        }
        if (i == 129) {
            return com.pgl.sys.ces.a.d.a(this.b);
        }
        if (i == 131) {
            return com.pgl.sys.a.a.a();
        }
        if (i == 132) {
            reportNow((String) obj);
            return null;
        }
        if (i == 134) {
            return com.pgl.sys.ces.b.b.a(this.b).c();
        }
        if (i == 140) {
            return com.pgl.sys.ces.b.a.a(this.b).e();
        }
        if (i == 133) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, Object> entry : n.entrySet()) {
                    if (entry.getValue() == null) {
                        jSONObject.put(entry.getKey(), "");
                    } else {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                }
                string = jSONObject.toString();
            } catch (Throwable unused) {
            }
            strTrim = string == null ? JsonUtils.EMPTY_JSON : string.trim();
        } else {
            if (i != 135) {
                if (i == 136) {
                    try {
                        return this.b.getPackageManager().getPackageInfo(this.b.getPackageName(), 64).signatures[0].toByteArray();
                    } catch (Throwable th) {
                        th.printStackTrace();
                        return null;
                    }
                }
                if (i == 201) {
                    return com.pgl.sys.ces.a.c.d(this.b);
                }
                if (i == 202) {
                    return com.pgl.sys.ces.a.c.b();
                }
                if (i != 236) {
                    return null;
                }
                try {
                    return Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, (String) obj);
                } catch (Throwable unused2) {
                    return null;
                }
            }
            String strA = c.a();
            strTrim = strA == null ? "0000000000000000000000000000000000000000" : strA.trim();
        }
        return strTrim;
    }

    public String debugEntry(Context context, int i) {
        return (String) a.meta(1024768, null, null);
    }

    public String onEvent() {
        return com.pgl.sys.a.a.a();
    }

    @Override // com.pgl.sys.ces.d.b
    public String pullSg() {
        return c.a();
    }

    @Override // com.pgl.sys.ces.d.b
    public String pullVer(String str) {
        return c.a(str);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [com.pgl.sys.ces.b$3] */
    @Override // com.pgl.sys.ces.d.b
    public void reportNow(final String str) {
        try {
            new Thread("CZL-LRT") { // from class: com.pgl.sys.ces.b.3
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    try {
                        long timeInMillis = b.a().a ? Calendar.getInstance().getTimeInMillis() : 0L;
                        byte[] bArr = (byte[]) a.meta(222, b.this.b, str);
                        long timeInMillis2 = b.a().a ? Calendar.getInstance().getTimeInMillis() : 0L;
                        if (b.a().a) {
                            Log.d("CZL_Efficient", "[Efficient] report : " + (timeInMillis2 - timeInMillis));
                        }
                        if (bArr == null || bArr.length <= 0) {
                            throw new NullPointerException("NullPointerException");
                        }
                        new com.pgl.sys.ces.c.a(b.this.b, b.this.h).a(1, 2, bArr);
                    } catch (Throwable unused) {
                    }
                }
            }.start();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        this.k = true;
        a("SP1");
        com.pgl.a.b.f.a(10000L);
        g();
        com.pgl.a.b.f.a(10000L);
        reportNow("CZL-L1st");
        while (true) {
            int i = 0;
            do {
                com.pgl.sys.ces.b.b.a(this.b).b();
                com.pgl.sys.ces.b.a.a(this.b).d();
                if (i == 10) {
                    reportNow("CZL-LLP");
                }
                i++;
                a.meta(IronSourceConstants.RV_INSTANCE_LOAD_NO_FILL, null, Thread.currentThread().getName() + "-" + i);
                com.pgl.a.b.f.a(180000L);
            } while (i <= 10);
        }
    }

    @Override // com.pgl.sys.ces.d.b
    public void setCustomInfo(HashMap<String, Object> map) {
        if (map != null) {
            n = map;
        }
    }

    public void setEfficientDebug(boolean z) {
        this.a = z;
    }

    @Override // com.pgl.sys.ces.d.b
    public void setParams(String str, String str2) {
        if (str != null && str.length() > 0) {
            this.i = str;
            a.meta(103, null, str);
        }
        if (str2 != null && str2.length() > 0) {
            this.j = str2;
            a.meta(104, null, str2);
        }
        if (isAlive() && f()) {
            return;
        }
        try {
            start();
        } catch (Throwable unused) {
        }
    }
}
