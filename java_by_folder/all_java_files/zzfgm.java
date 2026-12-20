package com.google.android.gms.internal.ads;

import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzfgm extends zzfgo {
    zzfgm() {
        super(null);
    }

    static final zzfgo zzf(int i) {
        if (i < 0) {
            return zzfgo.zzb;
        }
        return i > 0 ? zzfgo.zzc : zzfgo.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzfgo
    public final <T> zzfgo zza(@NullableDecl T t, @NullableDecl T t2, Comparator<T> comparator) {
        return zzf(comparator.compare(t, t2));
    }

    @Override // com.google.android.gms.internal.ads.zzfgo
    public final zzfgo zzb(int i, int i2) {
        int i3;
        if (i < i2) {
            i3 = -1;
        } else {
            i3 = i > i2 ? 1 : 0;
        }
        return zzf(i3);
    }

    @Override // com.google.android.gms.internal.ads.zzfgo
    public final zzfgo zzc(boolean z, boolean z2) {
        return zzf(zzfjf.zza(z2, z));
    }

    @Override // com.google.android.gms.internal.ads.zzfgo
    public final zzfgo zzd(boolean z, boolean z2) {
        return zzf(zzfjf.zza(z, z2));
    }

    @Override // com.google.android.gms.internal.ads.zzfgo
    public final int zze() {
        return 0;
    }
}
