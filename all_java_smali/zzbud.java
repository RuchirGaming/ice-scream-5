package com.google.android.gms.internal.ads;

import android.content.DialogInterface;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbud implements DialogInterface.OnClickListener {
    final /* synthetic */ zzbuf zza;

    zzbud(zzbuf zzbufVar) {
        this.zza = zzbufVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        Intent intentZzb = this.zza.zzb();
        com.google.android.gms.ads.internal.zzs.zzc();
        com.google.android.gms.ads.internal.util.zzr.zzO(this.zza.zzb, intentZzb);
    }
}
