package com.google.android.gms.internal.ads;

import com.ironsource.sdk.constants.Constants;
import com.yandex.mobile.ads.video.tracking.Tracker;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbll implements zzblp<zzcib> {
    zzbll() {
    }

    @Override // com.google.android.gms.internal.ads.zzblp
    public final /* bridge */ /* synthetic */ void zza(zzcib zzcibVar, Map map) {
        zzcib zzcibVar2 = zzcibVar;
        String str = (String) map.get(Constants.ParametersKeys.ACTION);
        if (Tracker.Events.CREATIVE_PAUSE.equals(str)) {
            zzcibVar2.zzbv();
        } else if (Tracker.Events.CREATIVE_RESUME.equals(str)) {
            zzcibVar2.zzbw();
        }
    }
}
