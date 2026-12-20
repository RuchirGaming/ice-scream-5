package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbym extends zzhq implements zzbyo {
    zzbym(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final void zzb(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzbp(5, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final void zzc(zzazs zzazsVar, zzbyv zzbyvVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, zzazsVar);
        zzhs.zzf(parcelZza, zzbyvVar);
        zzbp(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final void zzd(zzazs zzazsVar, zzbyv zzbyvVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, zzazsVar);
        zzhs.zzf(parcelZza, zzbyvVar);
        zzbp(14, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final void zze(zzbyr zzbyrVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, zzbyrVar);
        zzbp(2, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final void zzf(zzbda zzbdaVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, zzbdaVar);
        zzbp(8, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final Bundle zzg() throws RemoteException {
        Parcel parcelZzbo = zzbo(9, zza());
        Bundle bundle = (Bundle) zzhs.zzc(parcelZzbo, Bundle.CREATOR);
        parcelZzbo.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final void zzh(zzbzc zzbzcVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, zzbzcVar);
        zzbp(7, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final boolean zzi() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final String zzj() throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final void zzk(IObjectWrapper iObjectWrapper, boolean z) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final zzbyl zzl() throws RemoteException {
        zzbyl zzbyjVar;
        Parcel parcelZzbo = zzbo(11, zza());
        IBinder strongBinder = parcelZzbo.readStrongBinder();
        if (strongBinder == null) {
            zzbyjVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardItem");
            zzbyjVar = iInterfaceQueryLocalInterface instanceof zzbyl ? (zzbyl) iInterfaceQueryLocalInterface : new zzbyj(strongBinder);
        }
        parcelZzbo.recycle();
        return zzbyjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final zzbdg zzm() throws RemoteException {
        Parcel parcelZzbo = zzbo(12, zza());
        zzbdg zzbdgVarZzb = zzbdf.zzb(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbdgVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final void zzn(zzbdd zzbddVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, zzbddVar);
        zzbp(13, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final void zzo(boolean z) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzb(parcelZza, z);
        zzbp(15, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbyo
    public final void zzp(zzbyw zzbywVar) throws RemoteException {
        throw null;
    }
}
