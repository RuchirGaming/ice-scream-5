package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeam implements zzdyi<zzddu, zzbtl, zzdzw> {
    private final Context zza;
    private final zzder zzb;

    public zzeam(Context context, zzder zzderVar) {
        this.zza = context;
        this.zzb = zzderVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdyi
    public final void zza(zzete zzeteVar, zzess zzessVar, zzdyd<zzbtl, zzdzw> zzdydVar) throws zzetp {
        try {
            zzdydVar.zzb.zzo(zzessVar.zzT);
            zzdydVar.zzb.zzj(zzessVar.zzO, zzessVar.zzu.toString(), zzeteVar.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzeal(this, zzdydVar, null), (zzbrk) zzdydVar.zzc);
        } catch (RemoteException e) {
            throw new zzetp(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdyi
    public final /* bridge */ /* synthetic */ zzddu zzb(zzete zzeteVar, zzess zzessVar, zzdyd zzdydVar) throws zzetp, zzebr {
        zzeag zzeagVar = new zzeag(zzessVar, (zzbtl) zzdydVar.zzb, false);
        zzddv zzddvVarZzc = this.zzb.zzc(new zzctc(zzeteVar, zzessVar, zzdydVar.zza), new zzddy(zzeagVar, null));
        zzeagVar.zzb(zzddvVarZzc.zzd());
        ((zzdzw) zzdydVar.zzc).zzc(zzddvVarZzc.zzg());
        return zzddvVarZzc.zzh();
    }
}
