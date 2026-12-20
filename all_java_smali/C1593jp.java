package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.jp, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1593jp implements InterfaceC1701np {
    @Override // com.yandex.metrica.impl.ob.InterfaceC1701np
    public C1353aq.e.a.b a(Integer num, String str, String str2, String str3, String str4) {
        C1353aq.e.a.b bVar = new C1353aq.e.a.b();
        if (num != null) {
            bVar.d = num.intValue();
        }
        if (str != null) {
            bVar.e = str;
        }
        Zp[] zpArrA = a(str3);
        if (zpArrA != null) {
            bVar.b = zpArrA;
        }
        if (!TextUtils.isEmpty(str2)) {
            bVar.c = c(str2);
        }
        if (!TextUtils.isEmpty(str4)) {
            bVar.f = b(str4);
        }
        return bVar;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0031 A[Catch: all -> 0x0034, TRY_LEAVE, TryCatch #0 {all -> 0x0034, blocks: (B:2:0x0000, B:4:0x0006, B:6:0x0012, B:8:0x001b, B:18:0x002e, B:19:0x0031), top: B:24:0x0000 }] */
    C1353aq.e.a.b.C0188a b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(str);
            C1353aq.e.a.b.C0188a c0188a = new C1353aq.e.a.b.C0188a();
            c0188a.b = jSONObject.optString("ssid");
            int iOptInt = jSONObject.optInt("state", -1);
            if (iOptInt == 0 || iOptInt == 1 || iOptInt == 2) {
                c0188a.c = 1;
            } else if (iOptInt == 3) {
                c0188a.c = 2;
            } else if (iOptInt == 4) {
                c0188a.c = 1;
            }
            return c0188a;
        } catch (Throwable unused) {
            return null;
        }
    }

    C1380bq[] c(String str) {
        C1380bq[] c1380bqArr = new C1380bq[0];
        try {
            return C1947xc.a(new JSONArray(str));
        } catch (Throwable unused) {
            return c1380bqArr;
        }
    }

    Zp[] a(String str) {
        try {
            try {
                if (TextUtils.isEmpty(str)) {
                    return null;
                }
                return C1947xc.b(new JSONArray(str));
            } catch (Throwable unused) {
                return null;
            }
        } catch (Throwable unused2) {
            return new Zp[]{C1947xc.a(new JSONObject(str))};
        }
        return null;
    }
}
