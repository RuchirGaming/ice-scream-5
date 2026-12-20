package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzfzu;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfmb<KeyFormatProtoT extends zzfzu, KeyProtoT extends zzfzu> {
    final zzfmd<KeyFormatProtoT, KeyProtoT> zza;

    zzfmb(zzfmd<KeyFormatProtoT, KeyProtoT> zzfmdVar) {
        this.zza = zzfmdVar;
    }

    final KeyProtoT zza(zzfxj zzfxjVar) throws GeneralSecurityException, zzfyy {
        zzfzu zzfzuVarZzc = this.zza.zzc(zzfxjVar);
        this.zza.zzb(zzfzuVarZzc);
        return this.zza.zzd(zzfzuVarZzc);
    }
}
