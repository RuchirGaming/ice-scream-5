package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.yandex.mobile.ads.video.VastRequestConfiguration;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class atv extends asq<VastRequestConfiguration, atg> {
    private final aup a;

    public atv(Context context, String str, asp.a<atg> aVar, VastRequestConfiguration vastRequestConfiguration, kd<VastRequestConfiguration, atg> kdVar) {
        super(context, 0, str, aVar, vastRequestConfiguration, kdVar);
        this.a = new aup();
    }

    @Override // com.yandex.mobile.ads.impl.asq
    protected final aro<atg> a(arl arlVar, int i) {
        atg atgVarA = this.a.a(arlVar);
        if (atgVarA != null) {
            if (!atgVarA.a().b().isEmpty()) {
                return aro.a(atgVarA, null);
            }
            return aro.a(new ati());
        }
        return aro.a(new atj("Can't parse VAST response."));
    }
}
