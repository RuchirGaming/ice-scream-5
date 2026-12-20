package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfnh extends zzfmd<zzfqg, zzfqd> {
    final /* synthetic */ zzfni zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfnh(zzfni zzfniVar, Class cls) {
        super(cls);
        this.zza = zzfniVar;
    }

    public static final zzfqd zzf(zzfqg zzfqgVar) throws GeneralSecurityException {
        zzfqc zzfqcVarZzf = zzfqd.zzf();
        zzfqcVarZzf.zzb(zzfqgVar.zza());
        zzfqcVarZzf.zzc(zzfxj.zzt(zzfwf.zza(zzfqgVar.zzc())));
        zzfqcVarZzf.zza(0);
        return zzfqcVarZzf.zzah();
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfzu zzc(zzfxj zzfxjVar) throws zzfyy {
        return zzfqg.zzd(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfqd zzd(zzfzu zzfzuVar) throws GeneralSecurityException {
        return zzf((zzfqg) zzfzuVar);
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final void zzb(zzfqg zzfqgVar) throws GeneralSecurityException {
        zzfwh.zza(zzfqgVar.zzc());
        zzfni zzfniVar = this.zza;
        zzfni.zzl(zzfqgVar.zza());
    }
}
