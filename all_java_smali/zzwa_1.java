package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzwa implements zzvs {
    final /* synthetic */ zzwb zza;
    private final zzahc zzb = new zzahc(new byte[5], 5);
    private final SparseArray<zzwg> zzc = new SparseArray<>();
    private final SparseIntArray zzd = new SparseIntArray();
    private final int zze;

    public zzwa(zzwb zzwbVar, int i) {
        this.zza = zzwbVar;
        this.zze = i;
    }

    @Override // com.google.android.gms.internal.ads.zzvs
    public final void zza(zzahq zzahqVar, zzpu zzpuVar, zzwf zzwfVar) {
    }

    /* JADX WARN: Code duplicated, block: B:26:0x00df  */
    @Override // com.google.android.gms.internal.ads.zzvs
    public final void zzb(zzahd zzahdVar) {
        zzahq zzahqVar;
        int i;
        if (zzahdVar.zzn() != 2) {
            return;
        }
        zzahq zzahqVar2 = (zzahq) this.zza.zzb.get(0);
        if ((zzahdVar.zzn() & 128) == 0) {
            return;
        }
        zzahdVar.zzk(1);
        int iZzo = zzahdVar.zzo();
        int i2 = 3;
        zzahdVar.zzk(3);
        zzahdVar.zzl(this.zzb, 2);
        this.zzb.zzf(3);
        int i3 = 13;
        this.zza.zzq = this.zzb.zzh(13);
        zzahdVar.zzl(this.zzb, 2);
        int i4 = 4;
        this.zzb.zzf(4);
        int i5 = 12;
        zzahdVar.zzk(this.zzb.zzh(12));
        this.zzc.clear();
        this.zzd.clear();
        int iZzd = zzahdVar.zzd();
        while (iZzd > 0) {
            int i6 = 5;
            zzahdVar.zzl(this.zzb, 5);
            int iZzh = this.zzb.zzh(8);
            this.zzb.zzf(i2);
            int iZzh2 = this.zzb.zzh(i3);
            this.zzb.zzf(i4);
            int iZzh3 = this.zzb.zzh(i5);
            int iZzg = zzahdVar.zzg();
            int i7 = iZzg + iZzh3;
            String strTrim = null;
            ArrayList arrayList = null;
            int i8 = -1;
            while (zzahdVar.zzg() < i7) {
                int iZzn = zzahdVar.zzn();
                int iZzg2 = zzahdVar.zzg() + zzahdVar.zzn();
                if (iZzg2 > i7) {
                    break;
                }
                if (iZzn == i6) {
                    long jZzt = zzahdVar.zzt();
                    if (jZzt == 1094921523) {
                        i8 = TsExtractor.TS_STREAM_TYPE_AC3;
                    } else if (jZzt == 1161904947) {
                        i8 = TsExtractor.TS_STREAM_TYPE_E_AC3;
                    } else if (jZzt == 1094921524) {
                        i8 = TsExtractor.TS_STREAM_TYPE_AC4;
                    } else if (jZzt == 1212503619) {
                        i8 = 36;
                    }
                } else if (iZzn == 106) {
                    zzahqVar2 = zzahqVar2;
                    i8 = TsExtractor.TS_STREAM_TYPE_AC3;
                } else if (iZzn == 122) {
                    zzahqVar2 = zzahqVar2;
                    i8 = TsExtractor.TS_STREAM_TYPE_E_AC3;
                } else if (iZzn == 127) {
                    if (zzahdVar.zzn() == 21) {
                        i8 = TsExtractor.TS_STREAM_TYPE_AC4;
                    }
                } else if (iZzn == 123) {
                    zzahqVar2 = zzahqVar2;
                    i8 = TsExtractor.TS_STREAM_TYPE_DTS;
                } else if (iZzn == 10) {
                    strTrim = zzahdVar.zzE(3, zzfeg.zzc).trim();
                } else {
                    int i9 = 3;
                    if (iZzn == 89) {
                        ArrayList arrayList2 = new ArrayList();
                        while (zzahdVar.zzg() < iZzg2) {
                            String strTrim2 = zzahdVar.zzE(i9, zzfeg.zzc).trim();
                            int iZzn2 = zzahdVar.zzn();
                            zzahq zzahqVar3 = zzahqVar2;
                            byte[] bArr = new byte[4];
                            zzahdVar.zzm(bArr, 0, 4);
                            arrayList2.add(new zzwc(strTrim2, iZzn2, bArr));
                            zzahqVar2 = zzahqVar3;
                            iZzo = iZzo;
                            i9 = 3;
                        }
                        zzahqVar2 = zzahqVar2;
                        iZzo = iZzo;
                        arrayList = arrayList2;
                        i8 = 89;
                    } else {
                        zzahqVar2 = zzahqVar2;
                        iZzo = iZzo;
                        if (iZzn == 111) {
                            i8 = 257;
                        }
                    }
                }
                zzahdVar.zzk(iZzg2 - zzahdVar.zzg());
                zzahqVar2 = zzahqVar2;
                iZzo = iZzo;
                i6 = 5;
            }
            zzahq zzahqVar4 = zzahqVar2;
            int i10 = iZzo;
            zzahdVar.zzh(i7);
            zzwd zzwdVar = new zzwd(i8, strTrim, arrayList, Arrays.copyOfRange(zzahdVar.zzi(), iZzg, i7));
            if (iZzh == 6 || iZzh == 5) {
                iZzh = zzwdVar.zza;
            }
            iZzd -= iZzh3 + 5;
            if (!this.zza.zzg.get(iZzh2)) {
                zzwg zzwgVarZza = this.zza.zze.zza(iZzh, zzwdVar);
                this.zzd.put(iZzh2, iZzh2);
                this.zzc.put(iZzh2, zzwgVarZza);
            }
            zzahqVar2 = zzahqVar4;
            iZzo = i10;
            i2 = 3;
            i4 = 4;
            i5 = 12;
            i3 = 13;
        }
        zzahq zzahqVar5 = zzahqVar2;
        int i11 = iZzo;
        int size = this.zzd.size();
        int i12 = 0;
        while (i12 < size) {
            int iKeyAt = this.zzd.keyAt(i12);
            int iValueAt = this.zzd.valueAt(i12);
            this.zza.zzg.put(iKeyAt, true);
            this.zza.zzh.put(iValueAt, true);
            zzwg zzwgVarValueAt = this.zzc.valueAt(i12);
            if (zzwgVarValueAt != null) {
                zzpu zzpuVar = this.zza.zzk;
                i = i11;
                zzwf zzwfVar = new zzwf(i, iKeyAt, 8192);
                zzahqVar = zzahqVar5;
                zzwgVarValueAt.zza(zzahqVar, zzpuVar, zzwfVar);
                this.zza.zzf.put(iValueAt, zzwgVarValueAt);
            } else {
                zzahqVar = zzahqVar5;
                i = i11;
            }
            i12++;
            zzahqVar5 = zzahqVar;
            i11 = i;
        }
        this.zza.zzf.remove(this.zze);
        zzwb.zzn(this.zza, 0);
        if (this.zza.zzl == 0) {
            this.zza.zzk.zzbj();
            zzwb.zzo(this.zza, true);
        }
    }
}
