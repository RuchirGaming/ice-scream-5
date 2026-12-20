package com.yandex.metrica.impl.ob;

import android.text.TextUtils;
import com.tapjoy.TapjoyConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.it, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1570it implements Kx {
    private final JSONObject a = new JSONObject();

    public void a(String str) {
        a(TapjoyConstants.TJC_ANDROID_ID, str);
    }

    public void b(String str) {
        a("device_id", str);
    }

    public void c(String str) {
        a("google_aid", str);
    }

    public void d(String str) {
        a("huawei_aid", str);
    }

    public void e(String str) {
        a("uuid", str);
    }

    private void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            this.a.put(str, str2);
        } catch (Throwable unused) {
        }
    }

    public String a() throws JSONException {
        return this.a.toString();
    }
}
