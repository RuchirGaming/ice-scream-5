package com.yandex.mobile.ads.impl;

import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class cb {

    public interface a<T> {
        T a(String str);
    }

    public static String a(Map<String, String> map, are areVar) {
        return map.get(areVar.a());
    }

    public static boolean b(Map<String, String> map, are areVar) {
        String strA = a(map, areVar);
        if (strA == null) {
            return false;
        }
        return Boolean.parseBoolean(strA);
    }

    public static String d(Map<String, String> map, are areVar) {
        List<String> listE = e(map, areVar);
        if (listE.isEmpty()) {
            return null;
        }
        return listE.get(0);
    }

    public static List<String> e(Map<String, String> map, are areVar) {
        return a(map, areVar, new a<String>() { // from class: com.yandex.mobile.ads.impl.cb.1
            @Override // com.yandex.mobile.ads.impl.cb.a
            public final /* bridge */ /* synthetic */ String a(String str) {
                return str;
            }
        });
    }

    public static <T> List<T> a(Map<String, String> map, are areVar, a<T> aVar) {
        ArrayList arrayList = new ArrayList();
        String strA = a(map, areVar);
        if (!TextUtils.isEmpty(strA)) {
            for (String str : (String[]) kk.a(strA.split(","))) {
                try {
                    String strDecode = URLDecoder.decode(str.trim(), C.UTF8_NAME);
                    if (aVar.a(strDecode) != null) {
                        arrayList.add(aVar.a(strDecode));
                    }
                } catch (Exception unused) {
                }
            }
        }
        return arrayList;
    }

    public static int c(Map<String, String> map, are areVar) {
        return fc.b(a(map, areVar));
    }
}
