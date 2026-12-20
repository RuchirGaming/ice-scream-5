package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbkb extends zzhq implements zzbkd {
    zzbkb(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.formats.client.IUnifiedNativeAd");
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final boolean zzA() throws RemoteException {
        Parcel parcelZzbo = zzbo(24, zza());
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final void zzB(zzbct zzbctVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, zzbctVar);
        zzbp(25, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final void zzC(zzbcp zzbcpVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, zzbcpVar);
        zzbp(26, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final void zzD() throws RemoteException {
        zzbp(27, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final void zzE() throws RemoteException {
        zzbp(28, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final zzbih zzF() throws RemoteException {
        zzbih zzbifVar;
        Parcel parcelZzbo = zzbo(29, zza());
        IBinder strongBinder = parcelZzbo.readStrongBinder();
        if (strongBinder == null) {
            zzbifVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IMediaContent");
            zzbifVar = iInterfaceQueryLocalInterface instanceof zzbih ? (zzbih) iInterfaceQueryLocalInterface : new zzbif(strongBinder);
        }
        parcelZzbo.recycle();
        return zzbifVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final boolean zzG() throws RemoteException {
        Parcel parcelZzbo = zzbo(30, zza());
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final zzbdg zzH() throws RemoteException {
        Parcel parcelZzbo = zzbo(31, zza());
        zzbdg zzbdgVarZzb = zzbdf.zzb(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbdgVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final void zzI(zzbdd zzbddVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, zzbddVar);
        zzbp(32, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final String zze() throws RemoteException {
        Parcel parcelZzbo = zzbo(2, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final List zzf() throws RemoteException {
        Parcel parcelZzbo = zzbo(3, zza());
        ArrayList arrayListZzg = zzhs.zzg(parcelZzbo);
        parcelZzbo.recycle();
        return arrayListZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final String zzg() throws RemoteException {
        Parcel parcelZzbo = zzbo(4, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final zzbik zzh() throws RemoteException {
        zzbik zzbiiVar;
        Parcel parcelZzbo = zzbo(5, zza());
        IBinder strongBinder = parcelZzbo.readStrongBinder();
        if (strongBinder == null) {
            zzbiiVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
            zzbiiVar = iInterfaceQueryLocalInterface instanceof zzbik ? (zzbik) iInterfaceQueryLocalInterface : new zzbii(strongBinder);
        }
        parcelZzbo.recycle();
        return zzbiiVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final String zzi() throws RemoteException {
        Parcel parcelZzbo = zzbo(6, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final String zzj() throws RemoteException {
        Parcel parcelZzbo = zzbo(7, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final double zzk() throws RemoteException {
        Parcel parcelZzbo = zzbo(8, zza());
        double d = parcelZzbo.readDouble();
        parcelZzbo.recycle();
        return d;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final String zzl() throws RemoteException {
        Parcel parcelZzbo = zzbo(9, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final String zzm() throws RemoteException {
        Parcel parcelZzbo = zzbo(10, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final zzbdj zzn() throws RemoteException {
        Parcel parcelZzbo = zzbo(11, zza());
        zzbdj zzbdjVarZzb = zzbdi.zzb(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbdjVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final String zzo() throws RemoteException {
        Parcel parcelZzbo = zzbo(12, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final void zzp() throws RemoteException {
        zzbp(13, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final zzbic zzq() throws RemoteException {
        zzbic zzbiaVar;
        Parcel parcelZzbo = zzbo(14, zza());
        IBinder strongBinder = parcelZzbo.readStrongBinder();
        if (strongBinder == null) {
            zzbiaVar = null;
        } else {
            IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.IAttributionInfo");
            zzbiaVar = iInterfaceQueryLocalInterface instanceof zzbic ? (zzbic) iInterfaceQueryLocalInterface : new zzbia(strongBinder);
        }
        parcelZzbo.recycle();
        return zzbiaVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final void zzr(Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, bundle);
        zzbp(15, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final boolean zzs(Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, bundle);
        Parcel parcelZzbo = zzbo(16, parcelZza);
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final void zzt(Bundle bundle) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzd(parcelZza, bundle);
        zzbp(17, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final IObjectWrapper zzu() throws RemoteException {
        Parcel parcelZzbo = zzbo(18, zza());
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final IObjectWrapper zzv() throws RemoteException {
        Parcel parcelZzbo = zzbo(19, zza());
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final Bundle zzw() throws RemoteException {
        Parcel parcelZzbo = zzbo(20, zza());
        Bundle bundle = (Bundle) zzhs.zzc(parcelZzbo, Bundle.CREATOR);
        parcelZzbo.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final void zzx(zzbka zzbkaVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, zzbkaVar);
        zzbp(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final void zzy() throws RemoteException {
        zzbp(22, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbkd
    public final List zzz() throws RemoteException {
        Parcel parcelZzbo = zzbo(23, zza());
        ArrayList arrayListZzg = zzhs.zzg(parcelZzbo);
        parcelZzbo.recycle();
        return arrayListZzg;
    }
}
