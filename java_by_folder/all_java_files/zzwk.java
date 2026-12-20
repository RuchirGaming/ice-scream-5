package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import com.ironsource.mediationsdk.logger.IronSourceError;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
final class zzwk implements zzwl {
    private static final int[] zza = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    private static final int[] zzb = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, TsExtractor.TS_STREAM_TYPE_HDMV_DTS, 143, 157, 173, 190, 209, 230, 253, 279, StatusLine.HTTP_TEMP_REDIRECT, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, IronSourceError.ERROR_DO_RV_LOAD_MISSING_ACTIVITY, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    private final zzpu zzc;
    private final zzqq zzd;
    private final zzwo zze;
    private final int zzf;
    private final byte[] zzg;
    private final zzahd zzh;
    private final int zzi;
    private final zzjq zzj;
    private int zzk;
    private long zzl;
    private int zzm;
    private long zzn;

    public zzwk(zzpu zzpuVar, zzqq zzqqVar, zzwo zzwoVar) throws zzkr {
        this.zzc = zzpuVar;
        this.zzd = zzqqVar;
        this.zze = zzwoVar;
        this.zzi = Math.max(1, zzwoVar.zzc / 10);
        zzahd zzahdVar = new zzahd(zzwoVar.zzf);
        zzahdVar.zzp();
        int iZzp = zzahdVar.zzp();
        this.zzf = iZzp;
        int i = zzwoVar.zzb;
        int i2 = (((zzwoVar.zzd - (i * 4)) * 8) / (zzwoVar.zze * i)) + 1;
        if (iZzp != i2) {
            StringBuilder sb = new StringBuilder(56);
            sb.append("Expected frames per block: ");
            sb.append(i2);
            sb.append("; got: ");
            sb.append(iZzp);
            throw new zzkr(sb.toString());
        }
        int iZzx = zzaht.zzx(this.zzi, iZzp);
        this.zzg = new byte[zzwoVar.zzd * iZzx];
        int i3 = this.zzf;
        this.zzh = new zzahd(iZzx * (i3 + i3) * i);
        int i4 = ((zzwoVar.zzc * zzwoVar.zzd) * 8) / this.zzf;
        zzjp zzjpVar = new zzjp();
        zzjpVar.zzj(MimeTypes.AUDIO_RAW);
        zzjpVar.zzf(i4);
        zzjpVar.zzg(i4);
        int i5 = this.zzi;
        zzjpVar.zzk((i5 + i5) * i);
        zzjpVar.zzw(zzwoVar.zzb);
        zzjpVar.zzx(zzwoVar.zzc);
        zzjpVar.zzy(2);
        this.zzj = zzjpVar.zzD();
    }

    private final void zzd(int i) {
        long j = this.zzl;
        long jZzG = zzaht.zzG(this.zzn, 1000000L, this.zze.zzc);
        int iZzf = zzf(i);
        this.zzd.zzd(j + jZzG, 1, iZzf, this.zzm - iZzf, null);
        this.zzn += (long) i;
        this.zzm -= iZzf;
    }

    private final int zze(int i) {
        int i2 = this.zze.zzb;
        return i / (i2 + i2);
    }

    private final int zzf(int i) {
        return (i + i) * this.zze.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzwl
    public final void zza(long j) {
        this.zzk = 0;
        this.zzl = j;
        this.zzm = 0;
        this.zzn = 0L;
    }

    @Override // com.google.android.gms.internal.ads.zzwl
    public final void zzb(int i, long j) {
        this.zzc.zzbk(new zzwr(this.zze, this.zzf, i, j));
        this.zzd.zza(this.zzj);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x003e A[LOOP:0: B:6:0x0022->B:12:0x003e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:41:0x0044 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x001f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Code duplicated, block: B:9:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003b -> B:4:0x001f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.google.android.gms.internal.ads.zzwl
    public final boolean zzc(com.google.android.gms.internal.ads.zzps r20, long r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzwk.zzc(com.google.android.gms.internal.ads.zzps, long):boolean");
    }
}
