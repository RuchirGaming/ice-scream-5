package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzcsn;
import com.google.android.gms.internal.ads.zzcvq;
import java.util.Iterator;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzepk<R extends zzcvq<AdT>, AdT extends zzcsn> implements zzeqj<R, zzeve<AdT>> {
    private R zza;
    private final Executor zzb = zzflh.zza();

    public final R zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzeqj
    public final zzfla<zzeve<AdT>> zzb(zzeqk zzeqkVar, zzeqi<R> zzeqiVar) {
        zzcvp<R> zzcvpVarZza = zzeqiVar.zza(zzeqkVar.zzb);
        zzcvpVarZza.zzh(new zzeqp(true));
        R rZzf = zzcvpVarZza.zzf();
        this.zza = rZzf;
        final zzctq zzctqVarZzc = rZzf.zzc();
        final zzeve zzeveVar = new zzeve();
        zzbxf zzbxfVar = zzeqkVar.zza;
        return zzfks.zzj(zzfks.zzi(zzfkj.zzw((zzfla) (zzbxfVar != null ? zzctqVarZzc.zza(zzfks.zza(zzbxfVar)) : zzctqVarZzc.zzb())), new zzfjz(this, zzeveVar, zzctqVarZzc) { // from class: com.google.android.gms.internal.ads.zzepi
            private final zzepk zza;
            private final zzeve zzb;
            private final zzctq zzc;

            {
                this.zza = this;
                this.zzb = zzeveVar;
                this.zzc = zzctqVarZzc;
            }

            @Override // com.google.android.gms.internal.ads.zzfjz
            public final zzfla zza(Object obj) {
                zzeve zzeveVar2 = this.zzb;
                zzctq zzctqVar = this.zzc;
                zzete zzeteVar = (zzete) obj;
                zzeveVar2.zzb = zzeteVar;
                Iterator<zzess> it = zzeteVar.zzb.zza.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Iterator<String> it2 = it.next().zza.iterator();
                    while (it2.hasNext()) {
                        if (!it2.next().contains("FirstPartyRenderer")) {
                            return zzfks.zza(null);
                        }
                        z = true;
                    }
                }
                if (z) {
                    return zzctqVar.zzc(zzfks.zza(zzeteVar));
                }
                return zzfks.zza(null);
            }
        }, this.zzb), new zzfei(zzeveVar) { // from class: com.google.android.gms.internal.ads.zzepj
            private final zzeve zza;

            {
                this.zza = zzeveVar;
            }

            @Override // com.google.android.gms.internal.ads.zzfei
            public final Object apply(Object obj) {
                zzeve zzeveVar2 = this.zza;
                zzeveVar2.zzc = (AdT) obj;
                return zzeveVar2;
            }
        }, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzeqj
    public final /* bridge */ /* synthetic */ Object zzc() {
        return this.zza;
    }
}
