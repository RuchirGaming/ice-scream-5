package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbcc extends zzhq implements zzbce {
    zzbcc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // com.google.android.gms.internal.ads.zzbce
    public final zzbbu zzb(IObjectWrapper iObjectWrapper, zzazx zzazxVar, String str, zzbre zzbreVar, int i) throws RemoteException {
        zzbbu zzbbsVar;
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzd(parcelZza, zzazxVar);
        parcelZza.writeString(str);
        zzhs.zzf(parcelZza, zzbreVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbo = zzbo(1, parcelZza);
        IBinder strongBinder = parcelZzbo.readStrongBinder();
        if (strongBinder == null) {
            zzbbsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzbbsVar = iInterfaceQueryLocalInterface instanceof zzbbu ? (zzbbu) iInterfaceQueryLocalInterface : new zzbbs(strongBinder);
        }
        parcelZzbo.recycle();
        return zzbbsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbce
    public final zzbbu zzc(IObjectWrapper iObjectWrapper, zzazx zzazxVar, String str, zzbre zzbreVar, int i) throws RemoteException {
        zzbbu zzbbsVar;
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzd(parcelZza, zzazxVar);
        parcelZza.writeString(str);
        zzhs.zzf(parcelZza, zzbreVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbo = zzbo(2, parcelZza);
        IBinder strongBinder = parcelZzbo.readStrongBinder();
        if (strongBinder == null) {
            zzbbsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzbbsVar = iInterfaceQueryLocalInterface instanceof zzbbu ? (zzbbu) iInterfaceQueryLocalInterface : new zzbbs(strongBinder);
        }
        parcelZzbo.recycle();
        return zzbbsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbce
    public final zzbbq zzd(IObjectWrapper iObjectWrapper, String str, zzbre zzbreVar, int i) throws RemoteException {
        zzbbq zzbboVar;
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        parcelZza.writeString(str);
        zzhs.zzf(parcelZza, zzbreVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbo = zzbo(3, parcelZza);
        IBinder strongBinder = parcelZzbo.readStrongBinder();
        if (strongBinder == null) {
            zzbboVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdLoaderBuilder");
            zzbboVar = iInterfaceQueryLocalInterface instanceof zzbbq ? (zzbbq) iInterfaceQueryLocalInterface : new zzbbo(strongBinder);
        }
        parcelZzbo.recycle();
        return zzbboVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbce
    public final zzbio zze(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, iObjectWrapper2);
        Parcel parcelZzbo = zzbo(5, parcelZza);
        zzbio zzbioVarZzbJ = zzbin.zzbJ(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbioVarZzbJ;
    }

    @Override // com.google.android.gms.internal.ads.zzbce
    public final zzbxy zzf(IObjectWrapper iObjectWrapper, zzbre zzbreVar, int i) throws RemoteException {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbce
    public final zzbvo zzg(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        Parcel parcelZzbo = zzbo(8, parcelZza);
        zzbvo zzbvoVarZzF = zzbvn.zzF(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbvoVarZzF;
    }

    @Override // com.google.android.gms.internal.ads.zzbce
    public final zzbcl zzh(IObjectWrapper iObjectWrapper, int i) throws RemoteException {
        zzbcl zzbcjVar;
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbo = zzbo(9, parcelZza);
        IBinder strongBinder = parcelZzbo.readStrongBinder();
        if (strongBinder == null) {
            zzbcjVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IMobileAdsSettingManager");
            zzbcjVar = iInterfaceQueryLocalInterface instanceof zzbcl ? (zzbcl) iInterfaceQueryLocalInterface : new zzbcj(strongBinder);
        }
        parcelZzbo.recycle();
        return zzbcjVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbce
    public final zzbbu zzi(IObjectWrapper iObjectWrapper, zzazx zzazxVar, String str, int i) throws RemoteException {
        zzbbu zzbbsVar;
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzd(parcelZza, zzazxVar);
        parcelZza.writeString(str);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbo = zzbo(10, parcelZza);
        IBinder strongBinder = parcelZzbo.readStrongBinder();
        if (strongBinder == null) {
            zzbbsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzbbsVar = iInterfaceQueryLocalInterface instanceof zzbbu ? (zzbbu) iInterfaceQueryLocalInterface : new zzbbs(strongBinder);
        }
        parcelZzbo.recycle();
        return zzbbsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbce
    public final zzbis zzj(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, iObjectWrapper2);
        zzhs.zzf(parcelZza, iObjectWrapper3);
        Parcel parcelZzbo = zzbo(11, parcelZza);
        zzbis zzbisVarZze = zzbir.zze(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbisVarZze;
    }

    @Override // com.google.android.gms.internal.ads.zzbce
    public final zzbyo zzk(IObjectWrapper iObjectWrapper, String str, zzbre zzbreVar, int i) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        parcelZza.writeString(str);
        zzhs.zzf(parcelZza, zzbreVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbo = zzbo(12, parcelZza);
        zzbyo zzbyoVarZzq = zzbyn.zzq(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbyoVarZzq;
    }

    @Override // com.google.android.gms.internal.ads.zzbce
    public final zzbbu zzl(IObjectWrapper iObjectWrapper, zzazx zzazxVar, String str, zzbre zzbreVar, int i) throws RemoteException {
        zzbbu zzbbsVar;
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzd(parcelZza, zzazxVar);
        parcelZza.writeString(str);
        zzhs.zzf(parcelZza, zzbreVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbo = zzbo(13, parcelZza);
        IBinder strongBinder = parcelZzbo.readStrongBinder();
        if (strongBinder == null) {
            zzbbsVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.client.IAdManager");
            zzbbsVar = iInterfaceQueryLocalInterface instanceof zzbbu ? (zzbbu) iInterfaceQueryLocalInterface : new zzbbs(strongBinder);
        }
        parcelZzbo.recycle();
        return zzbbsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbce
    public final zzcbj zzm(IObjectWrapper iObjectWrapper, zzbre zzbreVar, int i) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, zzbreVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbo = zzbo(14, parcelZza);
        zzcbj zzcbjVarZzb = zzcbi.zzb(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzcbjVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbce
    public final zzbvc zzn(IObjectWrapper iObjectWrapper, zzbre zzbreVar, int i) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, zzbreVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        Parcel parcelZzbo = zzbo(15, parcelZza);
        zzbvc zzbvcVarZzb = zzbvb.zzb(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbvcVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbce
    public final zzbmn zzo(IObjectWrapper iObjectWrapper, zzbre zzbreVar, int i, zzbmk zzbmkVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, zzbreVar);
        parcelZza.writeInt(ModuleDescriptor.MODULE_VERSION);
        zzhs.zzf(parcelZza, zzbmkVar);
        Parcel parcelZzbo = zzbo(16, parcelZza);
        zzbmn zzbmnVarZzb = zzbmm.zzb(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbmnVarZzb;
    }
}
