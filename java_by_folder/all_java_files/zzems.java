package com.google.android.gms.internal.ads;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzems implements zzeld<zzemt> {
    final zzflb zza;
    final String zzb;
    final zzcbp zzc;

    public zzems(zzcbp zzcbpVar, zzflb zzflbVar, String str, byte[] bArr) {
        this.zzc = zzcbpVar;
        this.zza = zzflbVar;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzeld
    public final zzfla<zzemt> zza() {
        new zzcde();
        final zzfla zzflaVarZza = zzfks.zza(null);
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzdY)).booleanValue()) {
            zzflaVarZza = zzfks.zza(null);
        }
        final zzfla zzflaVarZza2 = zzfks.zza(null);
        return zzfks.zzn(zzflaVarZza, zzflaVarZza2).zza(new Callable(zzflaVarZza, zzflaVarZza2) { // from class: com.google.android.gms.internal.ads.zzemr
            private final zzfla zza;
            private final zzfla zzb;

            {
                this.zza = zzflaVarZza;
                this.zzb = zzflaVarZza2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new zzemt((String) this.zza.get(), (String) this.zzb.get());
            }
        }, zzccz.zza);
    }
}
