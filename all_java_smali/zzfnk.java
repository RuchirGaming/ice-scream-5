package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfnk extends zzfmd<zzfqp, zzfqm> {
    final /* synthetic */ zzfnl zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfnk(zzfnl zzfnlVar, Class cls) {
        super(cls);
        this.zza = zzfnlVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ void zzb(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfqp zzfqpVar = (zzfqp) zzfzuVar;
        zzfwh.zza(zzfqpVar.zzc());
        if (zzfqpVar.zza().zza() != 12 && zzfqpVar.zza().zza() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfzu zzc(zzfxj zzfxjVar) throws zzfyy {
        return zzfqp.zzd(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfqm zzd(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfqp zzfqpVar = (zzfqp) zzfzuVar;
        zzfql zzfqlVarZzf = zzfqm.zzf();
        zzfqlVarZzf.zzc(zzfxj.zzt(zzfwf.zza(zzfqpVar.zzc())));
        zzfqlVarZzf.zzb(zzfqpVar.zza());
        zzfqlVarZzf.zza(0);
        return zzfqlVarZzf.zzah();
    }
}
