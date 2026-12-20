package com.google.android.gms.internal.ads;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzexc<O> {
    final /* synthetic */ zzexd zza;
    private final Object zzb;
    private final String zzc;
    private final zzfla<?> zzd;
    private final List<zzfla<?>> zze;
    private final zzfla<O> zzf;

    private zzexc(zzexd zzexdVar, zzexd zzexdVar2, String str, zzfla zzflaVar, List<zzfla> list, zzfla<O> zzflaVar2) {
        this.zza = zzexdVar;
        this.zzb = zzexdVar2;
        this.zzc = str;
        this.zzd = zzflaVar;
        this.zze = list;
        this.zzf = zzflaVar2;
    }

    public final zzexc<O> zza(String str) {
        return new zzexc<>(this.zza, this.zzb, str, this.zzd, this.zze, this.zzf);
    }

    public final <O2> zzexc<O2> zzb(final zzewp<O, O2> zzewpVar) {
        return zzc(new zzfjz(zzewpVar) { // from class: com.google.android.gms.internal.ads.zzewx
            private final zzewp zza;

            {
                this.zza = zzewpVar;
            }

            @Override // com.google.android.gms.internal.ads.zzfjz
            public final zzfla zza(Object obj) {
                return zzfks.zza(this.zza.zza(obj));
            }
        });
    }

    public final <O2> zzexc<O2> zzc(zzfjz<O, O2> zzfjzVar) {
        return zzd(zzfjzVar, this.zza.zzb);
    }

    public final <O2> zzexc<O2> zzd(zzfjz<O, O2> zzfjzVar, Executor executor) {
        return new zzexc<>(this.zza, this.zzb, this.zzc, this.zzd, this.zze, zzfks.zzi(this.zzf, zzfjzVar, executor));
    }

    public final <O2> zzexc<O2> zze(final zzfla<O2> zzflaVar) {
        return zzd(new zzfjz(zzflaVar) { // from class: com.google.android.gms.internal.ads.zzewy
            private final zzfla zza;

            {
                this.zza = zzflaVar;
            }

            @Override // com.google.android.gms.internal.ads.zzfjz
            public final zzfla zza(Object obj) {
                return this.zza;
            }
        }, zzccz.zzf);
    }

    public final <T extends Throwable> zzexc<O> zzf(Class<T> cls, final zzewp<T, O> zzewpVar) {
        return zzg(cls, new zzfjz(zzewpVar) { // from class: com.google.android.gms.internal.ads.zzewz
            private final zzewp zza;

            {
                this.zza = zzewpVar;
            }

            @Override // com.google.android.gms.internal.ads.zzfjz
            public final zzfla zza(Object obj) {
                return zzfks.zza("");
            }
        });
    }

    public final <T extends Throwable> zzexc<O> zzg(Class<T> cls, zzfjz<T, O> zzfjzVar) {
        zzexd zzexdVar = this.zza;
        return new zzexc<>(zzexdVar, this.zzb, this.zzc, this.zzd, this.zze, zzfks.zzg(this.zzf, cls, zzfjzVar, zzexdVar.zzb));
    }

    public final zzexc<O> zzh(long j, TimeUnit timeUnit) {
        zzexd zzexdVar = this.zza;
        return new zzexc<>(zzexdVar, this.zzb, this.zzc, this.zzd, this.zze, zzfks.zzh(this.zzf, j, timeUnit, zzexdVar.zzc));
    }

    public final zzewr zzi() {
        Object obj = this.zzb;
        String strZzc = this.zzc;
        if (strZzc == null) {
            strZzc = this.zza.zzc(obj);
        }
        final zzewr zzewrVar = new zzewr(obj, strZzc, this.zzf);
        this.zza.zzd.zza(zzewrVar);
        this.zzd.zze(new Runnable(this, zzewrVar) { // from class: com.google.android.gms.internal.ads.zzexa
            private final zzexc zza;
            private final zzewr zzb;

            {
                this.zza = this;
                this.zzb = zzewrVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                zzexc zzexcVar = this.zza;
                zzexcVar.zza.zzd.zzb(this.zzb);
            }
        }, zzccz.zzf);
        zzfks.zzp(zzewrVar, new zzexb(this, zzewrVar), zzccz.zzf);
        return zzewrVar;
    }

    public final zzexc<O> zzj(Object obj) {
        return this.zza.zza(obj, zzi());
    }
}
