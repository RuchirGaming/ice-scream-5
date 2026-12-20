package com.yandex.metrica.impl.ob;

import org.json.JSONObject;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ha, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1525ha {

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.ha$a */
    public static class a {
        public final String a;

        public a(String str) {
            this.a = str;
        }
    }

    public a a(byte[] bArr) {
        try {
            if (!C1818sd.a(bArr)) {
                return new a(new JSONObject(new String(bArr, com.google.android.exoplayer2.C.UTF8_NAME)).optString("status"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
