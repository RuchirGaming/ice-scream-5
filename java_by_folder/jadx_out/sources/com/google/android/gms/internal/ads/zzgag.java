package com.google.android.gms.internal.ads;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzgag extends zzfxc {
    final zzgai zza;
    zzfxe zzb = zzb();
    final /* synthetic */ zzgaj zzc;

    zzgag(zzgaj zzgajVar) {
        this.zzc = zzgajVar;
        this.zza = new zzgai(this.zzc, null);
    }

    private final zzfxe zzb() {
        if (this.zza.hasNext()) {
            return this.zza.next().iterator();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    @Override // com.google.android.gms.internal.ads.zzfxe
    public final byte zza() {
        zzfxe zzfxeVar = this.zzb;
        if (zzfxeVar == null) {
            throw new NoSuchElementException();
        }
        byte bZza = zzfxeVar.zza();
        if (!this.zzb.hasNext()) {
            this.zzb = zzb();
        }
        return bZza;
    }
}
