package com.google.android.gms.internal.ads;

import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzadw {
    private final CopyOnWriteArrayList<zzadv> zza = new CopyOnWriteArrayList<>();

    public final void zza(final int i, final long j, final long j2) {
        for (final zzadv zzadvVar : this.zza) {
            zzadv.zza(zzadvVar);
            zzadv.zzb(zzadvVar).post(new Runnable(zzadvVar, i, j, j2) { // from class: com.google.android.gms.internal.ads.zzadu
                private final zzadv zza;
                private final int zzb;
                private final long zzc;
                private final long zzd;

                {
                    this.zza = zzadvVar;
                    this.zzb = i;
                    this.zzc = j;
                    this.zzd = j2;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    zzadv zzadvVar2 = this.zza;
                    int i2 = this.zzb;
                    long j3 = this.zzc;
                    long j4 = this.zzd;
                    zzadv.zzc(zzadvVar2);
                    zzlr.zzm(i2, j3, j4);
                }
            });
        }
    }
}
