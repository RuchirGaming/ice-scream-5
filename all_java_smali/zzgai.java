package com.google.android.gms.internal.ads;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzgai implements Iterator<zzfxf> {
    private final ArrayDeque<zzgaj> zza;
    private zzfxf zzb;

    /* synthetic */ zzgai(zzfxj zzfxjVar, zzgag zzgagVar) {
        if (!(zzfxjVar instanceof zzgaj)) {
            this.zza = null;
            this.zzb = (zzfxf) zzfxjVar;
            return;
        }
        zzgaj zzgajVar = (zzgaj) zzfxjVar;
        ArrayDeque<zzgaj> arrayDeque = new ArrayDeque<>(zzgajVar.zzf());
        this.zza = arrayDeque;
        arrayDeque.push(zzgajVar);
        this.zzb = zzb(zzgajVar.zzd);
    }

    private final zzfxf zzb(zzfxj zzfxjVar) {
        while (zzfxjVar instanceof zzgaj) {
            zzgaj zzgajVar = (zzgaj) zzfxjVar;
            this.zza.push(zzgajVar);
            zzfxjVar = zzgajVar.zzd;
        }
        return (zzfxf) zzfxjVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.zzb != null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.Iterator
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final zzfxf next() {
        zzfxf zzfxfVarZzb;
        zzfxf zzfxfVar = this.zzb;
        if (zzfxfVar == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque<zzgaj> arrayDeque = this.zza;
            zzfxfVarZzb = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            zzfxfVarZzb = zzb(this.zza.pop().zze);
        } while (zzfxfVarZzb.zzr());
        this.zzb = zzfxfVarZzb;
        return zzfxfVar;
    }
}
