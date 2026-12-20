package com.yandex.metrica.impl.ob;

import android.net.Uri;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.os, reason: case insensitive filesystem */
/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public class C1730os implements InterfaceC1782qs<C1724om> {
    public void a(Uri.Builder builder, C1724om c1724om) {
        a(builder, "adv_id", "limit_ad_tracking", c1724om.a().a);
        a(builder, "oaid", "limit_oaid_tracking", c1724om.b().a);
    }

    private void a(Uri.Builder builder, String str, String str2, C1563im c1563im) {
        if (c1563im == null) {
            builder.appendQueryParameter(str, "");
            builder.appendQueryParameter(str2, "");
        } else {
            builder.appendQueryParameter(str, C1662md.b(c1563im.b));
            builder.appendQueryParameter(str2, a(c1563im.c));
        }
    }

    static String a(Boolean bool) {
        if (bool == null) {
            return "";
        }
        return bool.booleanValue() ? "1" : "0";
    }
}
