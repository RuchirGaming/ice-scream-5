package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.ads.dynamite.ModuleDescriptor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads-lite@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzbap extends zzbax<zzbbu> {
    final /* synthetic */ Context zza;
    final /* synthetic */ zzazx zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzbaw zzd;

    zzbap(zzbaw zzbawVar, Context context, zzazx zzazxVar, String str) {
        this.zzd = zzbawVar;
        this.zza = context;
        this.zzb = zzazxVar;
        this.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzbax
    public final /* bridge */ /* synthetic */ zzbbu zza() {
        zzbaw.zzl(this.zza, AppLovinEventTypes.USER_EXECUTED_SEARCH);
        return new zzbej();
    }

    @Override // com.google.android.gms.internal.ads.zzbax
    public final /* bridge */ /* synthetic */ zzbbu zzb() throws RemoteException {
        return this.zzd.zza.zza(this.zza, this.zzb, this.zzc, null, 3);
    }

    @Override // com.google.android.gms.internal.ads.zzbax
    public final /* bridge */ /* synthetic */ zzbbu zzc(zzbce zzbceVar) throws RemoteException {
        return zzbceVar.zzi(ObjectWrapper.wrap(this.zza), this.zzb, this.zzc, ModuleDescriptor.MODULE_VERSION);
    }
}
