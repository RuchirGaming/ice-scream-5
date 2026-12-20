package com.google.android.gms.internal.ads;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbfr {
    static List<String> zza() {
        ArrayList arrayList = new ArrayList();
        zzc(arrayList, zzbgs.zzd("gad:dynamite_module:experiment_id", ""));
        zzc(arrayList, zzbhb.zza);
        zzc(arrayList, zzbhb.zzb);
        zzc(arrayList, zzbhb.zzc);
        zzc(arrayList, zzbhb.zzd);
        zzc(arrayList, zzbhb.zze);
        zzc(arrayList, zzbhb.zzk);
        zzc(arrayList, zzbhb.zzf);
        zzc(arrayList, zzbhb.zzg);
        zzc(arrayList, zzbhb.zzh);
        zzc(arrayList, zzbhb.zzi);
        zzc(arrayList, zzbhb.zzj);
        return arrayList;
    }

    static List<String> zzb() {
        ArrayList arrayList = new ArrayList();
        zzc(arrayList, zzbhl.zza);
        return arrayList;
    }

    private static void zzc(List<String> list, zzbgs<String> zzbgsVar) {
        String strZze = zzbgsVar.zze();
        if (TextUtils.isEmpty(strZze)) {
            return;
        }
        list.add(strZze);
    }
}
