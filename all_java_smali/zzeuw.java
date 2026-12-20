package com.google.android.gms.internal.ads;

import android.os.Parcelable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzeuw implements zzeuv {
    private final ConcurrentHashMap<zzevf, zzeuu> zza;
    private final zzevc zzb;
    private final zzeuy zzc = new zzeuy();

    public zzeuw(zzevc zzevcVar) {
        this.zza = new ConcurrentHashMap<>(zzevcVar.zzd);
        this.zzb = zzevcVar;
    }

    private final void zzf() {
        Parcelable.Creator<zzevc> creator = zzevc.CREATOR;
        if (((Boolean) zzbba.zzc().zzb(zzbfq.zzex)).booleanValue()) {
            StringBuilder sb = new StringBuilder();
            sb.append(this.zzb.zzb);
            sb.append(" PoolCollection");
            sb.append(this.zzc.zzg());
            int i = 0;
            for (Map.Entry<zzevf, zzeuu> entry : this.zza.entrySet()) {
                i++;
                sb.append(i);
                sb.append(". ");
                sb.append(entry.getValue());
                sb.append("#");
                sb.append(entry.getKey().hashCode());
                sb.append("    ");
                for (int i2 = 0; i2 < entry.getValue().zzc(); i2++) {
                    sb.append("[O]");
                }
                for (int iZzc = entry.getValue().zzc(); iZzc < this.zzb.zzd; iZzc++) {
                    sb.append("[ ]");
                }
                sb.append("\n");
                sb.append(entry.getValue().zzg());
                sb.append("\n");
            }
            while (i < this.zzb.zzc) {
                i++;
                sb.append(i);
                sb.append(".\n");
            }
            com.google.android.gms.ads.internal.util.zze.zzd(sb.toString());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzeuv
    public final synchronized zzeve<?> zza(zzevf zzevfVar) {
        zzeve<?> zzeveVarZzb;
        zzeuu zzeuuVar = this.zza.get(zzevfVar);
        if (zzeuuVar != null) {
            zzeveVarZzb = zzeuuVar.zzb();
            if (zzeveVarZzb == null) {
                this.zzc.zzb();
            }
            zzevs zzevsVarZzh = zzeuuVar.zzh();
            if (zzeveVarZzb != null) {
                zzavv zzavvVarZza = zzawd.zza();
                zzavt zzavtVarZza = zzavu.zza();
                zzavtVarZza.zza(zzavy.IN_MEMORY);
                zzavz zzavzVarZza = zzawa.zza();
                zzavzVarZza.zza(zzevsVarZzh.zza);
                zzavzVarZza.zzb(zzevsVarZzh.zzb);
                zzavtVarZza.zzb(zzavzVarZza);
                zzavvVarZza.zza(zzavtVarZza);
                zzeveVarZzb.zza.zzd().zzk(zzavvVarZza.zzah());
            }
            zzf();
        } else {
            this.zzc.zza();
            zzf();
            zzeveVarZzb = null;
        }
        return zzeveVarZzb;
    }

    @Override // com.google.android.gms.internal.ads.zzeuv
    public final synchronized boolean zzb(zzevf zzevfVar, zzeve<?> zzeveVar) {
        boolean zZza;
        zzeuu zzeuuVar = this.zza.get(zzevfVar);
        zzeveVar.zzd = com.google.android.gms.ads.internal.zzs.zzj().currentTimeMillis();
        if (zzeuuVar == null) {
            zzevc zzevcVar = this.zzb;
            zzeuuVar = new zzeuu(zzevcVar.zzd, zzevcVar.zze * 1000);
            int size = this.zza.size();
            zzevc zzevcVar2 = this.zzb;
            if (size == zzevcVar2.zzc) {
                int i = zzevcVar2.zzg;
                int i2 = i - 1;
                zzevf key = null;
                if (i == 0) {
                    throw null;
                }
                long jZzd = Long.MAX_VALUE;
                if (i2 == 0) {
                    for (Map.Entry<zzevf, zzeuu> entry : this.zza.entrySet()) {
                        if (entry.getValue().zzd() < jZzd) {
                            jZzd = entry.getValue().zzd();
                            key = entry.getKey();
                        }
                    }
                    if (key != null) {
                        this.zza.remove(key);
                    }
                } else if (i2 == 1) {
                    for (Map.Entry<zzevf, zzeuu> entry2 : this.zza.entrySet()) {
                        if (entry2.getValue().zze() < jZzd) {
                            jZzd = entry2.getValue().zze();
                            key = entry2.getKey();
                        }
                    }
                    if (key != null) {
                        this.zza.remove(key);
                    }
                } else if (i2 == 2) {
                    int iZzf = Integer.MAX_VALUE;
                    for (Map.Entry<zzevf, zzeuu> entry3 : this.zza.entrySet()) {
                        if (entry3.getValue().zzf() < iZzf) {
                            iZzf = entry3.getValue().zzf();
                            key = entry3.getKey();
                        }
                    }
                    if (key != null) {
                        this.zza.remove(key);
                    }
                }
                this.zzc.zzd();
            }
            this.zza.put(zzevfVar, zzeuuVar);
            this.zzc.zzc();
        }
        zZza = zzeuuVar.zza(zzeveVar);
        this.zzc.zze();
        zzeux zzeuxVarZzf = this.zzc.zzf();
        zzevs zzevsVarZzh = zzeuuVar.zzh();
        if (zzeveVar != null) {
            zzavv zzavvVarZza = zzawd.zza();
            zzavt zzavtVarZza = zzavu.zza();
            zzavtVarZza.zza(zzavy.IN_MEMORY);
            zzawb zzawbVarZza = zzawc.zza();
            zzawbVarZza.zza(zzeuxVarZzf.zza);
            zzawbVarZza.zzb(zzeuxVarZzf.zzb);
            zzawbVarZza.zzc(zzevsVarZzh.zzb);
            zzavtVarZza.zzc(zzawbVarZza);
            zzavvVarZza.zza(zzavtVarZza);
            zzeveVar.zza.zzd().zzl(zzavvVarZza.zzah());
        }
        zzf();
        return zZza;
    }

    @Override // com.google.android.gms.internal.ads.zzeuv
    public final synchronized boolean zzc(zzevf zzevfVar) {
        zzeuu zzeuuVar = this.zza.get(zzevfVar);
        if (zzeuuVar != null) {
            return zzeuuVar.zzc() < this.zzb.zzd;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzeuv
    @Deprecated
    public final zzevf zzd(zzazs zzazsVar, String str, zzbad zzbadVar) {
        return new zzevg(zzazsVar, str, new zzbxj(this.zzb.zza).zza().zzk, this.zzb.zzf, zzbadVar);
    }

    @Override // com.google.android.gms.internal.ads.zzeuv
    public final zzevc zze() {
        return this.zzb;
    }
}
