package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.util.MimeTypes;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class zzvc implements zzut {
    private final zzvu zza;
    private long zze;
    private String zzg;
    private zzqq zzh;
    private zzvb zzi;
    private boolean zzj;
    private long zzk;
    private boolean zzl;
    private final boolean[] zzf = new boolean[3];
    private final zzvi zzb = new zzvi(7, 128);
    private final zzvi zzc = new zzvi(8, 128);
    private final zzvi zzd = new zzvi(6, 128);
    private final zzahd zzm = new zzahd();

    public zzvc(zzvu zzvuVar, boolean z, boolean z2) {
        this.zza = zzvuVar;
    }

    @RequiresNonNull({"sampleReader"})
    private final void zzf(byte[] bArr, int i, int i2) {
        if (!this.zzj) {
            this.zzb.zzd(bArr, i, i2);
            this.zzc.zzd(bArr, i, i2);
        }
        this.zzd.zzd(bArr, i, i2);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zza() {
        this.zze = 0L;
        this.zzl = false;
        zzagv.zze(this.zzf);
        this.zzb.zza();
        this.zzc.zza();
        this.zzd.zza();
        zzvb zzvbVar = this.zzi;
        if (zzvbVar != null) {
            zzvbVar.zzc();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzb(zzpu zzpuVar, zzwf zzwfVar) {
        zzwfVar.zza();
        this.zzg = zzwfVar.zzc();
        zzqq zzqqVarZzbi = zzpuVar.zzbi(zzwfVar.zzb(), 2);
        this.zzh = zzqqVarZzbi;
        this.zzi = new zzvb(zzqqVarZzbi, false, false);
        this.zza.zza(zzpuVar, zzwfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzc(long j, int i) {
        this.zzk = j;
        this.zzl |= (i & 2) != 0;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzd(zzahd zzahdVar) {
        zzafs.zzf(this.zzh);
        int i = zzaht.zza;
        int iZzg = zzahdVar.zzg();
        int iZze = zzahdVar.zze();
        byte[] bArrZzi = zzahdVar.zzi();
        this.zze += (long) zzahdVar.zzd();
        zzqo.zzb(this.zzh, zzahdVar, zzahdVar.zzd());
        while (true) {
            int iZzd = zzagv.zzd(bArrZzi, iZzg, iZze, this.zzf);
            if (iZzd == iZze) {
                zzf(bArrZzi, iZzg, iZze);
                return;
            }
            int i2 = iZzd + 3;
            int i3 = bArrZzi[i2] & Ascii.US;
            int i4 = iZzd - iZzg;
            if (i4 > 0) {
                zzf(bArrZzi, iZzg, iZzd);
            }
            int i5 = iZze - iZzd;
            long j = this.zze - ((long) i5);
            int i6 = i4 < 0 ? -i4 : 0;
            long j2 = this.zzk;
            if (!this.zzj) {
                this.zzb.zze(i6);
                this.zzc.zze(i6);
                if (this.zzj) {
                    if (this.zzb.zzb()) {
                        zzvi zzviVar = this.zzb;
                        this.zzi.zza(zzagv.zzb(zzviVar.zza, 3, zzviVar.zzb));
                        this.zzb.zza();
                    } else if (this.zzc.zzb()) {
                        zzvi zzviVar2 = this.zzc;
                        this.zzi.zzb(zzagv.zzc(zzviVar2.zza, 3, zzviVar2.zzb));
                        this.zzc.zza();
                    }
                } else if (this.zzb.zzb() && this.zzc.zzb()) {
                    ArrayList arrayList = new ArrayList();
                    zzvi zzviVar3 = this.zzb;
                    arrayList.add(Arrays.copyOf(zzviVar3.zza, zzviVar3.zzb));
                    zzvi zzviVar4 = this.zzc;
                    arrayList.add(Arrays.copyOf(zzviVar4.zza, zzviVar4.zzb));
                    zzvi zzviVar5 = this.zzb;
                    zzagu zzaguVarZzb = zzagv.zzb(zzviVar5.zza, 3, zzviVar5.zzb);
                    zzvi zzviVar6 = this.zzc;
                    zzagt zzagtVarZzc = zzagv.zzc(zzviVar6.zza, 3, zzviVar6.zzb);
                    String strZza = zzafu.zza(zzaguVarZzb.zza, zzaguVarZzb.zzb, zzaguVarZzb.zzc);
                    zzqq zzqqVar = this.zzh;
                    zzjp zzjpVar = new zzjp();
                    zzjpVar.zza(this.zzg);
                    zzjpVar.zzj(MimeTypes.VIDEO_H264);
                    zzjpVar.zzh(strZza);
                    zzjpVar.zzo(zzaguVarZzb.zze);
                    zzjpVar.zzp(zzaguVarZzb.zzf);
                    zzjpVar.zzs(zzaguVarZzb.zzg);
                    zzjpVar.zzl(arrayList);
                    zzqqVar.zza(zzjpVar.zzD());
                    this.zzj = true;
                    this.zzi.zza(zzaguVarZzb);
                    this.zzi.zzb(zzagtVarZzc);
                    this.zzb.zza();
                    this.zzc.zza();
                }
            }
            if (this.zzd.zze(i6)) {
                zzvi zzviVar7 = this.zzd;
                this.zzm.zzb(this.zzd.zza, zzagv.zza(zzviVar7.zza, zzviVar7.zzb));
                this.zzm.zzh(4);
                this.zza.zzb(j2, this.zzm);
            }
            if (this.zzi.zze(j, i5, this.zzj, this.zzl)) {
                this.zzl = false;
            }
            long j3 = this.zzk;
            if (!this.zzj) {
                this.zzb.zzc(i3);
                this.zzc.zzc(i3);
            }
            this.zzd.zzc(i3);
            this.zzi.zzd(j, i3, j3);
            iZzg = i2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zze() {
    }
}
