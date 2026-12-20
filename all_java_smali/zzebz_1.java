package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.RemoteException;
import com.google.android.gms.dynamic.ObjectWrapper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzebz implements zzdyi<zzdmb, zzbtl, zzdzw> {
    private final Context zza;
    private final zzdmg zzb;

    public zzebz(Context context, zzdmg zzdmgVar) {
        this.zza = context;
        this.zzb = zzdmgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzdyi
    public final void zza(zzete zzeteVar, zzess zzessVar, zzdyd<zzbtl, zzdzw> zzdydVar) throws zzetp {
        try {
            zzdydVar.zzb.zzo(zzessVar.zzT);
            if (zzeteVar.zza.zza.zzo.zza == 3) {
                zzdydVar.zzb.zzp(zzessVar.zzO, zzessVar.zzu.toString(), zzeteVar.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzeby(this, zzdydVar, null), (zzbrk) zzdydVar.zzc);
            } else {
                zzdydVar.zzb.zzl(zzessVar.zzO, zzessVar.zzu.toString(), zzeteVar.zza.zza.zzd, ObjectWrapper.wrap(this.zza), new zzeby(this, zzdydVar, null), (zzbrk) zzdydVar.zzc);
            }
        } catch (RemoteException e) {
            com.google.android.gms.ads.internal.util.zze.zzb("Remote exception loading a rewarded RTB ad", e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdyi
    public final /* bridge */ /* synthetic */ zzdmb zzb(zzete zzeteVar, zzess zzessVar, zzdyd zzdydVar) throws zzetp, zzebr {
        zzeag zzeagVar = new zzeag(zzessVar, (zzbtl) zzdydVar.zzb, true);
        zzdmc zzdmcVarZze = this.zzb.zze(new zzctc(zzeteVar, zzessVar, zzdydVar.zza), new zzdmd(zzeagVar));
        zzeagVar.zzb(zzdmcVarZze.zzd());
        ((zzdzw) zzdydVar.zzc).zzc(zzdmcVarZze.zzn());
        return zzdmcVarZze.zzh();
    }
}
