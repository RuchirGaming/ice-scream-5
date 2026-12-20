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
public final class zzbrq extends zzhq implements IInterface {
    zzbrq(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.INativeContentAdMapper");
    }

    public final String zze() throws RemoteException {
        Parcel parcelZzbo = zzbo(2, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    public final List zzf() throws RemoteException {
        Parcel parcelZzbo = zzbo(3, zza());
        ArrayList arrayListZzg = zzhs.zzg(parcelZzbo);
        parcelZzbo.recycle();
        return arrayListZzg;
    }

    public final String zzg() throws RemoteException {
        Parcel parcelZzbo = zzbo(4, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    public final zzbik zzh() throws RemoteException {
        Parcel parcelZzbo = zzbo(5, zza());
        zzbik zzbikVarZzg = zzbij.zzg(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbikVarZzg;
    }

    public final String zzi() throws RemoteException {
        Parcel parcelZzbo = zzbo(6, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    public final String zzj() throws RemoteException {
        Parcel parcelZzbo = zzbo(7, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    public final void zzk() throws RemoteException {
        zzbp(8, zza());
    }

    public final void zzl(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzbp(9, parcelZza);
    }

    public final void zzm(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzbp(10, parcelZza);
    }

    public final boolean zzn() throws RemoteException {
        Parcel parcelZzbo = zzbo(11, zza());
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    public final boolean zzo() throws RemoteException {
        Parcel parcelZzbo = zzbo(12, zza());
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    public final Bundle zzp() throws RemoteException {
        Parcel parcelZzbo = zzbo(13, zza());
        Bundle bundle = (Bundle) zzhs.zzc(parcelZzbo, Bundle.CREATOR);
        parcelZzbo.recycle();
        return bundle;
    }

    public final void zzq(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzbp(14, parcelZza);
    }

    public final IObjectWrapper zzr() throws RemoteException {
        Parcel parcelZzbo = zzbo(15, zza());
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }

    public final zzbdj zzs() throws RemoteException {
        Parcel parcelZzbo = zzbo(16, zza());
        zzbdj zzbdjVarZzb = zzbdi.zzb(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbdjVarZzb;
    }

    public final zzbic zzt() throws RemoteException {
        Parcel parcelZzbo = zzbo(19, zza());
        zzbic zzbicVarZzj = zzbib.zzj(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbicVarZzj;
    }

    public final IObjectWrapper zzu() throws RemoteException {
        Parcel parcelZzbo = zzbo(20, zza());
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }

    public final IObjectWrapper zzv() throws RemoteException {
        Parcel parcelZzbo = zzbo(21, zza());
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }

    public final void zzw(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, iObjectWrapper2);
        zzhs.zzf(parcelZza, iObjectWrapper3);
        zzbp(22, parcelZza);
    }
}
