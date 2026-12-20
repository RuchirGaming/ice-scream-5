package com.yandex.mobile.ads.impl;

import android.content.Intent;
import android.net.Uri;
import java.util.Map;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
final class anl {
    anl() {
    }

    static Intent a(aln alnVar) {
        String strB = alnVar.b();
        String strA = alnVar.a();
        Map<String, Object> mapC = alnVar.c();
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strB));
        intent.addFlags(1342177280);
        intent.setPackage(strA);
        a(intent, mapC);
        return intent;
    }

    private static void a(Intent intent, Map<String, Object> map) {
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof Boolean) {
                    intent.putExtra(key, (Boolean) value);
                } else if (value instanceof Integer) {
                    intent.putExtra(key, (Integer) value);
                } else if (value instanceof String) {
                    intent.putExtra(key, (String) value);
                }
            }
        }
    }
}
