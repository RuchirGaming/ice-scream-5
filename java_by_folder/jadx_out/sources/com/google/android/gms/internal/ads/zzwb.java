package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import java.io.IOException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzwb implements zzpr {
    public static final zzpx zza = zzvy.zza;
    private final List<zzahq> zzb;
    private final zzahd zzc;
    private final SparseIntArray zzd;
    private final zzwe zze;
    private final SparseArray<zzwg> zzf;
    private final SparseBooleanArray zzg;
    private final SparseBooleanArray zzh;
    private final zzvx zzi;
    private zzvw zzj;
    private zzpu zzk;
    private int zzl;
    private boolean zzm;
    private boolean zzn;
    private boolean zzo;
    private int zzp;
    private int zzq;

    public zzwb() {
        this(0);
    }

    static /* synthetic */ int zzb(zzwb zzwbVar) {
        int i = zzwbVar.zzl;
        zzwbVar.zzl = i + 1;
        return i;
    }

    static /* synthetic */ int zzn(zzwb zzwbVar, int i) {
        zzwbVar.zzl = 0;
        return 0;
    }

    static /* synthetic */ boolean zzo(zzwb zzwbVar, boolean z) {
        zzwbVar.zzm = true;
        return true;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final boolean zzd(zzps zzpsVar) throws IOException {
        byte[] bArrZzi = this.zzc.zzi();
        zzpo zzpoVar = (zzpo) zzpsVar;
        zzpoVar.zzh(bArrZzi, 0, 940, false);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    zzpoVar.zze(i, false);
                    return true;
                }
                if (bArrZzi[(i2 * TsExtractor.TS_PACKET_SIZE) + i] != 71) {
                    break;
                }
                i2++;
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zze(zzpu zzpuVar) {
        this.zzk = zzpuVar;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zzg(long j, long j2) {
        zzvw zzvwVar;
        int size = this.zzb.size();
        for (int i = 0; i < size; i++) {
            zzahq zzahqVar = this.zzb.get(i);
            if (zzahqVar.zzc() == C.TIME_UNSET || (zzahqVar.zzc() != 0 && zzahqVar.zza() != j2)) {
                zzahqVar.zzd(j2);
            }
        }
        if (j2 != 0 && (zzvwVar = this.zzj) != null) {
            zzvwVar.zzb(j2);
        }
        this.zzc.zza(0);
        this.zzd.clear();
        for (int i2 = 0; i2 < this.zzf.size(); i2++) {
            this.zzf.valueAt(i2).zzb();
        }
        this.zzp = 0;
    }

    public zzwb(int i) {
        this(1, 0, TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
    }

    public zzwb(int i, int i2, int i3) {
        zzahq zzahqVar = new zzahq(0L);
        this.zze = new zzuq(0);
        this.zzb = Collections.singletonList(zzahqVar);
        this.zzc = new zzahd(new byte[9400], 0);
        this.zzg = new SparseBooleanArray();
        this.zzh = new SparseBooleanArray();
        this.zzf = new SparseArray<>();
        this.zzd = new SparseIntArray();
        this.zzi = new zzvx(TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
        this.zzq = -1;
        this.zzg.clear();
        this.zzf.clear();
        SparseArray sparseArray = new SparseArray();
        int size = sparseArray.size();
        for (int i4 = 0; i4 < size; i4++) {
            this.zzf.put(sparseArray.keyAt(i4), (zzwg) sparseArray.valueAt(i4));
        }
        this.zzf.put(0, new zzvt(new zzvz(this)));
    }

    /* JADX WARN: Code duplicated, block: B:88:0x01b0  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v21 */
    /* JADX WARN: Type inference failed for: r3v22 */
    @Override // com.google.android.gms.internal.ads.zzpr
    public final int zzf(zzps zzpsVar, zzqj zzqjVar) throws IOException {
        ?? r3;
        long j;
        boolean z;
        long jZzo = zzpsVar.zzo();
        if (!this.zzm) {
            r3 = 0;
        } else {
            if (jZzo != -1 && !this.zzi.zza()) {
                return this.zzi.zzb(zzpsVar, zzqjVar, this.zzq);
            }
            if (this.zzn) {
                j = 0;
            } else {
                this.zzn = true;
                if (this.zzi.zzc() != C.TIME_UNSET) {
                    j = 0;
                    zzvw zzvwVar = new zzvw(this.zzi.zzd(), this.zzi.zzc(), jZzo, this.zzq, TsExtractor.DEFAULT_TIMESTAMP_SEARCH_BYTES);
                    this.zzj = zzvwVar;
                    this.zzk.zzbk(zzvwVar.zza());
                } else {
                    j = 0;
                    this.zzk.zzbk(new zzql(this.zzi.zzc(), 0L));
                }
            }
            if (this.zzo) {
                z = false;
                this.zzo = false;
                zzg(j, j);
                if (zzpsVar.zzn() != j) {
                    zzqjVar.zza = j;
                    return 1;
                }
            } else {
                z = false;
            }
            zzvw zzvwVar2 = this.zzj;
            r3 = z;
            if (zzvwVar2 != null) {
                r3 = z;
                if (zzvwVar2.zzc()) {
                    return this.zzj.zzd(zzpsVar, zzqjVar);
                }
            }
        }
        byte[] bArrZzi = this.zzc.zzi();
        if (9400 - this.zzc.zzg() < 188) {
            int iZzd = this.zzc.zzd();
            if (iZzd > 0) {
                System.arraycopy(bArrZzi, this.zzc.zzg(), bArrZzi, r3, iZzd);
            }
            this.zzc.zzb(bArrZzi, iZzd);
        }
        while (this.zzc.zzd() < 188) {
            int iZze = this.zzc.zze();
            int iZza = zzpsVar.zza(bArrZzi, iZze, 9400 - iZze);
            if (iZza == -1) {
                return -1;
            }
            this.zzc.zzf(iZze + iZza);
        }
        int iZzg = this.zzc.zzg();
        int iZze2 = this.zzc.zze();
        int iZza2 = zzwh.zza(this.zzc.zzi(), iZzg, iZze2);
        this.zzc.zzh(iZza2);
        int i = iZza2 + TsExtractor.TS_PACKET_SIZE;
        if (i > iZze2) {
            this.zzp += iZza2 - iZzg;
        } else {
            this.zzp = r3;
        }
        int iZze3 = this.zzc.zze();
        if (i > iZze3) {
            return r3;
        }
        int iZzv = this.zzc.zzv();
        if ((8388608 & iZzv) != 0) {
            this.zzc.zzh(i);
            return r3;
        }
        int i2 = (4194304 & iZzv) != 0 ? 1 : 0;
        int i3 = (iZzv >> 8) & 8191;
        int i4 = iZzv & 32;
        zzwg zzwgVar = (iZzv & 16) != 0 ? this.zzf.get(i3) : null;
        if (zzwgVar == null) {
            this.zzc.zzh(i);
            return r3;
        }
        int i5 = iZzv & 15;
        int i6 = this.zzd.get(i3, i5 - 1);
        this.zzd.put(i3, i5);
        if (i6 == i5) {
            this.zzc.zzh(i);
            return r3;
        }
        if (i5 != ((i6 + 1) & 15)) {
            zzwgVar.zzb();
        }
        if (i4 != 0) {
            int iZzn = this.zzc.zzn();
            i2 |= (this.zzc.zzn() & 64) != 0 ? 2 : 0;
            this.zzc.zzk(iZzn - 1);
        }
        boolean z2 = this.zzm;
        if (z2 || !this.zzh.get(i3, r3)) {
            this.zzc.zzf(i);
            zzwgVar.zzc(this.zzc, i2);
            this.zzc.zzf(iZze3);
            if (!z2) {
                if (this.zzm && jZzo != -1) {
                    this.zzo = true;
                }
            }
        } else if (this.zzm) {
            this.zzo = true;
        }
        this.zzc.zzh(i);
        return r3;
    }
}
