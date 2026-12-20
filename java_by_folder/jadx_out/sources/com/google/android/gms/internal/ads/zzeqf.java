package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzcvq;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzeqf<R extends zzcvq<? extends zzcsn>> {
    private final zzeuv zza;
    private final zzeqh zzb;
    private final zzeqi<R> zzc;
    private final Executor zzd;
    private zzeqe zze;

    public zzeqf(zzeuv zzeuvVar, zzeqh zzeqhVar, zzeqi<R> zzeqiVar, Executor executor) {
        this.zza = zzeuvVar;
        this.zzb = zzeqhVar;
        this.zzc = zzeqiVar;
        this.zzd = executor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Deprecated
    public final zzevf zze() {
        zzetk zzetkVarZza = this.zzc.zza(this.zzb).zzf().zza();
        return this.zza.zzd(zzetkVarZza.zzd, zzetkVarZza.zzf, zzetkVarZza.zzj);
    }

    public final zzfla<zzeqe> zza() {
        zzfla zzflaVarZzf;
        zzeqe zzeqeVar = this.zze;
        if (zzeqeVar != null) {
            return zzfks.zza(zzeqeVar);
        }
        if (zzbhh.zza.zze().booleanValue()) {
            zzcvp<R> zzcvpVarZza = this.zzc.zza(this.zzb);
            zzcvpVarZza.zzg(new zzepr(this.zza.zze().zzf));
            zzflaVarZzf = zzfks.zzf(zzfks.zzj(zzfkj.zzw((zzfla) zzcvpVarZza.zzf().zzc().zze(this.zza.zze())), new zzeqd(this), this.zzd), zzduo.class, new zzeqc(this), this.zzd);
        } else {
            zzeqe zzeqeVar2 = new zzeqe(null, zze(), null);
            this.zze = zzeqeVar2;
            zzflaVarZzf = zzfks.zza(zzeqeVar2);
        }
        return zzfks.zzj(zzflaVarZzf, zzeqb.zza, this.zzd);
    }
}
