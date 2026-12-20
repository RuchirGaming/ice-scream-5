package com.google.android.gms.internal.ads;

import android.os.Handler;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaas {
    public final int zza;
    public final zzaaj zzb;
    private final CopyOnWriteArrayList<zzaar> zzc;

    public zzaas() {
        this(new CopyOnWriteArrayList(), 0, null, 0L);
    }

    private zzaas(CopyOnWriteArrayList<zzaar> copyOnWriteArrayList, int i, zzaaj zzaajVar, long j) {
        this.zzc = copyOnWriteArrayList;
        this.zza = i;
        this.zzb = zzaajVar;
    }

    private static final long zzn(long j) {
        long jZza = zzhx.zza(j);
        return jZza == C.TIME_UNSET ? C.TIME_UNSET : jZza;
    }

    public final zzaas zza(int i, zzaaj zzaajVar, long j) {
        return new zzaas(this.zzc, i, zzaajVar, 0L);
    }

    public final void zzb(Handler handler, zzaat zzaatVar) {
        this.zzc.add(new zzaar(handler, zzaatVar));
    }

    public final void zzc(zzaat zzaatVar) {
        for (zzaar zzaarVar : this.zzc) {
            if (zzaarVar.zzb == zzaatVar) {
                this.zzc.remove(zzaarVar);
            }
        }
    }

    public final void zzd(zzaaa zzaaaVar, int i, int i2, zzjq zzjqVar, int i3, Object obj, long j, long j2) {
        zze(zzaaaVar, new zzaaf(1, -1, null, 0, null, zzn(j), zzn(j2)));
    }

    public final void zze(final zzaaa zzaaaVar, final zzaaf zzaafVar) {
        for (zzaar zzaarVar : this.zzc) {
            final zzaat zzaatVar = zzaarVar.zzb;
            zzaht.zzj(zzaarVar.zza, new Runnable(this, zzaatVar, zzaaaVar, zzaafVar) { // from class: com.google.android.gms.internal.ads.zzaam
                private final zzaas zza;
                private final zzaat zzb;
                private final zzaaa zzc;
                private final zzaaf zzd;

                {
                    this.zza = this;
                    this.zzb = zzaatVar;
                    this.zzc = zzaaaVar;
                    this.zzd = zzaafVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    zzaas zzaasVar = this.zza;
                    this.zzb.zza(zzaasVar.zza, zzaasVar.zzb, this.zzc, this.zzd);
                }
            });
        }
    }

    public final void zzf(zzaaa zzaaaVar, int i, int i2, zzjq zzjqVar, int i3, Object obj, long j, long j2) {
        zzg(zzaaaVar, new zzaaf(1, -1, null, 0, null, zzn(j), zzn(j2)));
    }

    public final void zzg(final zzaaa zzaaaVar, final zzaaf zzaafVar) {
        for (zzaar zzaarVar : this.zzc) {
            final zzaat zzaatVar = zzaarVar.zzb;
            zzaht.zzj(zzaarVar.zza, new Runnable(this, zzaatVar, zzaaaVar, zzaafVar) { // from class: com.google.android.gms.internal.ads.zzaan
                private final zzaas zza;
                private final zzaat zzb;
                private final zzaaa zzc;
                private final zzaaf zzd;

                {
                    this.zza = this;
                    this.zzb = zzaatVar;
                    this.zzc = zzaaaVar;
                    this.zzd = zzaafVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    zzaas zzaasVar = this.zza;
                    this.zzb.zzbs(zzaasVar.zza, zzaasVar.zzb, this.zzc, this.zzd);
                }
            });
        }
    }

    public final void zzh(zzaaa zzaaaVar, int i, int i2, zzjq zzjqVar, int i3, Object obj, long j, long j2) {
        zzi(zzaaaVar, new zzaaf(1, -1, null, 0, null, zzn(j), zzn(j2)));
    }

    public final void zzi(final zzaaa zzaaaVar, final zzaaf zzaafVar) {
        for (zzaar zzaarVar : this.zzc) {
            final zzaat zzaatVar = zzaarVar.zzb;
            zzaht.zzj(zzaarVar.zza, new Runnable(this, zzaatVar, zzaaaVar, zzaafVar) { // from class: com.google.android.gms.internal.ads.zzaao
                private final zzaas zza;
                private final zzaat zzb;
                private final zzaaa zzc;
                private final zzaaf zzd;

                {
                    this.zza = this;
                    this.zzb = zzaatVar;
                    this.zzc = zzaaaVar;
                    this.zzd = zzaafVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    zzaas zzaasVar = this.zza;
                    this.zzb.zzbt(zzaasVar.zza, zzaasVar.zzb, this.zzc, this.zzd);
                }
            });
        }
    }

    public final void zzj(zzaaa zzaaaVar, int i, int i2, zzjq zzjqVar, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        zzk(zzaaaVar, new zzaaf(1, -1, null, 0, null, zzn(j), zzn(j2)), iOException, z);
    }

    public final void zzk(final zzaaa zzaaaVar, final zzaaf zzaafVar, final IOException iOException, final boolean z) {
        for (zzaar zzaarVar : this.zzc) {
            final zzaat zzaatVar = zzaarVar.zzb;
            zzaht.zzj(zzaarVar.zza, new Runnable(this, zzaatVar, zzaaaVar, zzaafVar, iOException, z) { // from class: com.google.android.gms.internal.ads.zzaap
                private final zzaas zza;
                private final zzaat zzb;
                private final zzaaa zzc;
                private final zzaaf zzd;
                private final IOException zze;
                private final boolean zzf;

                {
                    this.zza = this;
                    this.zzb = zzaatVar;
                    this.zzc = zzaaaVar;
                    this.zzd = zzaafVar;
                    this.zze = iOException;
                    this.zzf = z;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    zzaas zzaasVar = this.zza;
                    this.zzb.zzbr(zzaasVar.zza, zzaasVar.zzb, this.zzc, this.zzd, this.zze, this.zzf);
                }
            });
        }
    }

    public final void zzl(int i, zzjq zzjqVar, int i2, Object obj, long j) {
        zzm(new zzaaf(1, i, zzjqVar, 0, null, zzn(j), C.TIME_UNSET));
    }

    public final void zzm(final zzaaf zzaafVar) {
        for (zzaar zzaarVar : this.zzc) {
            final zzaat zzaatVar = zzaarVar.zzb;
            zzaht.zzj(zzaarVar.zza, new Runnable(this, zzaatVar, zzaafVar) { // from class: com.google.android.gms.internal.ads.zzaaq
                private final zzaas zza;
                private final zzaat zzb;
                private final zzaaf zzc;

                {
                    this.zza = this;
                    this.zzb = zzaatVar;
                    this.zzc = zzaafVar;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    zzaas zzaasVar = this.zza;
                    this.zzb.zzbu(zzaasVar.zza, zzaasVar.zzb, this.zzc);
                }
            });
        }
    }
}
