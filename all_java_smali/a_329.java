package com.a.a.a.a.b;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.utils.q;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: AdvertisingIdHelper.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public class a {
    private static volatile a c;
    private String a = "";
    private final ExecutorService b = Executors.newSingleThreadExecutor();

    public static a a() {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a();
                }
            }
        }
        return c;
    }

    private a() {
    }

    public String b() {
        if (!TextUtils.isEmpty(this.a)) {
            return this.a;
        }
        try {
            this.a = com.bytedance.sdk.openadsdk.multipro.d.a.b("name_gaid", "gaid", "");
            q.c("gaid-", "getGAIdTimeOut-mGAId=" + this.a);
            if (TextUtils.isEmpty(this.a)) {
                FutureTask futureTask = new FutureTask(new CallableC0007a());
                this.b.execute(futureTask);
                this.a = (String) futureTask.get(500000L, TimeUnit.MICROSECONDS);
            }
        } catch (Throwable th) {
            q.c("AdvertisingIdHelper", "getGAIdTimeOut error", th);
        }
        return this.a;
    }

    /* JADX INFO: renamed from: com.a.a.a.a.b.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AdvertisingIdHelper.java */
    private class CallableC0007a implements Callable<String> {
        private CallableC0007a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public String call() throws Exception {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(n.a());
                if (advertisingIdInfo != null) {
                    String id = advertisingIdInfo.getId();
                    q.b("gaid-", "getAdvertisingId: " + id);
                    a.b(id);
                }
            } catch (Throwable th) {
                q.c("AdvertisingIdHelper", "getAdvertisingIdInfo error", th);
            }
            try {
                AdvertisingIdClient.Info advertisingIdInfo2 = AdvertisingIdClient.getAdvertisingIdInfo(n.a());
                if (advertisingIdInfo2 != null) {
                    a.this.a = advertisingIdInfo2.getId();
                    advertisingIdInfo2.isLimitAdTrackingEnabled();
                }
            } catch (Throwable th2) {
                q.c("AdvertisingIdHelper", "getAdvertisingIdInfo error", th2);
            }
            q.b("AdvertisingIdHelper", "mGAId:" + a.this.a + " , get gaid consume time :" + (System.currentTimeMillis() - jCurrentTimeMillis));
            return a.this.a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.d.a.a("name_gaid", "gaid", str);
    }
}
