package com.google.android.gms.internal.ads;

import java.security.GeneralSecurityException;
import java.security.KeyPair;
import java.security.interfaces.ECPrivateKey;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECPoint;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfoo extends zzfmd<zzfry, zzfse> {
    final /* synthetic */ zzfop zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfoo(zzfop zzfopVar, Class cls) {
        super(cls);
        this.zza = zzfopVar;
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ void zzb(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfoy.zza(((zzfry) zzfzuVar).zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfzu zzc(zzfxj zzfxjVar) throws zzfyy {
        return zzfry.zzc(zzfxjVar, zzfxy.zza());
    }

    @Override // com.google.android.gms.internal.ads.zzfmd
    public final /* bridge */ /* synthetic */ zzfse zzd(zzfzu zzfzuVar) throws GeneralSecurityException {
        zzfry zzfryVar = (zzfry) zzfzuVar;
        KeyPair keyPairZzc = zzfvm.zzc(zzfvm.zzd(zzfoy.zzc(zzfryVar.zza().zza().zza())));
        ECPublicKey eCPublicKey = (ECPublicKey) keyPairZzc.getPublic();
        ECPrivateKey eCPrivateKey = (ECPrivateKey) keyPairZzc.getPrivate();
        ECPoint w = eCPublicKey.getW();
        zzfsg zzfsgVarZzg = zzfsh.zzg();
        zzfsgVarZzg.zza(0);
        zzfsgVarZzg.zzb(zzfryVar.zza());
        zzfsgVarZzg.zzc(zzfxj.zzt(w.getAffineX().toByteArray()));
        zzfsgVarZzg.zzd(zzfxj.zzt(w.getAffineY().toByteArray()));
        zzfsh zzfshVarZzah = zzfsgVarZzg.zzah();
        zzfsd zzfsdVarZzf = zzfse.zzf();
        zzfsdVarZzf.zza(0);
        zzfsdVarZzf.zzb(zzfshVarZzah);
        zzfsdVarZzf.zzc(zzfxj.zzt(eCPrivateKey.getS().toByteArray()));
        return zzfsdVarZzf.zzah();
    }
}
