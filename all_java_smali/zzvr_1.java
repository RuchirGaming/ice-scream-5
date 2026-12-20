package com.google.android.gms.internal.ads;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.SparseArray;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzvr implements zzpr {
    public static final zzpx zza = zzvp.zza;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private long zzi;
    private zzvn zzj;
    private zzpu zzk;
    private boolean zzl;
    private final zzahq zzb = new zzahq(0);
    private final zzahd zzd = new zzahd(4096);
    private final SparseArray<zzvq> zzc = new SparseArray<>();
    private final zzvo zze = new zzvo();

    @Override // com.google.android.gms.internal.ads.zzpr
    public final boolean zzd(zzps zzpsVar) throws IOException {
        byte[] bArr = new byte[14];
        zzpo zzpoVar = (zzpo) zzpsVar;
        zzpoVar.zzh(bArr, 0, 14, false);
        if ((((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) != 442 || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        zzpoVar.zzj(bArr[13] & 7, false);
        zzpoVar.zzh(bArr, 0, 3, false);
        return ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255)) == 1;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zze(zzpu zzpuVar) {
        this.zzk = zzpuVar;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0151  */
    @Override // com.google.android.gms.internal.ads.zzpr
    public final int zzf(zzps zzpsVar, zzqj zzqjVar) throws IOException {
        zzut zzuvVar;
        zzafs.zzf(this.zzk);
        long jZzo = zzpsVar.zzo();
        if (jZzo != -1 && !this.zze.zza()) {
            return this.zze.zzc(zzpsVar, zzqjVar);
        }
        if (!this.zzl) {
            this.zzl = true;
            if (this.zze.zzd() != C.TIME_UNSET) {
                zzvn zzvnVar = new zzvn(this.zze.zzb(), this.zze.zzd(), jZzo);
                this.zzj = zzvnVar;
                this.zzk.zzbk(zzvnVar.zza());
            } else {
                this.zzk.zzbk(new zzql(this.zze.zzd(), 0L));
            }
        }
        zzvn zzvnVar2 = this.zzj;
        if (zzvnVar2 != null && zzvnVar2.zzc()) {
            return this.zzj.zzd(zzpsVar, zzqjVar);
        }
        zzpsVar.zzl();
        long jZzm = jZzo != -1 ? jZzo - zzpsVar.zzm() : -1L;
        if ((jZzm != -1 && jZzm < 4) || !zzpsVar.zzh(this.zzd.zzi(), 0, 4, true)) {
            return -1;
        }
        this.zzd.zzh(0);
        int iZzv = this.zzd.zzv();
        if (iZzv == 441) {
            return -1;
        }
        if (iZzv == 442) {
            zzpo zzpoVar = (zzpo) zzpsVar;
            zzpoVar.zzh(this.zzd.zzi(), 0, 10, false);
            this.zzd.zzh(9);
            zzpoVar.zze((this.zzd.zzn() & 7) + 14, false);
            return 0;
        }
        if (iZzv == 443) {
            zzpo zzpoVar2 = (zzpo) zzpsVar;
            zzpoVar2.zzh(this.zzd.zzi(), 0, 2, false);
            this.zzd.zzh(0);
            zzpoVar2.zze(this.zzd.zzo() + 6, false);
            return 0;
        }
        if ((iZzv >> 8) != 1) {
            ((zzpo) zzpsVar).zze(1, false);
            return 0;
        }
        int i = iZzv & 255;
        zzvq zzvqVar = this.zzc.get(i);
        if (!this.zzf) {
            if (zzvqVar == null) {
                zzut zzutVar = null;
                if (i == 189) {
                    zzuvVar = new zzuj(null);
                    this.zzg = true;
                    this.zzi = zzpsVar.zzn();
                } else if ((i & 224) == 192) {
                    zzuvVar = new zzvh(null);
                    this.zzg = true;
                    this.zzi = zzpsVar.zzn();
                } else if ((i & PsExtractor.VIDEO_STREAM_MASK) == 224) {
                    zzuvVar = new zzuv(null);
                    this.zzh = true;
                    this.zzi = zzpsVar.zzn();
                } else if (zzutVar != null) {
                    zzutVar.zzb(this.zzk, new zzwf(Integer.MIN_VALUE, i, 256));
                    zzvqVar = new zzvq(zzutVar, this.zzb);
                    this.zzc.put(i, zzvqVar);
                }
                zzutVar = zzuvVar;
                if (zzutVar != null) {
                    zzutVar.zzb(this.zzk, new zzwf(Integer.MIN_VALUE, i, 256));
                    zzvqVar = new zzvq(zzutVar, this.zzb);
                    this.zzc.put(i, zzvqVar);
                }
            }
            boolean z = this.zzg;
            long j = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            if (z && this.zzh) {
                j = this.zzi + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            }
            if (zzpsVar.zzn() > j) {
                this.zzf = true;
                this.zzk.zzbj();
            }
        }
        zzpo zzpoVar3 = (zzpo) zzpsVar;
        zzpoVar3.zzh(this.zzd.zzi(), 0, 2, false);
        this.zzd.zzh(0);
        int iZzo = this.zzd.zzo() + 6;
        if (zzvqVar == null) {
            zzpoVar3.zze(iZzo, false);
        } else {
            this.zzd.zza(iZzo);
            zzpoVar3.zzb(this.zzd.zzi(), 0, iZzo, false);
            this.zzd.zzh(6);
            zzvqVar.zzb(this.zzd);
            zzahd zzahdVar = this.zzd;
            zzahdVar.zzf(zzahdVar.zzj());
        }
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zzg(long j, long j2) {
        if (this.zzb.zzc() == C.TIME_UNSET || (this.zzb.zza() != 0 && this.zzb.zza() != j2)) {
            this.zzb.zzd(j2);
        }
        zzvn zzvnVar = this.zzj;
        if (zzvnVar != null) {
            zzvnVar.zzb(j2);
        }
        for (int i = 0; i < this.zzc.size(); i++) {
            this.zzc.valueAt(i).zza();
        }
    }
}
