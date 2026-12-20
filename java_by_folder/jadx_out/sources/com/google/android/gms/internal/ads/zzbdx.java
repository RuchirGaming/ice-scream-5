package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbdx extends zzbnp {
    final /* synthetic */ zzbdy zza;

    /* synthetic */ zzbdx(zzbdy zzbdyVar, zzbdv zzbdvVar) {
        this.zza = zzbdyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbnq
    public final void zzb(List<zzbnj> list) throws RemoteException {
        zzbdy.zzq(this.zza, false);
        zzbdy.zzr(this.zza, true);
        zzbdy zzbdyVar = this.zza;
        InitializationStatus initializationStatusZzx = zzbdy.zzx(list);
        ArrayList arrayList = zzbdy.zza().zza;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((OnInitializationCompleteListener) arrayList.get(i)).onInitializationComplete(initializationStatusZzx);
        }
        zzbdy.zza().zza.clear();
    }
}
