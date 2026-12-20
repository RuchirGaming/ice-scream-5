package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzedx implements zzgdq<zzedw> {
    private final zzgeb<Context> zza;
    private final zzgeb<zzder> zzb;

    public zzedx(zzgeb<Context> zzgebVar, zzgeb<zzder> zzgebVar2) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzedw zzb() {
        return new zzedw(this.zza.zzb(), this.zzb.zzb());
    }
}
