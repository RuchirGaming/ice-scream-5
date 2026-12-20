package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONObject;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzcle extends zzelv {
    final /* synthetic */ zzcmk zza;
    private final zzenc zzb;
    private final zzgeb<Integer> zzc;
    private final zzgeb<zzels> zzd;
    private final zzgeb<String> zze;
    private final zzgeb<zzemb> zzf;
    private final zzgeb<zzemh> zzg;
    private final zzgeb<zzeml> zzh;
    private final zzgeb<zzems> zzi;
    private final zzgeb<zzemz> zzj;
    private final zzgeb<String> zzl;
    private final zzgeb<Map<zzexf, zzdow>> zzq;
    private final zzgeb<Set<zzdcx<zzexm>>> zzr;
    private final zzgeb<Set<zzdcx<zzexm>>> zzs;
    private final zzgeb zzt;
    private final zzgeb<zzexl> zzu;
    private final zzgeb<zzenl> zzk = new zzenn(zzewh.zza());
    private final zzgeb<zzdow> zzm = zzgdp.zza(zzdop.zza());
    private final zzgeb<zzdow> zzn = zzgdp.zza(zzdon.zza());
    private final zzgeb<zzdow> zzo = zzgdp.zza(zzdor.zza());
    private final zzgeb<zzdow> zzp = zzgdp.zza(zzdot.zza());

    /* synthetic */ zzcle(zzcmk zzcmkVar, zzenc zzencVar, zzckz zzckzVar) {
        this.zza = zzcmkVar;
        this.zzb = zzencVar;
        this.zzc = new zzene(zzencVar);
        this.zzd = new zzelu(zzcnj.zza, this.zza.zzg, this.zza.zzm, zzewh.zza(), this.zzc);
        this.zze = new zzend(zzencVar);
        this.zzf = new zzemd(zzckp.zza, this.zza.zzg, this.zze, zzewh.zza());
        this.zzg = new zzemj(zzcnj.zza, this.zzc, this.zza.zzg, this.zza.zzX, this.zza.zzm, zzewh.zza());
        this.zzh = new zzemn(zzcnd.zza, zzewh.zza(), this.zza.zzg);
        this.zzi = new zzemu(zzcnf.zza, zzewh.zza(), this.zze);
        this.zzj = new zzenb(zzcnh.zza, this.zza.zzm, this.zza.zzg);
        this.zzl = new zzenf(zzencVar);
        zzgdt zzgdtVarZzc = zzgdu.zzc(4);
        zzgdtVarZzc.zza(zzexf.GMS_SIGNALS, this.zzm);
        zzgdtVarZzc.zza(zzexf.BUILD_URL, this.zzn);
        zzgdtVarZzc.zza(zzexf.HTTP, this.zzo);
        zzgdtVarZzc.zza(zzexf.PRE_PROCESS, this.zzp);
        this.zzq = zzgdtVarZzc.zzb();
        this.zzr = zzgdp.zza(new zzdou(this.zzl, this.zza.zzg, zzewh.zza(), this.zzq));
        zzgdy zzgdyVarZza = zzgdz.zza(0, 1);
        zzgdyVarZza.zzb(this.zzr);
        zzgdz zzgdzVarZzc = zzgdyVarZza.zzc();
        this.zzs = zzgdzVarZzc;
        this.zzt = new zzexo(zzgdzVarZzc);
        this.zzu = zzgdp.zza(new zzexn(zzewh.zza(), this.zza.zzm, this.zzt));
    }

    private final zzemw zzd() {
        zzbfc zzbfcVar = new zzbfc();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        List<String> listZzd = this.zzb.zzd();
        zzgdw.zzb(listZzd);
        return new zzemw(zzbfcVar, zzflbVar, listZzd, null);
    }

    private final zzely zze() {
        zzcbr zzcbrVar = new zzcbr();
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        String strZzb = this.zzb.zzb();
        zzgdw.zzb(strZzb);
        return new zzely(zzcbrVar, zzflbVar, strZzb, this.zzb.zzc(), this.zzb.zzf(), null);
    }

    @Override // com.google.android.gms.internal.ads.zzelv
    public final zzelg<JSONObject> zza() {
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        zzcbp zzcbpVar = new zzcbp();
        zzflb zzflbVar2 = zzccz.zza;
        zzgdw.zzb(zzflbVar2);
        String strZza = this.zzb.zza();
        zzgdw.zzb(strZza);
        zzejw zzejwVar = new zzejw(new zzems(zzcbpVar, zzflbVar2, strZza, null), 0L, (ScheduledExecutorService) this.zza.zzm.zzb());
        zzbvq zzbvqVar = new zzbvq();
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) this.zza.zzm.zzb();
        Context contextZza = this.zza.zza.zza();
        zzgdw.zzb(contextZza);
        zzejw zzejwVar2 = new zzejw(new zzemz(zzbvqVar, scheduledExecutorService, contextZza, null), ((Long) zzbba.zzc().zzb(zzbfq.zzcp)).longValue(), (ScheduledExecutorService) this.zza.zzm.zzb());
        zzcbr zzcbrVar = new zzcbr();
        Context contextZza2 = this.zza.zza.zza();
        zzgdw.zzb(contextZza2);
        ScheduledExecutorService scheduledExecutorService2 = (ScheduledExecutorService) this.zza.zzm.zzb();
        zzflb zzflbVar3 = zzccz.zza;
        zzgdw.zzb(zzflbVar3);
        zzejw zzejwVar3 = new zzejw(new zzels(zzcbrVar, contextZza2, scheduledExecutorService2, zzflbVar3, this.zzb.zzf(), null), 0L, (ScheduledExecutorService) this.zza.zzm.zzb());
        zzflb zzflbVar4 = zzccz.zza;
        zzgdw.zzb(zzflbVar4);
        zzejw zzejwVar4 = new zzejw(new zzenl(zzflbVar4), 0L, (ScheduledExecutorService) this.zza.zzm.zzb());
        zzeld<? extends zzelc<JSONObject>> zzeldVarZza = zzeni.zza();
        Context contextZza3 = this.zza.zza.zza();
        zzgdw.zzb(contextZza3);
        String strZza2 = this.zzb.zza();
        zzgdw.zzb(strZza2);
        zzflb zzflbVar5 = zzccz.zza;
        zzgdw.zzb(zzflbVar5);
        zzemb zzembVar = new zzemb(null, contextZza3, strZza2, zzflbVar5);
        zzauv zzauvVar = new zzauv();
        zzflb zzflbVar6 = zzccz.zza;
        zzgdw.zzb(zzflbVar6);
        Context contextZza4 = this.zza.zza.zza();
        zzgdw.zzb(contextZza4);
        zzcbr zzcbrVar2 = new zzcbr();
        int iZzf = this.zzb.zzf();
        Context contextZza5 = this.zza.zza.zza();
        zzgdw.zzb(contextZza5);
        zzcby zzcbyVar = (zzcby) this.zza.zzX.zzb();
        ScheduledExecutorService scheduledExecutorService3 = (ScheduledExecutorService) this.zza.zzm.zzb();
        zzflb zzflbVar7 = zzccz.zza;
        zzgdw.zzb(zzflbVar7);
        return new zzelg<>(zzflbVar, zzfhj.zzi(zzejwVar, zzejwVar2, zzejwVar3, zzejwVar4, zzeldVarZza, zzembVar, new zzeml(zzauvVar, zzflbVar6, contextZza4, null), zzd(), zze(), new zzemh(zzcbrVar2, iZzf, contextZza5, zzcbyVar, scheduledExecutorService3, zzflbVar7, null), (zzeld) this.zza.zzau.zzb()));
    }

    @Override // com.google.android.gms.internal.ads.zzelv
    public final zzelg<JSONObject> zzb() {
        zzcbp zzcbpVar = new zzcbp();
        Object objZzb = this.zza.zzau.zzb();
        zzely zzelyVarZze = zze();
        zzemw zzemwVarZzd = zzd();
        zzgdk zzgdkVarZzc = zzgdp.zzc(this.zzd);
        zzgdk zzgdkVarZzc2 = zzgdp.zzc(this.zzf);
        zzgdk zzgdkVarZzc3 = zzgdp.zzc(this.zzg);
        zzgdk zzgdkVarZzc4 = zzgdp.zzc(this.zzh);
        zzgdk zzgdkVarZzc5 = zzgdp.zzc(this.zzi);
        zzgdk zzgdkVarZzc6 = zzgdp.zzc(this.zzj);
        zzgdk zzgdkVarZzc7 = zzgdp.zzc(this.zzk);
        zzflb zzflbVar = zzccz.zza;
        zzgdw.zzb(zzflbVar);
        return zzenj.zza(zzcbpVar, objZzb, zzelyVarZze, zzemwVarZzd, zzgdkVarZzc, zzgdkVarZzc2, zzgdkVarZzc3, zzgdkVarZzc4, zzgdkVarZzc5, zzgdkVarZzc6, zzgdkVarZzc7, zzflbVar, (ScheduledExecutorService) this.zza.zzm.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzelv
    public final zzexl zzc() {
        return this.zzu.zzb();
    }
}
