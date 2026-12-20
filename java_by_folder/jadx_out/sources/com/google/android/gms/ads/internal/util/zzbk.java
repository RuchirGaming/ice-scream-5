package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzccm;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbk extends com.google.android.gms.internal.ads.zzbh {
    final /* synthetic */ byte[] zza;
    final /* synthetic */ Map zzb;
    final /* synthetic */ zzccm zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbk(zzbp zzbpVar, int i, String str, com.google.android.gms.internal.ads.zzah zzahVar, com.google.android.gms.internal.ads.zzag zzagVar, byte[] bArr, Map map, zzccm zzccmVar) {
        super(i, str, zzahVar, zzagVar);
        this.zza = bArr;
        this.zzb = map;
        this.zzc = zzccmVar;
    }

    @Override // com.google.android.gms.internal.ads.zzac
    public final Map<String, String> zzm() throws com.google.android.gms.internal.ads.zzk {
        Map<String, String> map = this.zzb;
        return map == null ? Collections.emptyMap() : map;
    }

    @Override // com.google.android.gms.internal.ads.zzac
    public final byte[] zzn() throws com.google.android.gms.internal.ads.zzk {
        byte[] bArr = this.zza;
        if (bArr == null) {
            return null;
        }
        return bArr;
    }

    @Override // com.google.android.gms.internal.ads.zzbh, com.google.android.gms.internal.ads.zzac
    protected final /* bridge */ /* synthetic */ void zzs(String str) {
        zzs(str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.ads.zzbh
    /* JADX INFO: renamed from: zzz */
    public final void zzs(String str) {
        this.zzc.zze(str);
        super.zzs(str);
    }
}
