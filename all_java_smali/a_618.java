package com.pgl.sys.ces.b;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.sdk.AppLovinEventTypes;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class a {
    private static a c;
    private Context a;
    private List<String> b = new ArrayList();

    private a(Context context) {
        this.a = null;
        this.a = context;
    }

    public static a a(Context context) {
        if (c == null) {
            synchronized (a.class) {
                if (c == null) {
                    c = new a(context);
                }
            }
        }
        return c;
    }

    public int a() {
        Intent intentRegisterReceiver = this.a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return -1;
        }
        return Math.round(((intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) / intentRegisterReceiver.getIntExtra("scale", -1)) * 100.0f) * 10.0f) / 10;
    }

    public int b() {
        Intent intentRegisterReceiver = this.a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return -1;
        }
        return intentRegisterReceiver.getIntExtra("plugged", -1);
    }

    public String c() {
        int iB;
        int iA;
        try {
            synchronized (this) {
                try {
                    iB = b();
                    iA = a();
                } catch (Throwable th) {
                    throw th;
                }
            }
            return "" + ((iB * 10000) + iA);
        } catch (Exception unused) {
            return "-10001";
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public void d() {
        String strC = c();
        if (strC == null) {
            return;
        }
        this.b.add(strC);
        try {
            int size = this.b.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.b.subList(size - 10, size));
                this.b.clear();
                this.b = arrayList;
            }
        } catch (Throwable unused) {
        }
    }

    public synchronized String e() {
        String strSubstring = "";
        int size = this.b.size();
        if (size <= 0) {
            return "";
        }
        if (size == 1) {
            return this.b.get(0);
        }
        try {
            List<String> list = this.b;
            int i = size - 10;
            if (i <= 0) {
                i = 0;
            }
            List<String> listSubList = list.subList(i, size);
            for (int i2 = 0; i2 < listSubList.size(); i2++) {
                strSubstring = strSubstring + listSubList.get(i2) + ",";
            }
            strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
        } catch (Throwable unused) {
        }
        return strSubstring;
    }
}
