package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfxb implements Comparator<zzfxj> {
    zzfxb() {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzfxj zzfxjVar, zzfxj zzfxjVar2) {
        zzfxj zzfxjVar3 = zzfxjVar;
        zzfxj zzfxjVar4 = zzfxjVar2;
        zzfxe it = zzfxjVar3.iterator();
        zzfxe it2 = zzfxjVar4.iterator();
        while (it.hasNext() && it2.hasNext()) {
            int iCompare = Integer.compare(it.zza() & 255, it2.zza() & 255);
            if (iCompare != 0) {
                return iCompare;
            }
        }
        return Integer.compare(zzfxjVar3.zzc(), zzfxjVar4.zzc());
    }
}
