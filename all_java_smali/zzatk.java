package com.google.android.gms.internal.ads;

import java.util.Comparator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzatk implements Comparator<zzatq> {
    zzatk(zzatm zzatmVar) {
    }

    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(zzatq zzatqVar, zzatq zzatqVar2) {
        zzatq zzatqVar3 = zzatqVar;
        zzatq zzatqVar4 = zzatqVar2;
        int i = zzatqVar3.zzc - zzatqVar4.zzc;
        return i != 0 ? i : (int) (zzatqVar3.zza - zzatqVar4.zza);
    }
}
