package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Clock;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdbh {
    private final Set<zzdcx<zzazi>> zza;
    private final Set<zzdcx<zzcwh>> zzb;
    private final Set<zzdcx<zzcwz>> zzc;
    private final Set<zzdcx<zzcye>> zzd;
    private final Set<zzdcx<zzcxt>> zze;
    private final Set<zzdcx<zzcxx>> zzf;
    private final Set<zzdcx<zzcwk>> zzg;
    private final Set<zzdcx<zzcwv>> zzh;
    private final Set<zzdcx<zzfaw>> zzi;
    private final Set<zzdcx<zzajc>> zzj;
    private final Set<zzdcx<zzcyp>> zzk;
    private final Set<zzdcx<com.google.android.gms.ads.internal.overlay.zzo>> zzl;
    private final Set<zzdcx<zzcyy>> zzm;
    private final zzeqg zzn;
    private zzcwj zzo;
    private zzebo zzp;

    /* synthetic */ zzdbh(zzdbg zzdbgVar, zzdbf zzdbfVar) {
        this.zza = zzdbgVar.zzc;
        this.zzc = zzdbgVar.zze;
        this.zzd = zzdbgVar.zzf;
        this.zzb = zzdbgVar.zzd;
        this.zze = zzdbgVar.zzg;
        this.zzf = zzdbgVar.zza;
        this.zzg = zzdbgVar.zzh;
        this.zzh = zzdbgVar.zzk;
        this.zzi = zzdbgVar.zzi;
        this.zzj = zzdbgVar.zzj;
        this.zzk = zzdbgVar.zzl;
        this.zzn = zzdbgVar.zzn;
        this.zzl = zzdbgVar.zzm;
        this.zzm = zzdbgVar.zzb;
    }

    public final Set<zzdcx<zzcwh>> zza() {
        return this.zzb;
    }

    public final Set<zzdcx<zzcxt>> zzb() {
        return this.zze;
    }

    public final Set<zzdcx<zzcwk>> zzc() {
        return this.zzg;
    }

    public final Set<zzdcx<zzcwv>> zzd() {
        return this.zzh;
    }

    public final Set<zzdcx<zzfaw>> zze() {
        return this.zzi;
    }

    public final Set<zzdcx<zzajc>> zzf() {
        return this.zzj;
    }

    public final Set<zzdcx<zzazi>> zzg() {
        return this.zza;
    }

    public final Set<zzdcx<zzcwz>> zzh() {
        return this.zzc;
    }

    public final Set<zzdcx<zzcye>> zzi() {
        return this.zzd;
    }

    public final Set<zzdcx<zzcyp>> zzj() {
        return this.zzk;
    }

    public final Set<zzdcx<zzcyy>> zzk() {
        return this.zzm;
    }

    final Set<zzdcx<zzcxx>> zzl() {
        return this.zzf;
    }

    public final Set<zzdcx<com.google.android.gms.ads.internal.overlay.zzo>> zzm() {
        return this.zzl;
    }

    public final zzeqg zzn() {
        return this.zzn;
    }

    public final zzcwj zzo(Set<zzdcx<zzcwk>> set) {
        if (this.zzo == null) {
            this.zzo = new zzcwj(set);
        }
        return this.zzo;
    }

    public final zzebo zzp(Clock clock, zzebp zzebpVar, zzdyf zzdyfVar) {
        if (this.zzp == null) {
            this.zzp = new zzebo(clock, zzebpVar, zzdyfVar);
        }
        return this.zzp;
    }
}
