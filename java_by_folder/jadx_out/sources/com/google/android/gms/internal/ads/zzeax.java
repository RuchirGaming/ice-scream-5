package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzeax implements zzdyi<zzdgu, zzeub, zzdzw> {
    private final Context zza;
    private final zzdfn zzb;
    private final Executor zzc;

    public zzeax(Context context, zzdfn zzdfnVar, Executor executor) {
        this.zza = context;
        this.zzb = zzdfnVar;
        this.zzc = executor;
    }

    private static final boolean zzc(zzete zzeteVar, int i) {
        return zzeteVar.zza.zza.zzg.contains(Integer.toString(i));
    }

    @Override // com.google.android.gms.internal.ads.zzdyi
    public final void zza(zzete zzeteVar, zzess zzessVar, zzdyd<zzeub, zzdzw> zzdydVar) throws zzetp {
        zzeub zzeubVar = zzdydVar.zzb;
        Context context = this.zza;
        zzazs zzazsVar = zzeteVar.zza.zza.zzd;
        String string = zzessVar.zzu.toString();
        String strZzk = com.google.android.gms.ads.internal.util.zzbv.zzk(zzessVar.zzr);
        zzbrk zzbrkVar = (zzbrk) zzdydVar.zzc;
        zzetk zzetkVar = zzeteVar.zza.zza;
        zzeubVar.zzo(context, zzazsVar, string, strZzk, zzbrkVar, zzetkVar.zzi, zzetkVar.zzg);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzdyi
    public final /* bridge */ /* synthetic */ zzdgu zzb(zzete zzeteVar, zzess zzessVar, zzdyd zzdydVar) throws zzetp, zzebr {
        zzdgz zzdgzVarZzab;
        zzbrp zzbrpVarZzB = ((zzeub) zzdydVar.zzb).zzB();
        zzbrq zzbrqVarZzC = ((zzeub) zzdydVar.zzb).zzC();
        zzbrt zzbrtVarZzu = ((zzeub) zzdydVar.zzb).zzu();
        if (zzbrtVarZzu != null && zzc(zzeteVar, 6)) {
            zzdgzVarZzab = zzdgz.zzaa(zzbrtVarZzu);
        } else if (zzbrpVarZzB != null && zzc(zzeteVar, 6)) {
            zzdgzVarZzab = zzdgz.zzad(zzbrpVarZzB);
        } else if (zzbrpVarZzB != null && zzc(zzeteVar, 2)) {
            zzdgzVarZzab = zzdgz.zzac(zzbrpVarZzB);
        } else if (zzbrqVarZzC != null && zzc(zzeteVar, 6)) {
            zzdgzVarZzab = zzdgz.zzae(zzbrqVarZzC);
        } else {
            if (zzbrqVarZzC == null || !zzc(zzeteVar, 1)) {
                throw new zzebr(1, "No native ad mappers");
            }
            zzdgzVarZzab = zzdgz.zzab(zzbrqVarZzC);
        }
        if (!zzeteVar.zza.zza.zzg.contains(Integer.toString(zzdgzVarZzab.zzv()))) {
            throw new zzebr(1, "No corresponding native ad listener");
        }
        zzdhb zzdhbVarZzd = this.zzb.zzd(new zzctc(zzeteVar, zzessVar, zzdydVar.zza), new zzdhl(zzdgzVarZzab), new zzdiy(zzbrqVarZzC, zzbrpVarZzB, zzbrtVarZzu, null));
        ((zzdzw) zzdydVar.zzc).zzc(zzdhbVarZzd.zzf());
        zzdhbVarZzd.zza().zzh(new zzcof((zzeub) zzdydVar.zzb), this.zzc);
        return zzdhbVarZzd.zzh();
    }
}
