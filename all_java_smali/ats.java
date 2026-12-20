package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.net.Uri;
import com.google.android.exoplayer2.C;
import com.ironsource.sdk.constants.Events;
import com.yandex.mobile.ads.video.RequestListener;
import com.yandex.mobile.ads.video.VastRequestConfiguration;
import java.util.Random;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ats {
    public static arm<atg> a(Context context, hg hgVar, VastRequestConfiguration vastRequestConfiguration, Object obj, RequestListener<atg> requestListener) {
        com.yandex.mobile.ads.video.models.vmap.b bVar = new com.yandex.mobile.ads.video.models.vmap.b(vastRequestConfiguration);
        awn awnVar = new awn(bVar);
        Uri.Builder builderAppendQueryParameter = Uri.parse(bVar.a().a()).buildUpon().appendQueryParameter(Events.CHARSET, C.UTF8_NAME).appendQueryParameter("rnd", Integer.toString(new Random().nextInt(89999999) + 10000000));
        hr hrVarF = hgVar.f();
        atr.a(builderAppendQueryParameter, vastRequestConfiguration.getParameters());
        atr.a(builderAppendQueryParameter, "video-session-id", bVar.d());
        atr.a(builderAppendQueryParameter, "uuid", hrVarF.b());
        atr.a(builderAppendQueryParameter, "mauid", hrVarF.c());
        new atq(context, hgVar).a(context, builderAppendQueryParameter);
        atv atvVar = new atv(context, builderAppendQueryParameter.build().toString(), new atp.b(requestListener), vastRequestConfiguration, awnVar);
        atvVar.a(obj);
        return atvVar;
    }
}
