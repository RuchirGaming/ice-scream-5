package com.bytedance.sdk.openadsdk.utils;

import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: SimUtils.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class ab {
    private static String a = null;
    private static String b = null;
    private static String c = null;
    private static volatile boolean d = true;

    /* JADX INFO: Access modifiers changed from: private */
    public static void e() {
        String simOperatorName;
        String simOperator;
        String strSubstring;
        if (com.bytedance.sdk.openadsdk.core.n.a() == null) {
            return;
        }
        d = true;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) com.bytedance.sdk.openadsdk.core.n.a().getSystemService("phone");
            try {
                int simState = telephonyManager.getSimState();
                if (simState == 0 || simState == 1) {
                    d = false;
                }
                q.e("MCC", d ? "有SIM卡" : "无SIM卡");
            } catch (Throwable th) {
                th.printStackTrace();
            }
            String str = null;
            try {
                simOperatorName = telephonyManager.getSimOperatorName();
            } catch (Throwable unused) {
                simOperatorName = null;
            }
            try {
                simOperator = telephonyManager.getNetworkOperator();
            } catch (Throwable unused2) {
                simOperator = null;
            }
            if (simOperator == null || simOperator.length() < 5) {
                try {
                    simOperator = telephonyManager.getSimOperator();
                } catch (Throwable unused3) {
                }
            }
            if (TextUtils.isEmpty(simOperator) || simOperator.length() <= 4) {
                strSubstring = null;
            } else {
                String strSubstring2 = simOperator.substring(0, 3);
                strSubstring = simOperator.substring(3);
                str = strSubstring2;
            }
            if (!TextUtils.isEmpty(simOperatorName)) {
                a = simOperatorName;
            }
            if (!TextUtils.isEmpty(str)) {
                b = str;
            }
            if (TextUtils.isEmpty(strSubstring)) {
                return;
            }
            c = strSubstring;
        } catch (Throwable unused4) {
        }
    }

    public static String a() {
        a.c();
        return a;
    }

    public static String b() {
        try {
            a.c();
            Configuration configuration = com.bytedance.sdk.openadsdk.core.n.a().getResources().getConfiguration();
            String strValueOf = configuration.mcc != 0 ? String.valueOf(configuration.mcc) : b;
            q.e("MCC", "config=" + configuration.mcc + ",sMCC=" + b);
            if (d) {
                return strValueOf;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("getMCC");
            sb.append(d ? "有SIM卡" : "No SIM card, MCC returns null");
            q.e("MCC", sb.toString());
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static String c() {
        a.c();
        return c;
    }

    /* JADX INFO: compiled from: SimUtils.java */
    public static class a extends com.bytedance.sdk.openadsdk.l.g {
        public static AtomicBoolean a = new AtomicBoolean(false);
        private static AtomicLong b = new AtomicLong(0);

        public a(String str, int i) {
            super(str, i);
        }

        public static void c() {
            if (a.get()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - b.get() < TTAdConstant.AD_MAX_EVENT_TIME) {
                return;
            }
            b.set(jCurrentTimeMillis);
            com.bytedance.sdk.openadsdk.l.e.a(new a("UpdateSimStatusTask", 5));
        }

        @Override // java.lang.Runnable
        public void run() {
            a.set(true);
            ab.e();
            a.set(false);
        }
    }
}
