package com.google.android.gms.internal.ads;

import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public abstract class zzfil<T> implements Comparator<T> {
    protected zzfil() {
    }

    public static <C extends Comparable> zzfil<C> zzb() {
        return zzfij.zza;
    }

    public static <T> zzfil<T> zzc(Comparator<T> comparator) {
        return comparator instanceof zzfil ? (zzfil) comparator : new zzfgl(comparator);
    }

    @Override // java.util.Comparator
    public abstract int compare(@NullableDecl T t, @NullableDecl T t2);

    public <S extends T> zzfil<S> zza() {
        return new zzfiu(this);
    }
}
