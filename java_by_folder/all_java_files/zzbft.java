package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Build;
import androidx.exifinterface.media.ExifInterface;
import com.tapjoy.TapjoyConstants;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbft {
    private final String zza = zzbgy.zzb.zze();
    private final Map<String, String> zzb;
    private final Context zzc;
    private final String zzd;

    public zzbft(Context context, String str) {
        this.zzc = context;
        this.zzd = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.zzb = linkedHashMap;
        linkedHashMap.put("s", "gmob_sdk");
        this.zzb.put("v", ExifInterface.GPS_MEASUREMENT_3D);
        this.zzb.put("os", Build.VERSION.RELEASE);
        this.zzb.put("api_v", Build.VERSION.SDK);
        Map<String, String> map = this.zzb;
        com.google.android.gms.ads.internal.zzs.zzc();
        map.put("device", com.google.android.gms.ads.internal.util.zzr.zzx());
        this.zzb.put(TapjoyConstants.TJC_APP_PLACEMENT, context.getApplicationContext() != null ? context.getApplicationContext().getPackageName() : context.getPackageName());
        Map<String, String> map2 = this.zzb;
        com.google.android.gms.ads.internal.zzs.zzc();
        map2.put("is_lite_sdk", true != com.google.android.gms.ads.internal.util.zzr.zzH(context) ? "0" : "1");
        Future<zzbxk> futureZza = com.google.android.gms.ads.internal.zzs.zzn().zza(this.zzc);
        try {
            this.zzb.put("network_coarse", Integer.toString(futureZza.get().zzk));
            this.zzb.put("network_fine", Integer.toString(futureZza.get().zzl));
        } catch (Exception e) {
            com.google.android.gms.ads.internal.zzs.zzg().zzg(e, "CsiConfiguration.CsiConfiguration");
        }
    }

    final String zza() {
        return this.zza;
    }

    final Context zzb() {
        return this.zzc;
    }

    final String zzc() {
        return this.zzd;
    }

    final Map<String, String> zzd() {
        return this.zzb;
    }
}
