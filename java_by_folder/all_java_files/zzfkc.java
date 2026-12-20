package com.google.android.gms.internal.ads;

import java.util.List;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
abstract class zzfkc<V, C> extends zzfjs<V, C> {
    private List<zzfkb<V>> zza;

    zzfkc(zzfgu<? extends zzfla<? extends V>> zzfguVar, boolean z) {
        super(zzfguVar, true, true);
        List<zzfkb<V>> listZzi = zzfguVar.isEmpty() ? zzfgz.zzi() : zzfhr.zza(zzfguVar.size());
        for (int i = 0; i < zzfguVar.size(); i++) {
            listZzi.add(null);
        }
        this.zza = listZzi;
    }

    @Override // com.google.android.gms.internal.ads.zzfjs
    final void zzB(int i) {
        super.zzB(i);
        this.zza = null;
    }

    abstract C zzI(List<zzfkb<V>> list);

    @Override // com.google.android.gms.internal.ads.zzfjs
    final void zzw(int i, @NullableDecl V v) {
        List<zzfkb<V>> list = this.zza;
        if (list != null) {
            list.set(i, new zzfkb<>(v));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzfjs
    final void zzx() {
        List<zzfkb<V>> list = this.zza;
        if (list != null) {
            zzh(zzI(list));
        }
    }
}
