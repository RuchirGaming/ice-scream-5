package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import android.os.RemoteException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbnd extends zzbna {
    final /* synthetic */ zzcde zza;

    zzbnd(zzbne zzbneVar, zzcde zzcdeVar) {
        this.zza = zzcdeVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbnb
    public final void zzb(ParcelFileDescriptor parcelFileDescriptor) throws RemoteException {
        this.zza.zzc(parcelFileDescriptor);
    }
}
