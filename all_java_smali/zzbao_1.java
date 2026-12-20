package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbao extends zzbax<zzbbu> {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzazx zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzbre zzd;
    final /* synthetic */ zzbaw zze;

    zzbao(zzbaw zzbawVar, Context context, zzazx zzazxVar, String str, zzbre zzbreVar) {
        this.zze = zzbawVar;
        this.zza = context;
        this.zzb = zzazxVar;
        this.zzc = str;
        this.zzd = zzbreVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbax
    public final /* bridge */ /* synthetic */ zzbbu zza() {
        zzbaw.zzl(this.zza, "app_open");
        return new zzbej();
    }

    @Override // com.google.android.gms.internal.ads.zzbax
    public final /* bridge */ /* synthetic */ zzbbu zzb() throws RemoteException {
        return this.zze.zza.zza(this.zza, this.zzb, this.zzc, this.zzd, 4);
    }

    @Override // com.google.android.gms.internal.ads.zzbax
    public final /* bridge */ /* synthetic */ zzbbu zzc(zzbce zzbceVar) throws RemoteException {
        return zzbceVar.zzl(ObjectWrapper.wrap(this.zza), this.zzb, this.zzc, this.zzd, ModuleDescriptor.MODULE_VERSION);
    }
}
