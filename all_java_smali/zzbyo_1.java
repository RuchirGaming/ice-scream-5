package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public interface zzbyo extends IInterface {
    void zzb(IObjectWrapper iObjectWrapper) throws RemoteException;

    void zzc(zzazs zzazsVar, zzbyv zzbyvVar) throws RemoteException;

    void zzd(zzazs zzazsVar, zzbyv zzbyvVar) throws RemoteException;

    void zze(zzbyr zzbyrVar) throws RemoteException;

    void zzf(zzbda zzbdaVar) throws RemoteException;

    Bundle zzg() throws RemoteException;

    void zzh(zzbzc zzbzcVar) throws RemoteException;

    boolean zzi() throws RemoteException;

    String zzj() throws RemoteException;

    void zzk(IObjectWrapper iObjectWrapper, boolean z) throws RemoteException;

    zzbyl zzl() throws RemoteException;

    zzbdg zzm() throws RemoteException;

    void zzn(zzbdd zzbddVar) throws RemoteException;

    void zzo(boolean z) throws RemoteException;

    void zzp(zzbyw zzbywVar) throws RemoteException;
}
