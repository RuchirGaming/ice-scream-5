package com.inmobi.media;

import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: compiled from: NativeCtaAsset.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bk extends bp {

    /* JADX INFO: compiled from: NativeCtaAsset.java */
    public static class a extends bp.a {
        a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, String str, String str2, String str3, String str4, int i9, String str5, String[] strArr, bq bqVar) {
            super(i, i2, i3, i4, i5, i6, i7, i8, str, str2, str3, str4, bqVar);
            this.l = i9;
            this.n = Integer.MAX_VALUE;
            this.m = str5.length() == 0 ? "#ff000000" : str5;
            int iMin = Math.min(strArr.length, 1);
            this.o = new String[iMin];
            System.arraycopy(strArr, 0, this.o, 0, iMin);
        }
    }

    bk(String str, String str2, bi biVar, String str3, byte b, JSONObject jSONObject) {
        this(str, str2, biVar, str3, new LinkedList(), b, jSONObject);
    }

    bk(String str, String str2, bi biVar, String str3, List<bt> list, byte b, JSONObject jSONObject) {
        super(str, str2, "CTA", biVar, str3);
        a(list);
        if (jSONObject != null) {
            this.i = b;
            this.f = jSONObject;
        }
    }
}
