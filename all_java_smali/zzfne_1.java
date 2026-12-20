package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfne extends zzfmd<zzfqa, zzfpx> {
    final /* synthetic */ zzfnf zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfne(zzfnf zzfnfVar, Class cls) {
        super(cls);
        this.zza = zzfnfVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ void zzb(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfqa zzfqaVar = (zzfqa) zzfzuVar;
        ((zzfnh) new zzfni().zzi()).zzb(zzfqaVar.zza());
        new zzfpg().zzi().zzb(zzfqaVar.zzc());
        zzfwh.zza(zzfqaVar.zza().zzc());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfzu zzc(zzfxj zzfxjVar) throws zzfyy {
        return zzfqa.zzd(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfpx zzd(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfqa zzfqaVar = (zzfqa) zzfzuVar;
        new zzfni();
        zzfqd zzfqdVarZzf = zzfnh.zzf(zzfqaVar.zza());
        zzfsr zzfsrVarZzd = new zzfpg().zzi().zzd(zzfqaVar.zzc());
        zzfpw zzfpwVarZzf = zzfpx.zzf();
        zzfpwVarZzf.zzb(zzfqdVarZzf);
        zzfpwVarZzf.zzc(zzfsrVarZzd);
        zzfpwVarZzf.zza(0);
        return zzfpwVarZzf.zzah();
    }
}
