package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.BlockingQueue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzap implements zzab {
    private final Map<String, List<zzac<?>>> zza = new HashMap();
    private final zzo zzb;
    private final BlockingQueue<zzac<?>> zzc;
    private final zzt zzd;

    /* JADX WARN: Multi-variable type inference failed */
    zzap(zzo zzoVar, zzo zzoVar2, BlockingQueue<zzac<?>> blockingQueue, zzt zztVar) {
        this.zzd = blockingQueue;
        this.zzb = zzoVar;
        this.zzc = zzoVar2;
    }

    @Override // com.google.android.gms.internal.ads.zzab
    public final void zza(zzac<?> zzacVar, zzai<?> zzaiVar) {
        List<zzac<?>> listRemove;
        zzl zzlVar = zzaiVar.zzb;
        if (zzlVar == null || zzlVar.zza(System.currentTimeMillis())) {
            zzb(zzacVar);
            return;
        }
        String strZzi = zzacVar.zzi();
        synchronized (this) {
            listRemove = this.zza.remove(strZzi);
        }
        if (listRemove != null) {
            if (zzao.zzb) {
                zzao.zza("Releasing %d waiting requests for cacheKey=%s.", Integer.valueOf(listRemove.size()), strZzi);
            }
            Iterator<zzac<?>> it = listRemove.iterator();
            while (it.hasNext()) {
                this.zzd.zza(it.next(), zzaiVar, null);
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzab
    public final synchronized void zzb(zzac<?> zzacVar) {
        String strZzi = zzacVar.zzi();
        List<zzac<?>> listRemove = this.zza.remove(strZzi);
        if (listRemove == null || listRemove.isEmpty()) {
            return;
        }
        if (zzao.zzb) {
            zzao.zza("%d waiting requests for cacheKey=%s; resend to network", Integer.valueOf(listRemove.size()), strZzi);
        }
        zzac<?> zzacVarRemove = listRemove.remove(0);
        this.zza.put(strZzi, listRemove);
        zzacVarRemove.zzu(this);
        try {
            this.zzc.put(zzacVarRemove);
        } catch (InterruptedException e) {
            zzao.zzc("Couldn't add request to queue. %s", e.toString());
            Thread.currentThread().interrupt();
            this.zzb.zza();
        }
    }

    final synchronized boolean zzc(zzac<?> zzacVar) {
        String strZzi = zzacVar.zzi();
        if (!this.zza.containsKey(strZzi)) {
            this.zza.put(strZzi, null);
            zzacVar.zzu(this);
            if (zzao.zzb) {
                zzao.zzb("new request, sending to network %s", strZzi);
            }
            return false;
        }
        List<zzac<?>> arrayList = this.zza.get(strZzi);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        zzacVar.zzc("waiting-for-response");
        arrayList.add(zzacVar);
        this.zza.put(strZzi, arrayList);
        if (zzao.zzb) {
            zzao.zzb("Request for cacheKey=%s is in flight, putting on hold.", strZzi);
        }
        return true;
    }
}
