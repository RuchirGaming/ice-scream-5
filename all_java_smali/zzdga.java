package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzdga implements zzgdq<zzdfz> {
    private final zzgeb<Context> zza;
    private final zzgeb<zzdhk> zzb;
    private final zzgeb<JSONObject> zzc;
    private final zzgeb<zzdlt> zzd;
    private final zzgeb<zzdgz> zze;
    private final zzgeb<zzfb> zzf;
    private final zzgeb<zzcwx> zzg;
    private final zzgeb<zzcwf> zzh;
    private final zzgeb<zzess> zzi;
    private final zzgeb<zzcct> zzj;
    private final zzgeb<zzetk> zzk;
    private final zzgeb<zzcox> zzl;
    private final zzgeb<zzdib> zzm;
    private final zzgeb<Clock> zzn;
    private final zzgeb<zzdcz> zzo;
    private final zzgeb<zzeyn> zzp;

    public zzdga(zzgeb<Context> zzgebVar, zzgeb<zzdhk> zzgebVar2, zzgeb<JSONObject> zzgebVar3, zzgeb<zzdlt> zzgebVar4, zzgeb<zzdgz> zzgebVar5, zzgeb<zzfb> zzgebVar6, zzgeb<zzcwx> zzgebVar7, zzgeb<zzcwf> zzgebVar8, zzgeb<zzess> zzgebVar9, zzgeb<zzcct> zzgebVar10, zzgeb<zzetk> zzgebVar11, zzgeb<zzcox> zzgebVar12, zzgeb<zzdib> zzgebVar13, zzgeb<Clock> zzgebVar14, zzgeb<zzdcz> zzgebVar15, zzgeb<zzeyn> zzgebVar16) {
        this.zza = zzgebVar;
        this.zzb = zzgebVar2;
        this.zzc = zzgebVar3;
        this.zzd = zzgebVar4;
        this.zze = zzgebVar5;
        this.zzf = zzgebVar6;
        this.zzg = zzgebVar7;
        this.zzh = zzgebVar8;
        this.zzi = zzgebVar9;
        this.zzj = zzgebVar10;
        this.zzk = zzgebVar11;
        this.zzl = zzgebVar12;
        this.zzm = zzgebVar13;
        this.zzn = zzgebVar14;
        this.zzo = zzgebVar15;
        this.zzp = zzgebVar16;
    }

    @Override // com.google.android.gms.internal.ads.zzgeb
    public final /* bridge */ /* synthetic */ Object zzb() {
        return new zzdfz(this.zza.zzb(), ((zzdfl) this.zzb).zza(), ((zzdgd) this.zzc).zza(), ((zzdgg) this.zzd).zza(), ((zzdhr) this.zze).zza(), this.zzf.zzb(), this.zzg.zzb(), this.zzh.zzb(), ((zzctd) this.zzi).zza(), ((zzckn) this.zzj).zza(), ((zzcvy) this.zzk).zza(), this.zzl.zzb(), this.zzm.zzb(), this.zzn.zzb(), this.zzo.zzb(), this.zzp.zzb());
    }
}
