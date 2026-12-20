package com.google.android.gms.internal.ads;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzelg<T> {
    private final Set<zzeld<? extends zzelc<T>>> zza;
    private final Executor zzb;

    public zzelg(Executor executor, Set<zzeld<? extends zzelc<T>>> set) {
        this.zzb = executor;
        this.zza = set;
    }

    public final zzfla<T> zza(final T t) {
        final ArrayList arrayList = new ArrayList(this.zza.size());
        for (final zzeld<? extends zzelc<T>> zzeldVar : this.zza) {
            zzfla<S> zzflaVarZza = zzeldVar.zza();
            if (zzbhe.zza.zze().booleanValue()) {
                final long jElapsedRealtime = com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime();
                zzflaVarZza.zze(new Runnable(zzeldVar, jElapsedRealtime) { // from class: com.google.android.gms.internal.ads.zzele
                    private final zzeld zza;
                    private final long zzb;

                    {
                        this.zza = zzeldVar;
                        this.zzb = jElapsedRealtime;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        zzeld zzeldVar2 = this.zza;
                        long j = this.zzb;
                        String canonicalName = zzeldVar2.getClass().getCanonicalName();
                        long jElapsedRealtime2 = com.google.android.gms.ads.internal.zzs.zzj().elapsedRealtime();
                        StringBuilder sb = new StringBuilder(String.valueOf(canonicalName).length() + 40);
                        sb.append("Signal runtime : ");
                        sb.append(canonicalName);
                        sb.append(" = ");
                        sb.append(jElapsedRealtime2 - j);
                        com.google.android.gms.ads.internal.util.zze.zza(sb.toString());
                    }
                }, zzccz.zzf);
            }
            arrayList.add(zzflaVarZza);
        }
        return zzfks.zzo(arrayList).zza(new Callable(arrayList, t) { // from class: com.google.android.gms.internal.ads.zzelf
            private final List zza;
            private final Object zzb;

            {
                this.zza = arrayList;
                this.zzb = t;
            }

            @Override // java.util.concurrent.Callable
            public final Object call() {
                List list = this.zza;
                Object obj = this.zzb;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    zzelc zzelcVar = (zzelc) ((zzfla) it.next()).get();
                    if (zzelcVar != null) {
                        zzelcVar.zzd(obj);
                    }
                }
                return obj;
            }
        }, this.zzb);
    }
}
