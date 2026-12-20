package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzgah {
    private final ArrayDeque<zzfxj> zza = new ArrayDeque<>();

    private zzgah() {
    }

    static /* synthetic */ zzfxj zza(zzgah zzgahVar, zzfxj zzfxjVar, zzfxj zzfxjVar2) {
        zzgahVar.zzb(zzfxjVar);
        zzgahVar.zzb(zzfxjVar2);
        zzfxj zzfxjVarPop = zzgahVar.zza.pop();
        while (!zzgahVar.zza.isEmpty()) {
            zzfxjVarPop = new zzgaj(zzgahVar.zza.pop(), zzfxjVarPop, null);
        }
        return zzfxjVarPop;
    }

    private final void zzb(zzfxj zzfxjVar) {
        zzgag zzgagVar;
        if (!zzfxjVar.zzg()) {
            if (zzfxjVar instanceof zzgaj) {
                zzgaj zzgajVar = (zzgaj) zzfxjVar;
                zzb(zzgajVar.zzd);
                zzb(zzgajVar.zze);
                return;
            } else {
                String strValueOf = String.valueOf(zzfxjVar.getClass());
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 49);
                sb.append("Has a new type of ByteString been created? Found ");
                sb.append(strValueOf);
                throw new IllegalArgumentException(sb.toString());
            }
        }
        int iZzc = zzc(zzfxjVar.zzc());
        int iZzh = zzgaj.zzh(iZzc + 1);
        if (this.zza.isEmpty() || this.zza.peek().zzc() >= iZzh) {
            this.zza.push(zzfxjVar);
            return;
        }
        int iZzh2 = zzgaj.zzh(iZzc);
        zzfxj zzfxjVarPop = this.zza.pop();
        while (true) {
            zzgagVar = null;
            if (this.zza.isEmpty() || this.zza.peek().zzc() >= iZzh2) {
                break;
            } else {
                zzfxjVarPop = new zzgaj(this.zza.pop(), zzfxjVarPop, zzgagVar);
            }
        }
        zzgaj zzgajVar2 = new zzgaj(zzfxjVarPop, zzfxjVar, zzgagVar);
        while (!this.zza.isEmpty()) {
            if (this.zza.peek().zzc() >= zzgaj.zzh(zzc(zzgajVar2.zzc()) + 1)) {
                break;
            } else {
                zzgajVar2 = new zzgaj(this.zza.pop(), zzgajVar2, zzgagVar);
            }
        }
        this.zza.push(zzgajVar2);
    }

    private static final int zzc(int i) {
        int iBinarySearch = Arrays.binarySearch(zzgaj.zza, i);
        return iBinarySearch < 0 ? (-(iBinarySearch + 1)) - 1 : iBinarySearch;
    }

    /* synthetic */ zzgah(zzgag zzgagVar) {
    }
}
