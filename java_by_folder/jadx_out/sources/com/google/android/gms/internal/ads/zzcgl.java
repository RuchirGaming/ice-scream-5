package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcgl implements Iterable<zzcgk> {
    private final List<zzcgk> zza = new ArrayList();

    static final zzcgk zzc(zzceu zzceuVar) {
        for (zzcgk zzcgkVar : com.google.android.gms.ads.internal.zzs.zzy()) {
            if (zzcgkVar.zza == zzceuVar) {
                return zzcgkVar;
            }
        }
        return null;
    }

    public static final boolean zzd(zzceu zzceuVar) {
        zzcgk zzcgkVarZzc = zzc(zzceuVar);
        if (zzcgkVarZzc == null) {
            return false;
        }
        zzcgkVarZzc.zzb.zzg();
        return true;
    }

    @Override // java.lang.Iterable
    public final Iterator<zzcgk> iterator() {
        return this.zza.iterator();
    }

    public final void zza(zzcgk zzcgkVar) {
        this.zza.add(zzcgkVar);
    }

    public final void zzb(zzcgk zzcgkVar) {
        this.zza.remove(zzcgkVar);
    }
}
