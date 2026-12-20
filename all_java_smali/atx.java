package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.text.TextUtils;
import com.yandex.mobile.ads.video.models.vmap.Vmap;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class atx extends asq<ata, Vmap> {
    private final ave a;
    private final cc b;

    public atx(Context context, String str, asp.a<Vmap> aVar, ata ataVar, kd<ata, Vmap> kdVar) {
        super(context, 0, str, aVar, ataVar, kdVar);
        this.a = new ave();
        this.b = new cc();
    }

    private aro<Vmap> a(String str) {
        try {
            return aro.a(this.a.a(str), null);
        } catch (Exception e) {
            return aro.a(new atj(e));
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0016  */
    @Override // com.yandex.mobile.ads.impl.asq
    protected final aro<Vmap> a(arl arlVar, int i) {
        boolean z;
        if (200 == i) {
            z = arlVar.b == null || arlVar.b.length == 0 ? false : true;
        }
        if (z) {
            String strA = cc.a(arlVar);
            if (!TextUtils.isEmpty(strA)) {
                return a(strA);
            }
            return aro.a(new atj("Can't parse VMAP response"));
        }
        return aro.a(new arz(v.a(r.a(arlVar).a()).b()));
    }
}
