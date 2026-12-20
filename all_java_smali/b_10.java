package com.pgl.sys.ces.c;

import android.content.Context;
import com.pgl.sys.ces.a.c;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class b extends com.pgl.a.a.b {
    private Context b;

    public b(Context context, String str) {
        super(context, str);
        this.b = null;
        this.b = context;
        this.a = com.pgl.a.a.a.a() + "/v2/s" + a();
    }

    public String a() {
        String str;
        try {
            str = this.b.getPackageManager().getPackageInfo(this.b.getPackageName(), 0).versionName;
        } catch (Exception e) {
            e.printStackTrace();
            str = "";
        }
        return ((("?os=0&ver=0.6.11.30.08-PGL-Ov-fix3&m=2&app_ver=" + str) + "&region=" + c.c(this.b)) + "&appkey=" + com.pgl.sys.ces.b.b()) + "&did=" + com.pgl.sys.ces.b.c();
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002c  */
    @Override // com.pgl.a.a.b
    public boolean a(int i, byte[] bArr) {
        String str;
        boolean z = true;
        if (i != 200 || bArr == null) {
            z = false;
        } else {
            try {
                if (bArr.length <= 0 || (str = (String) com.pgl.sys.ces.a.meta(200, this.b, bArr)) == null || str.length() <= 0) {
                    z = false;
                } else if (str.equalsIgnoreCase("AYE")) {
                    com.pgl.sys.ces.b.d = true;
                } else {
                    com.pgl.sys.ces.b.d = false;
                    z = false;
                }
            } catch (Throwable unused) {
                com.pgl.sys.ces.b.d = false;
                return false;
            }
        }
        return z;
    }
}
