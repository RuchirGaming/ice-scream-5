package com.inmobi.media;

import android.os.Build;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeGifAsset.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class bm extends bh {
    private static final String A = bm.class.getSimpleName();
    public ef z;

    bm(String str, String str2, bi biVar, String str3, byte b, JSONObject jSONObject) {
        this(str, str2, biVar, str3, new LinkedList(), b, jSONObject);
    }

    bm(String str, String str2, bi biVar, String str3, List<bt> list, byte b, JSONObject jSONObject) throws Throwable {
        super(str, str2, "GIF", biVar, list);
        as.a();
        aj ajVarB = as.b(str3);
        this.e = ajVarB == null ? null : ajVarB.e;
        if (ajVarB != null) {
            try {
                String str4 = ajVarB.e;
                this.z = Build.VERSION.SDK_INT < 28 ? new eg(str4) : new ed(str4);
            } catch (Exception e) {
                this.z = null;
                fq.a().a(new gq(e));
            }
        }
        if (jSONObject != null) {
            this.i = b;
            this.f = jSONObject;
        }
    }
}
