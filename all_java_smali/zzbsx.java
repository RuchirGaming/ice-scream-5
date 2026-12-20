package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbsx extends zzhq implements zzbsz {
    zzbsx(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IBannerCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbsz
    public final void zze(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzbp(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbsz
    public final void zzf(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString("Adapter returned null.");
        zzbp(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbsz
    public final void zzg(zzazm zzazmVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, zzazmVar);
        zzbp(3, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbsz
    public final void zzh(zzbrn zzbrnVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, zzbrnVar);
        zzbp(4, parcelZza);
    }
}
