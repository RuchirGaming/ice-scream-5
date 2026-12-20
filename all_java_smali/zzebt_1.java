package com.google.android.gms.internal.ads;

import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzebt<AdT> implements zzfjz<zzete, AdT> {
    private final zzexl zza;
    private final zzcwj zzb;
    private final zzeyk zzc;
    private final zzeyn zzd;
    private final Executor zze;
    private final ScheduledExecutorService zzf;
    private final zzcsq<AdT> zzg;
    private final zzebo zzh;
    private final zzdyf zzi;

    public zzebt(zzexl zzexlVar, zzebo zzeboVar, zzcwj zzcwjVar, zzeyk zzeykVar, zzeyn zzeynVar, zzcsq<AdT> zzcsqVar, Executor executor, ScheduledExecutorService scheduledExecutorService, zzdyf zzdyfVar) {
        this.zza = zzexlVar;
        this.zzh = zzeboVar;
        this.zzb = zzcwjVar;
        this.zzc = zzeykVar;
        this.zzd = zzeynVar;
        this.zzg = zzcsqVar;
        this.zze = executor;
        this.zzf = scheduledExecutorService;
        this.zzi = zzdyfVar;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0044  */
    @Override // com.google.android.gms.internal.ads.zzfjz
    public final /* bridge */ /* synthetic */ zzfla zza(zzete zzeteVar) throws Exception {
        String strZza;
        int i;
        final zzete zzeteVar2 = zzeteVar;
        int i2 = zzeteVar2.zzb.zzb.zze;
        if (i2 == 0) {
            strZza = "No ad config.";
        } else if (i2 < 200 || i2 >= 300) {
            if (i2 < 300 || i2 >= 400) {
                StringBuilder sb = new StringBuilder(46);
                sb.append("Received error HTTP response code: ");
                sb.append(i2);
                strZza = sb.toString();
            } else {
                strZza = "No location header to follow redirect or too many redirects.";
            }
        } else if (((Boolean) zzbba.zzc().zzb(zzbfq.zzdH)).booleanValue()) {
            strZza = "No ad config.";
        } else {
            strZza = "No fill.";
        }
        zzesu zzesuVar = zzeteVar2.zzb.zzb.zzi;
        if (zzesuVar != null) {
            strZza = zzesuVar.zza();
        }
        this.zzi.zza(zzeteVar2.zzb.zzb);
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfB)).booleanValue() && (i = zzeteVar2.zzb.zzb.zze) != 0 && (i < 200 || i >= 300)) {
            return zzfks.zzc(new zzebr(3, strZza));
        }
        zzewr zzewrVarZzi = zzeww.zza(zzfks.zzc(new zzebr(3, strZza)), zzexf.RENDER_CONFIG_INIT, this.zza).zzi();
        this.zzb.zzh(new zzcog(zzeteVar2, this.zzd, this.zzc), this.zze);
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzfC)).booleanValue()) {
            for (zzess zzessVar : zzeteVar2.zzb.zza) {
                this.zzi.zzb(zzessVar);
                Iterator<String> it = zzessVar.zza.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        this.zzi.zzc(zzessVar, 0L, zzeuf.zzd(1, null, null));
                        break;
                    }
                    zzdya<AdT> zzdyaVarZza = this.zzg.zza(zzessVar.zzb, it.next());
                    if (zzdyaVarZza != null && zzdyaVarZza.zza(zzeteVar2, zzessVar)) {
                        break;
                    }
                }
            }
        }
        int i3 = 0;
        for (final zzess zzessVar2 : zzeteVar2.zzb.zza) {
            for (String str : zzessVar2.zza) {
                final zzdya<AdT> zzdyaVarZza2 = this.zzg.zza(zzessVar2.zzb, str);
                if (zzdyaVarZza2 != null && zzdyaVarZza2.zza(zzeteVar2, zzessVar2)) {
                    zzexc<I> zzexcVarZza = this.zza.zza(zzexf.RENDER_CONFIG_WATERFALL, zzewrVarZzi);
                    StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 26);
                    sb2.append("render-config-");
                    sb2.append(i3);
                    sb2.append("-");
                    sb2.append(str);
                    zzewrVarZzi = zzexcVarZza.zza(sb2.toString()).zzg(Throwable.class, new zzfjz(this, zzeteVar2, zzessVar2, zzdyaVarZza2) { // from class: com.google.android.gms.internal.ads.zzebs
                        private final zzebt zza;
                        private final zzete zzb;
                        private final zzess zzc;
                        private final zzdya zzd;

                        {
                            this.zza = this;
                            this.zzb = zzeteVar2;
                            this.zzc = zzessVar2;
                            this.zzd = zzdyaVarZza2;
                        }

                        @Override // com.google.android.gms.internal.ads.zzfjz
                        public final zzfla zza(Object obj) {
                            return this.zza.zzb(this.zzb, this.zzc, this.zzd, (Throwable) obj);
                        }
                    }).zzi();
                    break;
                }
            }
            i3++;
        }
        return zzewrVarZzi;
    }

    final /* synthetic */ zzfla zzb(zzete zzeteVar, zzess zzessVar, zzdya zzdyaVar, Throwable th) throws Exception {
        zzebo zzeboVar = this.zzh;
        zzesv zzesvVar = zzeteVar.zzb.zzb;
        zzfla zzflaVarZzh = zzfks.zzh(zzdyaVar.zzb(zzeteVar, zzessVar), zzessVar.zzM, TimeUnit.MILLISECONDS, this.zzf);
        zzeboVar.zza(zzesvVar, zzessVar, zzflaVarZzh);
        return zzflaVarZzh;
    }
}
