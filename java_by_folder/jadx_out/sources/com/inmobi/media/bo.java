package com.inmobi.media;

import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeImageAsset.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bo extends bh {
    public bo(String str, String str2, bi biVar, String str3, byte b, JSONObject jSONObject) {
        this(str, str2, biVar, str3, new LinkedList(), b, jSONObject);
    }

    public bo(String str, String str2, bi biVar, String str3, List<bt> list, byte b, JSONObject jSONObject) {
        super(str, str2, "IMAGE", biVar, list);
        this.e = str3;
        if (jSONObject != null) {
            this.i = b;
            this.f = jSONObject;
        }
    }
}
