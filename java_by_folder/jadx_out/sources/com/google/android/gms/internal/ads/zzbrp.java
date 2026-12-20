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
public final class zzbrp extends zzhq implements IInterface {
    zzbrp(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.INativeAppInstallAdMapper");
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

    public final double zzj() throws RemoteException {
        Parcel parcelZzbo = zzbo(7, zza());
        double d = parcelZzbo.readDouble();
        parcelZzbo.recycle();
        return d;
    }

    public final String zzk() throws RemoteException {
        Parcel parcelZzbo = zzbo(8, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    public final String zzl() throws RemoteException {
        Parcel parcelZzbo = zzbo(9, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    public final void zzm() throws RemoteException {
        zzbp(10, zza());
    }

    public final void zzn(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzbp(11, parcelZza);
    }

    public final void zzo(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzbp(12, parcelZza);
    }

    public final boolean zzp() throws RemoteException {
        Parcel parcelZzbo = zzbo(13, zza());
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    public final boolean zzq() throws RemoteException {
        Parcel parcelZzbo = zzbo(14, zza());
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    public final Bundle zzr() throws RemoteException {
        Parcel parcelZzbo = zzbo(15, zza());
        Bundle bundle = (Bundle) zzhs.zzc(parcelZzbo, Bundle.CREATOR);
        parcelZzbo.recycle();
        return bundle;
    }

    public final void zzs(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzbp(16, parcelZza);
    }

    public final zzbdj zzt() throws RemoteException {
        Parcel parcelZzbo = zzbo(17, zza());
        zzbdj zzbdjVarZzb = zzbdi.zzb(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbdjVarZzb;
    }

    public final IObjectWrapper zzu() throws RemoteException {
        Parcel parcelZzbo = zzbo(18, zza());
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }

    public final zzbic zzv() throws RemoteException {
        Parcel parcelZzbo = zzbo(19, zza());
        zzbic zzbicVarZzj = zzbib.zzj(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbicVarZzj;
    }

    public final IObjectWrapper zzw() throws RemoteException {
        Parcel parcelZzbo = zzbo(20, zza());
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }

    public final IObjectWrapper zzx() throws RemoteException {
        Parcel parcelZzbo = zzbo(21, zza());
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }

    public final void zzy(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, iObjectWrapper2);
        zzhs.zzf(parcelZza, iObjectWrapper3);
        zzbp(22, parcelZza);
    }
}
