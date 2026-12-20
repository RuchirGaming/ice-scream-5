package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Binder;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbni implements zzv {
    private volatile zzbmv zza;
    private final Context zzb;

    public zzbni(Context context) {
        this.zzb = context;
    }

    static /* synthetic */ void zzb(zzbni zzbniVar) {
        if (zzbniVar.zza == null) {
            return;
        }
        zzbniVar.zza.disconnect();
        Binder.flushPendingCommands();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzv
    public final zzy zza(zzac<?> zzacVar) throws zzal {
        Parcelable.Creator<zzbmw> creator = zzbmw.CREATOR;
        Map<String, String> mapZzm = zzacVar.zzm();
        int size = mapZzm.size();
        String[] strArr = new String[size];
        String[] strArr2 = new String[size];
        int i = 0;
        int i2 = 0;
        for (Map.Entry<String, String> entry : mapZzm.entrySet()) {
            strArr[i2] = entry.getKey();
            strArr2[i2] = entry.getValue();
            i2++;
        }
        zzbmw zzbmwVar = new zzbmw(zzacVar.zzh(), strArr, strArr2);
        long jElapsedRealtime = com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime();
        try {
            zzcde zzcdeVar = new zzcde();
            this.zza = new zzbmv(this.zzb, com.google.android.gms.ads.internal.zzs.zzq().zza(), new zzbng(this, zzcdeVar), new zzbnh(this, zzcdeVar));
            this.zza.checkAvailabilityAndConnect();
            zzfla zzflaVarZzh = zzfks.zzh(zzfks.zzi(zzcdeVar, new zzbne(this, zzbmwVar), zzccz.zza), ((Integer) zzbba.zzc().zzb(zzbfq.zzcI)).intValue(), TimeUnit.MILLISECONDS, zzccz.zzd);
            zzflaVarZzh.zze(new zzbnf(this), zzccz.zza);
            ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) zzflaVarZzh.get();
            long jElapsedRealtime2 = com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime();
            StringBuilder sb = new StringBuilder(52);
            sb.append("Http assets remote cache took ");
            sb.append(jElapsedRealtime2 - jElapsedRealtime);
            sb.append("ms");
            com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
            zzbmy zzbmyVar = (zzbmy) new zzbxd(parcelFileDescriptor).zza(zzbmy.CREATOR);
            if (zzbmyVar == null) {
                return null;
            }
            if (zzbmyVar.zza) {
                throw new zzal(zzbmyVar.zzb);
            }
            if (zzbmyVar.zze.length != zzbmyVar.zzf.length) {
                return null;
            }
            HashMap map = new HashMap();
            while (true) {
                String[] strArr3 = zzbmyVar.zze;
                if (i >= strArr3.length) {
                    return new zzy(zzbmyVar.zzc, zzbmyVar.zzd, map, zzbmyVar.zzg, zzbmyVar.zzh);
                }
                map.put(strArr3[i], zzbmyVar.zzf[i]);
                i++;
            }
        } catch (InterruptedException | ExecutionException unused) {
            long jElapsedRealtime3 = com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime();
            StringBuilder sb2 = new StringBuilder(52);
            sb2.append("Http assets remote cache took ");
            sb2.append(jElapsedRealtime3 - jElapsedRealtime);
            sb2.append("ms");
            com.google.android.gms.ads.internal.util.zze.zza(sb2.toString());
            return null;
        } catch (Throwable th) {
            long jElapsedRealtime4 = com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime();
            StringBuilder sb3 = new StringBuilder(52);
            sb3.append("Http assets remote cache took ");
            sb3.append(jElapsedRealtime4 - jElapsedRealtime);
            sb3.append("ms");
            com.google.android.gms.ads.internal.util.zze.zza(sb3.toString());
            throw th;
        }
    }
}
