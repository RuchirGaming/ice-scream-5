package com.google.android.gms.internal.ads;

import java.util.Arrays;
import java.util.Iterator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class zzfhi<E> extends zzfgs<E> {

    @NullableDecl
    Object[] zzd;
    private int zze;

    public zzfhi() {
        super(4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.ads.zzfgs, com.google.android.gms.internal.ads.zzfgt
    public final /* bridge */ /* synthetic */ zzfgt zzc(Object obj) {
        zze(obj);
        return this;
    }

    public final zzfhi<E> zze(E e) {
        if (e == null) {
            throw null;
        }
        if (this.zzd != null) {
            int iZzj = zzfhj.zzj(this.zzb);
            int length = this.zzd.length;
            if (iZzj <= length) {
                int i = length - 1;
                int iHashCode = e.hashCode();
                int iZza = zzfgr.zza(iHashCode);
                while (true) {
                    int i2 = iZza & i;
                    Object[] objArr = this.zzd;
                    Object obj = objArr[i2];
                    if (obj != null) {
                        if (obj.equals(e)) {
                            break;
                        }
                        iZza = i2 + 1;
                    } else {
                        objArr[i2] = e;
                        this.zze += iHashCode;
                        super.zza(e);
                        break;
                    }
                }
                return this;
            }
        }
        this.zzd = null;
        super.zza(e);
        return this;
    }

    public final zzfhi<E> zzf(Iterable<? extends E> iterable) {
        if (this.zzd != null) {
            Iterator<? extends E> it = iterable.iterator();
            while (it.hasNext()) {
                zze(it.next());
            }
        } else {
            super.zzb(iterable);
        }
        return this;
    }

    zzfhi(int i) {
        super(i);
        this.zzd = new Object[zzfhj.zzj(i)];
    }

    public final zzfhj<E> zzg() {
        zzfhj<E> zzfhjVarZzp;
        int i = this.zzb;
        if (i == 0) {
            return zzfis.zza;
        }
        if (i == 1) {
            return new zzfix(this.zza[0]);
        }
        if (this.zzd == null || zzfhj.zzj(i) != this.zzd.length) {
            zzfhjVarZzp = zzfhj.zzp(this.zzb, this.zza);
            this.zzb = zzfhjVarZzp.size();
        } else {
            Object[] objArrCopyOf = zzfhj.zzq(this.zzb, this.zza.length) ? Arrays.copyOf(this.zza, this.zzb) : this.zza;
            int i2 = this.zze;
            Object[] objArr = this.zzd;
            zzfhjVarZzp = new zzfis<>(objArrCopyOf, i2, objArr, objArr.length - 1, this.zzb);
        }
        this.zzc = true;
        this.zzd = null;
        return zzfhjVarZzp;
    }
}
