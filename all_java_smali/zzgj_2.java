package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzgj extends zzhg {
    private static final zzhh<zzdy> zzi = new zzhh<>();
    private final Context zzj;

    public zzgj(zzfy zzfyVar, String str, String str2, zzcn zzcnVar, int i, int i2, Context context, zzce zzceVar) {
        super(zzfyVar, "p0TRkXE/NcSM6BGJMq+2rh+IfZ8Yp9IA3qvak/Mk1iX+ge9M5970NOJ17+Rrke0X", "xE1tXj7CYUbdHr3leN0Im7M6KUUnC9YYnjqy9MQetUk=", zzcnVar, i, 27);
        this.zzj = context;
    }

    @Override // com.google.android.gms.internal.ads.zzhg
    protected final void zza() throws IllegalAccessException, InvocationTargetException {
        zzcj zzcjVar;
        zzdy zzdyVar;
        AtomicReference<zzdy> atomicReferenceZza = zzi.zza(this.zzj.getPackageName());
        synchronized (atomicReferenceZza) {
            zzdy zzdyVar2 = atomicReferenceZza.get();
            if (zzdyVar2 == null || zzgb.zzc(zzdyVar2.zza) || zzdyVar2.zza.equals(ExifInterface.LONGITUDE_EAST) || zzdyVar2.zza.equals("0000000000000000000000000000000000000000000000000000000000000000")) {
                String strZzc = null;
                if (zzgb.zzc(null)) {
                    zzcjVar = ((!zzgb.zzc(null) ? false : false).booleanValue() && this.zzb.zzj()) ? zzcj.ENUM_SIGNAL_SOURCE_GASS : zzcj.ENUM_SIGNAL_SOURCE_ADSHIELD;
                } else {
                    zzcjVar = zzcj.ENUM_SIGNAL_SOURCE_CALLER_PROVIDED;
                }
                zzdy zzdyVar3 = new zzdy((String) this.zzf.invoke(null, this.zzj, Boolean.valueOf(zzcjVar == zzcj.ENUM_SIGNAL_SOURCE_ADSHIELD), (Boolean) zzbba.zzc().zzb(zzbfq.zzbw), (String) zzbba.zzc().zzb(zzbfq.zzbx)));
                if (zzgb.zzc(zzdyVar3.zza) || zzdyVar3.zza.equals(ExifInterface.LONGITUDE_EAST)) {
                    int iOrdinal = zzcjVar.ordinal();
                    if (iOrdinal == 3) {
                        try {
                            if (this.zzb.zzn() != null) {
                                this.zzb.zzn().get();
                            }
                            zzdc zzdcVarZzm = this.zzb.zzm();
                            if (zzdcVarZzm != null && zzdcVarZzm.zza()) {
                                strZzc = zzdcVarZzm.zzc();
                            }
                        } catch (InterruptedException | ExecutionException unused) {
                        }
                        if (!zzgb.zzc(strZzc)) {
                            zzdyVar3.zza = strZzc;
                        }
                    } else if (iOrdinal == 4) {
                        throw null;
                    }
                }
                atomicReferenceZza.set(zzdyVar3);
            }
            zzdyVar = atomicReferenceZza.get();
        }
        synchronized (this.zze) {
            if (zzdyVar != null) {
                this.zze.zzo(zzdyVar.zza);
                this.zze.zzu(zzdyVar.zzb);
                this.zze.zzt(zzdyVar.zzc);
                this.zze.zzD(zzdyVar.zzd);
                this.zze.zzE(zzdyVar.zze);
            }
        }
    }
}
