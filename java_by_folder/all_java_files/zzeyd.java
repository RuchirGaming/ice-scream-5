package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.ironsource.mediationsdk.utils.GeneralPropertiesWorker;
import com.tapjoy.TapjoyConstants;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeyd {
    private final Context zza;
    private final String zzb;
    private final String zzc;

    public zzeyd(Context context, zzcct zzcctVar) {
        this.zza = context;
        this.zzb = context.getPackageName();
        this.zzc = zzcctVar.zza;
    }

    public final void zza(Map<String, String> map) {
        map.put("s", "gmob_sdk");
        map.put("v", ExifInterface.GPS_MEASUREMENT_3D);
        map.put("os", Build.VERSION.RELEASE);
        map.put("api_v", Build.VERSION.SDK);
        com.google.android.gms.ads.internal.zzs.zzc();
        map.put("device", com.google.android.gms.ads.internal.util.zzr.zzx());
        map.put(TapjoyConstants.TJC_APP_PLACEMENT, this.zzb);
        com.google.android.gms.ads.internal.zzs.zzc();
        map.put("is_lite_sdk", true != com.google.android.gms.ads.internal.util.zzr.zzH(this.zza) ? "0" : "1");
        List<String> listZzd = zzbfq.zzd();
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzeW)).booleanValue()) {
            listZzd.addAll(com.google.android.gms.ads.internal.zzs.zzg().zzl().zzn().zzh());
        }
        map.put("e", TextUtils.join(",", listZzd));
        map.put(GeneralPropertiesWorker.SDK_VERSION, this.zzc);
    }
}
