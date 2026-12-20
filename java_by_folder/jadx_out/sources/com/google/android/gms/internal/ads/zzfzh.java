package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfzh extends zzfzi {
    private zzfzh() {
        super(null);
    }

    /* synthetic */ zzfzh(zzfzf zzfzfVar) {
        super(null);
    }

    @Override // com.google.android.gms.internal.ads.zzfzi
    final <L> List<L> zza(Object obj, long j) {
        zzfyv zzfyvVar = (zzfyv) zzgbi.zzn(obj, j);
        if (zzfyvVar.zza()) {
            return zzfyvVar;
        }
        int size = zzfyvVar.size();
        zzfyv zzfyvVarZze = zzfyvVar.zze(size == 0 ? 10 : size + size);
        zzgbi.zzo(obj, j, zzfyvVarZze);
        return zzfyvVarZze;
    }

    @Override // com.google.android.gms.internal.ads.zzfzi
    final void zzb(Object obj, long j) {
        ((zzfyv) zzgbi.zzn(obj, j)).zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzfzi
    final <E> void zzc(Object obj, Object obj2, long j) {
        zzfyv zzfyvVarZze = (zzfyv) zzgbi.zzn(obj, j);
        zzfyv zzfyvVar = (zzfyv) zzgbi.zzn(obj2, j);
        int size = zzfyvVarZze.size();
        int size2 = zzfyvVar.size();
        if (size > 0 && size2 > 0) {
            if (!zzfyvVarZze.zza()) {
                zzfyvVarZze = zzfyvVarZze.zze(size2 + size);
            }
            zzfyvVarZze.addAll(zzfyvVar);
        }
        if (size > 0) {
            zzfyvVar = zzfyvVarZze;
        }
        zzgbi.zzo(obj, j, zzfyvVar);
    }
}
