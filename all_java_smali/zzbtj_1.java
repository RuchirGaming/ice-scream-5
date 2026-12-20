package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzbtj extends zzhq implements zzbtl {
    zzbtj(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.rtb.IRtbAdapter");
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zze(IObjectWrapper iObjectWrapper, String str, Bundle bundle, Bundle bundle2, zzazx zzazxVar, zzbto zzbtoVar) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        parcelZza.writeString(str);
        zzhs.zzd(parcelZza, bundle);
        zzhs.zzd(parcelZza, bundle2);
        zzhs.zzd(parcelZza, zzazxVar);
        zzhs.zzf(parcelZza, zzbtoVar);
        zzbp(1, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final zzbty zzf() throws RemoteException {
        Parcel parcelZzbo = zzbo(2, zza());
        zzbty zzbtyVar = (zzbty) zzhs.zzc(parcelZzbo, zzbty.CREATOR);
        parcelZzbo.recycle();
        return zzbtyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final zzbty zzg() throws RemoteException {
        Parcel parcelZzbo = zzbo(3, zza());
        zzbty zzbtyVar = (zzbty) zzhs.zzc(parcelZzbo, zzbty.CREATOR);
        parcelZzbo.recycle();
        return zzbtyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final zzbdj zzh() throws RemoteException {
        Parcel parcelZzbo = zzbo(5, zza());
        zzbdj zzbdjVarZzb = zzbdi.zzb(parcelZzbo.readStrongBinder());
        parcelZzbo.recycle();
        return zzbdjVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzi(String str, String str2, zzazs zzazsVar, IObjectWrapper iObjectWrapper, zzbsz zzbszVar, zzbrk zzbrkVar, zzazx zzazxVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzhs.zzd(parcelZza, zzazsVar);
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, zzbszVar);
        zzhs.zzf(parcelZza, zzbrkVar);
        zzhs.zzd(parcelZza, zzazxVar);
        zzbp(13, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzj(String str, String str2, zzazs zzazsVar, IObjectWrapper iObjectWrapper, zzbtc zzbtcVar, zzbrk zzbrkVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzhs.zzd(parcelZza, zzazsVar);
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, zzbtcVar);
        zzhs.zzf(parcelZza, zzbrkVar);
        zzbp(14, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final boolean zzk(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        Parcel parcelZzbo = zzbo(15, parcelZza);
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzl(String str, String str2, zzazs zzazsVar, IObjectWrapper iObjectWrapper, zzbti zzbtiVar, zzbrk zzbrkVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzhs.zzd(parcelZza, zzazsVar);
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, zzbtiVar);
        zzhs.zzf(parcelZza, zzbrkVar);
        zzbp(16, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final boolean zzm(IObjectWrapper iObjectWrapper) throws RemoteException {
        Parcel parcelZza = zza();
        zzhs.zzf(parcelZza, iObjectWrapper);
        Parcel parcelZzbo = zzbo(17, parcelZza);
        boolean zZza = zzhs.zza(parcelZzbo);
        parcelZzbo.recycle();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzn(String str, String str2, zzazs zzazsVar, IObjectWrapper iObjectWrapper, zzbtf zzbtfVar, zzbrk zzbrkVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzhs.zzd(parcelZza, zzazsVar);
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, zzbtfVar);
        zzhs.zzf(parcelZza, zzbrkVar);
        zzbp(18, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzo(String str) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        zzbp(19, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzp(String str, String str2, zzazs zzazsVar, IObjectWrapper iObjectWrapper, zzbti zzbtiVar, zzbrk zzbrkVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzhs.zzd(parcelZza, zzazsVar);
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, zzbtiVar);
        zzhs.zzf(parcelZza, zzbrkVar);
        zzbp(20, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzq(String str, String str2, zzazs zzazsVar, IObjectWrapper iObjectWrapper, zzbsz zzbszVar, zzbrk zzbrkVar, zzazx zzazxVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzhs.zzd(parcelZza, zzazsVar);
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, zzbszVar);
        zzhs.zzf(parcelZza, zzbrkVar);
        zzhs.zzd(parcelZza, zzazxVar);
        zzbp(21, parcelZza);
    }

    @Override // com.google.android.gms.internal.ads.zzbtl
    public final void zzr(String str, String str2, zzazs zzazsVar, IObjectWrapper iObjectWrapper, zzbtf zzbtfVar, zzbrk zzbrkVar, zzbhy zzbhyVar) throws RemoteException {
        Parcel parcelZza = zza();
        parcelZza.writeString(str);
        parcelZza.writeString(str2);
        zzhs.zzd(parcelZza, zzazsVar);
        zzhs.zzf(parcelZza, iObjectWrapper);
        zzhs.zzf(parcelZza, zzbtfVar);
        zzhs.zzf(parcelZza, zzbrkVar);
        zzhs.zzd(parcelZza, zzbhyVar);
        zzbp(22, parcelZza);
    }
}
