package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbrr extends zzhq implements zzbrt {
    zzbrr(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IUnifiedNativeAdMapper");
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final float zzA() throws RemoteException {
        Parcel parcelZzbo = zzbo(24, zza());
        float f = parcelZzbo.readFloat();
        parcelZzbo.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final float zzB() throws RemoteException {
        Parcel parcelZzbo = zzbo(25, zza());
        float f = parcelZzbo.readFloat();
        parcelZzbo.recycle();
        return f;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final String zze() throws RemoteException {
        Parcel parcelZzbo = zzbo(2, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final List zzf() throws RemoteException {
        Parcel parcelZzbo = zzbo(3, zza());
        ArrayList arrayListZzg = zzhs.zzg(parcelZzbo);
        parcelZzbo.recycle();
        return arrayListZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final String zzg() throws RemoteException {
        Parcel parcelZzbo = zzbo(4, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final zzbik zzh() throws RemoteException {
        Parcel parcelZzbo = zzbo(5, zza());
        zzbik zzbikVarZzg = zzbij.zzg(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbikVarZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final String zzi() throws RemoteException {
        Parcel parcelZzbo = zzbo(6, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final String zzj() throws RemoteException {
        Parcel parcelZzbo = zzbo(7, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final double zzk() throws RemoteException {
        Parcel parcelZzbo = zzbo(8, zza());
        double d = parcelZzbo.readDouble();
        parcelZzbo.recycle();
        return d;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final String zzl() throws RemoteException {
        Parcel parcelZzbo = zzbo(9, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final String zzm() throws RemoteException {
        Parcel parcelZzbo = zzbo(10, zza());
        String string = parcelZzbo.readString();
        parcelZzbo.recycle();
        return string;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final zzbdj zzn() throws RemoteException {
        Parcel parcelZzbo = zzbo(11, zza());
        zzbdj zzbdjVarZzb = zzbdi.zzb(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbdjVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final zzbic zzo() throws RemoteException {
        Parcel parcelZzbo = zzbo(12, zza());
        zzbic zzbicVarZzj = zzbib.zzj(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbicVarZzj;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final IObjectWrapper zzp() throws RemoteException {
        Parcel parcelZzbo = zzbo(13, zza());
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final IObjectWrapper zzq() throws RemoteException {
        Parcel parcelZzbo = zzbo(14, zza());
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final IObjectWrapper zzr() throws RemoteException {
        Parcel parcelZzbo = zzbo(15, zza());
        IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return iObjectWrapperAsInterface;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final Bundle zzs() throws RemoteException {
        Parcel parcelZzbo = zzbo(16, zza());
        Bundle bundle = (Bundle) zzhs.zzc(parcelZzbo, Bundle.CREATOR);
        parcelZzbo.recycle();
        return bundle;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final boolean zzt() throws RemoteException {
        Parcel parcelZzbo = zzbo(17, zza());
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final boolean zzu() throws RemoteException {
        Parcel parcelZzbo = zzbo(18, zza());
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final void zzv() throws RemoteException {
        zzbp(19, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final void zzw(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzbp(20, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final void zzx(IObjectWrapper iObjectWrapper, IObjectWrapper iObjectWrapper2, IObjectWrapper iObjectWrapper3) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, iObjectWrapper2);
        zzhs.zzf(parcelZza, iObjectWrapper3);
        zzbp(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final void zzy(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzbp(22, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbrt
    public final float zzz() throws RemoteException {
        Parcel parcelZzbo = zzbo(23, zza());
        float f = parcelZzbo.readFloat();
        parcelZzbo.recycle();
        return f;
    }
}
