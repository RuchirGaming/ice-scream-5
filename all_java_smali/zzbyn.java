package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzbyn extends zzhr implements zzbyo {
    public zzbyn() {
        super("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
    }

    public static zzbyo zzq(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAd");
        return iInterfaceQueryLocalInterface instanceof zzbyo ? (zzbyo) iInterfaceQueryLocalInterface : new zzbym(iBinder);
    }

    @Override // com.google.android.gms.internal.ads.zzhr
    protected final boolean zzbK(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        zzbyv zzbytVar = null;
        zzbyv zzbytVar2 = null;
        zzbyw zzbywVar = null;
        zzbyr zzbypVar = null;
        switch (i) {
            case 1:
                zzazs zzazsVar = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    zzbytVar = iInterfaceQueryLocalInterface instanceof zzbyv ? (zzbyv) iInterfaceQueryLocalInterface : new zzbyt(strongBinder);
                }
                zzc(zzazsVar, zzbytVar);
                parcel2.writeNoException();
                return true;
            case 2:
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
                    zzbypVar = iInterfaceQueryLocalInterface2 instanceof zzbyr ? (zzbyr) iInterfaceQueryLocalInterface2 : new zzbyp(strongBinder2);
                }
                zze(zzbypVar);
                parcel2.writeNoException();
                return true;
            case 3:
                boolean zZzi = zzi();
                parcel2.writeNoException();
                zzhs.zzb(parcel2, zZzi);
                return true;
            case 4:
                String strZzj = zzj();
                parcel2.writeNoException();
                parcel2.writeString(strZzj);
                return true;
            case 5:
                zzb(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 6:
                IBinder strongBinder3 = parcel.readStrongBinder();
                if (strongBinder3 != null) {
                    IInterface iInterfaceQueryLocalInterface3 = strongBinder3.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdSkuListener");
                    zzbywVar = iInterfaceQueryLocalInterface3 instanceof zzbyw ? (zzbyw) iInterfaceQueryLocalInterface3 : new zzbyw(strongBinder3);
                }
                zzp(zzbywVar);
                parcel2.writeNoException();
                return true;
            case 7:
                zzh((zzbzc) zzhs.zzc(parcel, zzbzc.CREATOR));
                parcel2.writeNoException();
                return true;
            case 8:
                zzf(zzbcz.zzb(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 9:
                Bundle bundleZzg = zzg();
                parcel2.writeNoException();
                zzhs.zze(parcel2, bundleZzg);
                return true;
            case 10:
                zzk(IObjectWrapper.Stub.asInterface(parcel.readStrongBinder()), zzhs.zza(parcel));
                parcel2.writeNoException();
                return true;
            case 11:
                zzbyl zzbylVarZzl = zzl();
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbylVarZzl);
                return true;
            case 12:
                zzbdg zzbdgVarZzm = zzm();
                parcel2.writeNoException();
                zzhs.zzf(parcel2, zzbdgVarZzm);
                return true;
            case 13:
                zzn(zzbdc.zzb(parcel.readStrongBinder()));
                parcel2.writeNoException();
                return true;
            case 14:
                zzazs zzazsVar2 = (zzazs) zzhs.zzc(parcel, zzazs.CREATOR);
                IBinder strongBinder4 = parcel.readStrongBinder();
                if (strongBinder4 != null) {
                    IInterface iInterfaceQueryLocalInterface4 = strongBinder4.queryLocalInterface("com.google.android.gms.ads.internal.rewarded.client.IRewardedAdLoadCallback");
                    zzbytVar2 = iInterfaceQueryLocalInterface4 instanceof zzbyv ? (zzbyv) iInterfaceQueryLocalInterface4 : new zzbyt(strongBinder4);
                }
                zzd(zzazsVar2, zzbytVar2);
                parcel2.writeNoException();
                return true;
            case 15:
                zzo(zzhs.zza(parcel));
                parcel2.writeNoException();
                return true;
            default:
                return false;
        }
    }
}
