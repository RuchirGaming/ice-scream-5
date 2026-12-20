package com.google.android.gms.internal.ads;

import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzfix<E> extends zzfhj<E> {
    final transient E zza;
    private transient int zzb;

    zzfix(E e) {
        if (e == null) {
            throw null;
        }
        this.zza = e;
    }

    @Override // com.google.android.gms.internal.ads.zzfgu, java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.zza.equals(obj);
    }

    @Override // com.google.android.gms.internal.ads.zzfhj, java.util.Collection, java.util.Set
    public final int hashCode() {
        int i = this.zzb;
        if (i != 0) {
            return i;
        }
        int iHashCode = this.zza.hashCode();
        this.zzb = iHashCode;
        return iHashCode;
    }

    @Override // com.google.android.gms.internal.ads.zzfhj, com.google.android.gms.internal.ads.zzfgu, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final /* bridge */ /* synthetic */ Iterator iterator() {
        return new zzfhk(this.zza);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        String string = this.zza.toString();
        StringBuilder sb = new StringBuilder(String.valueOf(string).length() + 2);
        sb.append('[');
        sb.append(string);
        sb.append(']');
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.ads.zzfhj, com.google.android.gms.internal.ads.zzfgu
    /* JADX INFO: renamed from: zza */
    public final zzfja<E> iterator() {
        return new zzfhk(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzfgu
    final boolean zzf() {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzfgu
    final int zzg(Object[] objArr, int i) {
        objArr[i] = this.zza;
        return i + 1;
    }

    @Override // com.google.android.gms.internal.ads.zzfhj
    final boolean zzk() {
        return this.zzb != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzfhj
    final zzfgz<E> zzl() {
        return zzfgz.zzj(this.zza);
    }

    zzfix(E e, int i) {
        this.zza = e;
        this.zzb = i;
    }
}
