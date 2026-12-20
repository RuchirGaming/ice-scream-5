package com.google.android.gms.internal.ads;

import android.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Collections;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class zzve implements zzut {
    private final zzvu zza;
    private String zzb;
    private zzqq zzc;
    private zzvd zzd;
    private boolean zze;
    private long zzl;
    private long zzm;
    private final boolean[] zzf = new boolean[3];
    private final zzvi zzg = new zzvi(32, 128);
    private final zzvi zzh = new zzvi(33, 128);
    private final zzvi zzi = new zzvi(34, 128);
    private final zzvi zzj = new zzvi(39, 128);
    private final zzvi zzk = new zzvi(40, 128);
    private final zzahd zzn = new zzahd();

    public zzve(zzvu zzvuVar) {
        this.zza = zzvuVar;
    }

    @RequiresNonNull({"sampleReader"})
    private final void zzf(byte[] bArr, int i, int i2) {
        this.zzd.zzc(bArr, i, i2);
        if (!this.zze) {
            this.zzg.zzd(bArr, i, i2);
            this.zzh.zzd(bArr, i, i2);
            this.zzi.zzd(bArr, i, i2);
        }
        this.zzj.zzd(bArr, i, i2);
        this.zzk.zzd(bArr, i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zza() {
        this.zzl = 0L;
        zzagv.zze(this.zzf);
        this.zzg.zza();
        this.zzh.zza();
        this.zzi.zza();
        this.zzj.zza();
        this.zzk.zza();
        zzvd zzvdVar = this.zzd;
        if (zzvdVar != null) {
            zzvdVar.zza();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzb(zzpu zzpuVar, zzwf zzwfVar) {
        zzwfVar.zza();
        this.zzb = zzwfVar.zzc();
        zzqq zzqqVarZzbi = zzpuVar.zzbi(zzwfVar.zzb(), 2);
        this.zzc = zzqqVarZzbi;
        this.zzd = new zzvd(zzqqVarZzbi);
        this.zza.zza(zzpuVar, zzwfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzc(long j, int i) {
        this.zzm = j;
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0315  */
    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzd(zzahd zzahdVar) {
        long j;
        int i;
        int i2;
        zzafs.zzf(this.zzc);
        int i3 = zzaht.zza;
        while (zzahdVar.zzd() > 0) {
            int iZzg = zzahdVar.zzg();
            int iZze = zzahdVar.zze();
            byte[] bArrZzi = zzahdVar.zzi();
            this.zzl += (long) zzahdVar.zzd();
            zzqo.zzb(this.zzc, zzahdVar, zzahdVar.zzd());
            while (iZzg < iZze) {
                int iZzd = zzagv.zzd(bArrZzi, iZzg, iZze, this.zzf);
                if (iZzd == iZze) {
                    zzf(bArrZzi, iZzg, iZze);
                    return;
                }
                int i4 = iZzd + 3;
                int i5 = (bArrZzi[i4] & 126) >> 1;
                int i6 = iZzd - iZzg;
                if (i6 > 0) {
                    zzf(bArrZzi, iZzg, iZzd);
                }
                int i7 = iZze - iZzd;
                long j2 = this.zzl - ((long) i7);
                int i8 = i6 < 0 ? -i6 : 0;
                long j3 = this.zzm;
                this.zzd.zzd(j2, i7, this.zze);
                if (this.zze) {
                    j = j2;
                } else {
                    this.zzg.zze(i8);
                    this.zzh.zze(i8);
                    this.zzi.zze(i8);
                    if (this.zzg.zzb() && this.zzh.zzb() && this.zzi.zzb()) {
                        zzqq zzqqVar = this.zzc;
                        String str = this.zzb;
                        zzvi zzviVar = this.zzg;
                        zzvi zzviVar2 = this.zzh;
                        zzvi zzviVar3 = this.zzi;
                        int i9 = zzviVar.zzb;
                        byte[] bArr = new byte[zzviVar2.zzb + i9 + zzviVar3.zzb];
                        System.arraycopy(zzviVar.zza, 0, bArr, 0, i9);
                        System.arraycopy(zzviVar2.zza, 0, bArr, zzviVar.zzb, zzviVar2.zzb);
                        System.arraycopy(zzviVar3.zza, 0, bArr, zzviVar.zzb + zzviVar2.zzb, zzviVar3.zzb);
                        zzahe zzaheVar = new zzahe(zzviVar2.zza, 0, zzviVar2.zzb);
                        zzaheVar.zzc(44);
                        int iZze2 = zzaheVar.zze(3);
                        zzaheVar.zzb();
                        zzaheVar.zzc(88);
                        zzaheVar.zzc(8);
                        int i10 = 0;
                        for (int i11 = 0; i11 < iZze2; i11++) {
                            if (zzaheVar.zzd()) {
                                i10 += 89;
                            }
                            if (zzaheVar.zzd()) {
                                i10 += 8;
                            }
                        }
                        zzaheVar.zzc(i10);
                        if (iZze2 > 0) {
                            int i12 = 8 - iZze2;
                            zzaheVar.zzc(i12 + i12);
                        }
                        zzaheVar.zzf();
                        int iZzf = zzaheVar.zzf();
                        if (iZzf == 3) {
                            zzaheVar.zzb();
                            iZzf = 3;
                        }
                        int iZzf2 = zzaheVar.zzf();
                        int iZzf3 = zzaheVar.zzf();
                        if (zzaheVar.zzd()) {
                            int iZzf4 = zzaheVar.zzf();
                            int iZzf5 = zzaheVar.zzf();
                            int iZzf6 = zzaheVar.zzf();
                            int iZzf7 = zzaheVar.zzf();
                            if (iZzf == 1) {
                                i2 = 2;
                            } else if (iZzf == 2) {
                                iZzf = 2;
                                i2 = 2;
                            } else {
                                i2 = 1;
                            }
                            iZzf2 -= i2 * (iZzf4 + iZzf5);
                            iZzf3 -= (iZzf == 1 ? 2 : 1) * (iZzf6 + iZzf7);
                        }
                        zzaheVar.zzf();
                        zzaheVar.zzf();
                        int iZzf8 = zzaheVar.zzf();
                        for (int i13 = true != zzaheVar.zzd() ? iZze2 : 0; i13 <= iZze2; i13++) {
                            zzaheVar.zzf();
                            zzaheVar.zzf();
                            zzaheVar.zzf();
                        }
                        zzaheVar.zzf();
                        zzaheVar.zzf();
                        zzaheVar.zzf();
                        zzaheVar.zzf();
                        zzaheVar.zzf();
                        zzaheVar.zzf();
                        if (zzaheVar.zzd() && zzaheVar.zzd()) {
                            int i14 = 0;
                            for (int i15 = 4; i14 < i15; i15 = 4) {
                                int i16 = 0;
                                while (i16 < 6) {
                                    if (zzaheVar.zzd()) {
                                        int iMin = Math.min(64, 1 << ((i14 + i14) + 4));
                                        if (i14 > 1) {
                                            zzaheVar.zzg();
                                        }
                                        for (int i17 = 0; i17 < iMin; i17++) {
                                            zzaheVar.zzg();
                                        }
                                    } else {
                                        zzaheVar.zzf();
                                    }
                                    i16 += i14 == 3 ? 3 : 1;
                                    j2 = j2;
                                }
                                i14++;
                            }
                        }
                        j = j2;
                        zzaheVar.zzc(2);
                        if (zzaheVar.zzd()) {
                            zzaheVar.zzc(8);
                            zzaheVar.zzf();
                            zzaheVar.zzf();
                            zzaheVar.zzb();
                        }
                        int i18 = 0;
                        boolean zZzd = false;
                        int i19 = 0;
                        for (int iZzf9 = zzaheVar.zzf(); i18 < iZzf9; iZzf9 = iZzf9) {
                            if (i18 != 0) {
                                zZzd = zzaheVar.zzd();
                            }
                            if (zZzd) {
                                zzaheVar.zzb();
                                zzaheVar.zzf();
                                for (int i20 = 0; i20 <= i19; i20++) {
                                    if (zzaheVar.zzd()) {
                                        zzaheVar.zzb();
                                    }
                                }
                            } else {
                                int iZzf10 = zzaheVar.zzf();
                                int iZzf11 = zzaheVar.zzf();
                                int i21 = iZzf10 + iZzf11;
                                for (int i22 = 0; i22 < iZzf10; i22++) {
                                    zzaheVar.zzf();
                                    zzaheVar.zzb();
                                }
                                for (int i23 = 0; i23 < iZzf11; i23++) {
                                    zzaheVar.zzf();
                                    zzaheVar.zzb();
                                }
                                i19 = i21;
                            }
                            i18++;
                        }
                        if (zzaheVar.zzd()) {
                            for (int i24 = 0; i24 < zzaheVar.zzf(); i24++) {
                                zzaheVar.zzc(iZzf8 + 5);
                            }
                        }
                        zzaheVar.zzc(2);
                        float f = 1.0f;
                        if (zzaheVar.zzd()) {
                            if (zzaheVar.zzd()) {
                                int iZze3 = zzaheVar.zze(8);
                                if (iZze3 == 255) {
                                    int iZze4 = zzaheVar.zze(16);
                                    int iZze5 = zzaheVar.zze(16);
                                    if (iZze4 != 0 && iZze5 != 0) {
                                        f = iZze4 / iZze5;
                                    }
                                } else if (iZze3 < 17) {
                                    f = zzagv.zzb[iZze3];
                                } else {
                                    StringBuilder sb = new StringBuilder(46);
                                    sb.append("Unexpected aspect_ratio_idc value: ");
                                    sb.append(iZze3);
                                    Log.w("H265Reader", sb.toString());
                                }
                            }
                            if (zzaheVar.zzd()) {
                                zzaheVar.zzb();
                            }
                            if (zzaheVar.zzd()) {
                                zzaheVar.zzc(4);
                                if (zzaheVar.zzd()) {
                                    zzaheVar.zzc(24);
                                }
                            }
                            if (zzaheVar.zzd()) {
                                zzaheVar.zzf();
                                zzaheVar.zzf();
                            }
                            zzaheVar.zzb();
                            if (zzaheVar.zzd()) {
                                iZzf3 += iZzf3;
                            }
                        }
                        zzaheVar.zza(zzviVar2.zza, 0, zzviVar2.zzb);
                        zzaheVar.zzc(24);
                        String strZzb = zzafu.zzb(zzaheVar);
                        zzjp zzjpVar = new zzjp();
                        zzjpVar.zza(str);
                        zzjpVar.zzj(MimeTypes.VIDEO_H265);
                        zzjpVar.zzh(strZzb);
                        zzjpVar.zzo(iZzf2);
                        zzjpVar.zzp(iZzf3);
                        zzjpVar.zzs(f);
                        zzjpVar.zzl(Collections.singletonList(bArr));
                        zzqqVar.zza(zzjpVar.zzD());
                        this.zze = true;
                    } else {
                        j = j2;
                    }
                }
                if (this.zzj.zze(i8)) {
                    zzvi zzviVar4 = this.zzj;
                    this.zzn.zzb(this.zzj.zza, zzagv.zza(zzviVar4.zza, zzviVar4.zzb));
                    this.zzn.zzk(5);
                    this.zza.zzb(j3, this.zzn);
                }
                if (this.zzk.zze(i8)) {
                    zzvi zzviVar5 = this.zzk;
                    this.zzn.zzb(this.zzk.zza, zzagv.zza(zzviVar5.zza, zzviVar5.zzb));
                    this.zzn.zzk(5);
                    this.zza.zzb(j3, this.zzn);
                }
                this.zzd.zzb(j, i7, i5, this.zzm, this.zze);
                if (this.zze) {
                    i = i5;
                } else {
                    i = i5;
                    this.zzg.zzc(i);
                    this.zzh.zzc(i);
                    this.zzi.zzc(i);
                }
                this.zzj.zzc(i);
                this.zzk.zzc(i);
                iZzg = i4;
                iZze = iZze;
                bArrZzi = bArrZzi;
            }
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zze() {
    }
}
