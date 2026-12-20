package com.google.android.gms.internal.ads;

import android.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzuy implements zzut {
    private static final float[] zza = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    private final zzwi zzb;
    private final zzahd zzc;
    private final boolean[] zzd;
    private final zzuw zze;
    private final zzvi zzf;
    private zzux zzg;
    private long zzh;
    private String zzi;
    private zzqq zzj;
    private boolean zzk;
    private long zzl;

    public zzuy() {
        this(null);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zza() {
        zzagv.zze(this.zzd);
        this.zze.zza();
        zzux zzuxVar = this.zzg;
        if (zzuxVar != null) {
            zzuxVar.zza();
        }
        this.zzf.zza();
        this.zzh = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzb(zzpu zzpuVar, zzwf zzwfVar) {
        zzwfVar.zza();
        this.zzi = zzwfVar.zzc();
        zzqq zzqqVarZzbi = zzpuVar.zzbi(zzwfVar.zzb(), 2);
        this.zzj = zzqqVarZzbi;
        this.zzg = new zzux(zzqqVarZzbi);
        this.zzb.zza(zzpuVar, zzwfVar);
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzc(long j, int i) {
        this.zzl = j;
    }

    /* JADX WARN: Code duplicated, block: B:55:0x0182  */
    @Override // com.google.android.gms.internal.ads.zzut
    public final void zzd(zzahd zzahdVar) {
        int i;
        float f;
        float f2;
        zzafs.zzf(this.zzg);
        zzafs.zzf(this.zzj);
        int iZzg = zzahdVar.zzg();
        int iZze = zzahdVar.zze();
        byte[] bArrZzi = zzahdVar.zzi();
        this.zzh += (long) zzahdVar.zzd();
        zzqo.zzb(this.zzj, zzahdVar, zzahdVar.zzd());
        while (true) {
            int iZzd = zzagv.zzd(bArrZzi, iZzg, iZze, this.zzd);
            if (iZzd == iZze) {
                if (!this.zzk) {
                    this.zze.zzc(bArrZzi, iZzg, iZze);
                }
                this.zzg.zzc(bArrZzi, iZzg, iZze);
                this.zzf.zzd(bArrZzi, iZzg, iZze);
                return;
            }
            int i2 = iZzd + 3;
            int i3 = zzahdVar.zzi()[i2] & 255;
            int i4 = iZzd - iZzg;
            if (!this.zzk) {
                if (i4 > 0) {
                    this.zze.zzc(bArrZzi, iZzg, iZzd);
                }
                if (this.zze.zzb(i3, i4 < 0 ? -i4 : 0)) {
                    zzqq zzqqVar = this.zzj;
                    zzuw zzuwVar = this.zze;
                    int i5 = zzuwVar.zzb;
                    String str = this.zzi;
                    if (str == null) {
                        throw null;
                    }
                    byte[] bArrCopyOf = Arrays.copyOf(zzuwVar.zzc, zzuwVar.zza);
                    zzahc zzahcVar = new zzahc(bArrCopyOf, bArrCopyOf.length);
                    zzahcVar.zzk(i5);
                    zzahcVar.zzk(4);
                    zzahcVar.zze();
                    zzahcVar.zzf(8);
                    if (zzahcVar.zzg()) {
                        zzahcVar.zzf(4);
                        zzahcVar.zzf(3);
                    }
                    int iZzh = zzahcVar.zzh(4);
                    if (iZzh == 15) {
                        int iZzh2 = zzahcVar.zzh(8);
                        int iZzh3 = zzahcVar.zzh(8);
                        if (iZzh3 == 0) {
                            Log.w("H263Reader", "Invalid aspect ratio");
                            f2 = 1.0f;
                        } else {
                            f = iZzh2 / iZzh3;
                            f2 = f;
                        }
                    } else if (iZzh < 7) {
                        f = zza[iZzh];
                        f2 = f;
                    } else {
                        Log.w("H263Reader", "Invalid aspect ratio");
                        f2 = 1.0f;
                    }
                    if (zzahcVar.zzg()) {
                        zzahcVar.zzf(2);
                        zzahcVar.zzf(1);
                        if (zzahcVar.zzg()) {
                            zzahcVar.zzf(15);
                            zzahcVar.zze();
                            zzahcVar.zzf(15);
                            zzahcVar.zze();
                            zzahcVar.zzf(15);
                            zzahcVar.zze();
                            zzahcVar.zzf(3);
                            zzahcVar.zzf(11);
                            zzahcVar.zze();
                            zzahcVar.zzf(15);
                            zzahcVar.zze();
                        }
                    }
                    if (zzahcVar.zzh(2) != 0) {
                        Log.w("H263Reader", "Unhandled video object layer shape");
                    }
                    zzahcVar.zze();
                    int iZzh4 = zzahcVar.zzh(16);
                    zzahcVar.zze();
                    if (zzahcVar.zzg()) {
                        if (iZzh4 == 0) {
                            Log.w("H263Reader", "Invalid vop_increment_time_resolution");
                        } else {
                            int i6 = 0;
                            for (int i7 = iZzh4 - 1; i7 > 0; i7 >>= 1) {
                                i6++;
                            }
                            zzahcVar.zzf(i6);
                        }
                    }
                    zzahcVar.zze();
                    int iZzh5 = zzahcVar.zzh(13);
                    zzahcVar.zze();
                    int iZzh6 = zzahcVar.zzh(13);
                    zzahcVar.zze();
                    zzahcVar.zze();
                    zzjp zzjpVar = new zzjp();
                    zzjpVar.zza(str);
                    zzjpVar.zzj(MimeTypes.VIDEO_MP4V);
                    zzjpVar.zzo(iZzh5);
                    zzjpVar.zzp(iZzh6);
                    zzjpVar.zzs(f2);
                    zzjpVar.zzl(Collections.singletonList(bArrCopyOf));
                    zzqqVar.zza(zzjpVar.zzD());
                    this.zzk = true;
                }
            }
            this.zzg.zzc(bArrZzi, iZzg, iZzd);
            zzvi zzviVar = this.zzf;
            if (i4 > 0) {
                zzviVar.zzd(bArrZzi, iZzg, iZzd);
                i = 0;
            } else {
                i = -i4;
            }
            if (this.zzf.zze(i)) {
                zzvi zzviVar2 = this.zzf;
                int iZza = zzagv.zza(zzviVar2.zza, zzviVar2.zzb);
                zzahd zzahdVar2 = this.zzc;
                int i8 = zzaht.zza;
                zzahdVar2.zzb(this.zzf.zza, iZza);
                this.zzb.zzb(this.zzl, this.zzc);
            }
            if (i3 == 178) {
                if (zzahdVar.zzi()[iZzd + 2] == 1) {
                    this.zzf.zzc(178);
                }
                i3 = 178;
            }
            int i9 = iZze - iZzd;
            this.zzg.zzd(this.zzh - ((long) i9), i9, this.zzk);
            this.zzg.zzb(i3, this.zzl);
            iZzg = i2;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzut
    public final void zze() {
    }

    zzuy(zzwi zzwiVar) {
        this.zzb = zzwiVar;
        this.zzd = new boolean[4];
        this.zze = new zzuw(128);
        this.zzf = new zzvi(178, 128);
        this.zzc = new zzahd();
    }
}
