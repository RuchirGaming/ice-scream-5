package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.yandex.mobile.ads.mediation.base.a;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class bn<T extends com.yandex.mobile.ads.mediation.base.a> {
    private final bu a;
    private final bi b;
    private final bq c;
    private int d;

    public bn(bu buVar, bi biVar, bq bqVar) {
        this.a = buVar;
        this.b = biVar;
        this.c = bqVar;
    }

    public final bj<T> a(Context context, Class<T> cls) {
        List<bv> listA = this.a.a();
        bj<T> bjVar = null;
        while (bjVar == null && this.d < listA.size()) {
            int i = this.d;
            this.d = i + 1;
            bv bvVar = listA.get(i);
            try {
                T tCast = cls.cast(km.a(Class.forName(bvVar.a()), new Object[0]));
                if (tCast == null) {
                    a(context, bvVar, "could_not_create_adapter");
                } else {
                    bjVar = new bj<>(tCast, bvVar, this.b);
                }
            } catch (ClassCastException unused) {
                a(context, bvVar, "does_not_conform_to_protocol");
            } catch (Exception unused2) {
                a(context, bvVar, "could_not_create_adapter");
            }
        }
        return bjVar;
    }

    private void a(Context context, bv bvVar, String str) {
        HashMap map = new HashMap();
        map.put(IronSourceConstants.EVENTS_ERROR_REASON, str);
        this.c.f(context, bvVar, map);
    }
}
