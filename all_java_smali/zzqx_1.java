package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
public final class zzqx implements zzpr {
    public static final zzpx zza = zzqw.zza;
    private static final int[] zzb = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    private static final int[] zzc = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    private static final byte[] zzd = zzaht.zzr("#!AMR\n");
    private static final byte[] zze = zzaht.zzr("#!AMR-WB\n");
    private static final int zzf = zzc[8];
    private final byte[] zzg;
    private boolean zzh;
    private long zzi;
    private int zzj;
    private int zzk;
    private boolean zzl;
    private int zzm;
    private int zzn;
    private zzpu zzo;
    private zzqq zzp;
    private zzqm zzq;
    private boolean zzr;

    public zzqx() {
        this(0);
    }

    public zzqx(int i) {
        this.zzg = new byte[1];
        this.zzm = -1;
    }

    private final boolean zza(zzps zzpsVar) throws IOException {
        if (zzb(zzpsVar, zzd)) {
            this.zzh = false;
            ((zzpo) zzpsVar).zze(zzd.length, false);
            return true;
        }
        if (!zzb(zzpsVar, zze)) {
            return false;
        }
        this.zzh = true;
        ((zzpo) zzpsVar).zze(zze.length, false);
        return true;
    }

    private static boolean zzb(zzps zzpsVar, byte[] bArr) throws IOException {
        zzpsVar.zzl();
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        ((zzpo) zzpsVar).zzh(bArr2, 0, length, false);
        return Arrays.equals(bArr2, bArr);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX WARN: Code duplicated, block: B:30:0x005c  */
    @RequiresNonNull({"trackOutput"})
    private final int zzc(zzps zzpsVar) throws IOException {
        int i = this.zzk;
        if (i == 0) {
            try {
                zzpsVar.zzl();
                ((zzpo) zzpsVar).zzh(this.zzg, 0, 1, false);
                byte b = this.zzg[0];
                if ((b & 131) > 0) {
                    StringBuilder sb = new StringBuilder(42);
                    sb.append("Invalid padding bits for frame header ");
                    sb.append((int) b);
                    throw new zzkr(sb.toString());
                }
                int i2 = (b >> 3) & 15;
                boolean z = this.zzh;
                if (!z) {
                    if (!z) {
                        if (i2 >= 12 && i2 <= 14) {
                        }
                    }
                    String str = true != z ? "NB" : "WB";
                    StringBuilder sb2 = new StringBuilder(str.length() + 35);
                    sb2.append("Illegal AMR ");
                    sb2.append(str);
                    sb2.append(" frame type ");
                    sb2.append(i2);
                    throw new zzkr(sb2.toString());
                }
                if (i2 >= 10 && i2 <= 13) {
                    if (!z) {
                        if (i2 >= 12) {
                        }
                    }
                    if (true != z) {
                    }
                    StringBuilder sb3 = new StringBuilder(str.length() + 35);
                    sb3.append("Illegal AMR ");
                    sb3.append(str);
                    sb3.append(" frame type ");
                    sb3.append(i2);
                    throw new zzkr(sb3.toString());
                }
                i = z ? zzc[i2] : zzb[i2];
                this.zzj = i;
                this.zzk = i;
                int i3 = this.zzm;
                if (i3 == -1) {
                    this.zzm = i;
                    i3 = i;
                }
                if (i3 == i) {
                    this.zzn++;
                }
            } catch (EOFException unused) {
                return -1;
            }
        }
        int iZza = zzqo.zza(this.zzp, zzpsVar, i, true);
        if (iZza == -1) {
            return -1;
        }
        int i4 = this.zzk - iZza;
        this.zzk = i4;
        if (i4 > 0) {
            return 0;
        }
        this.zzp.zzd(this.zzi, 1, this.zzj, 0, null);
        this.zzi += SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US;
        return 0;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final boolean zzd(zzps zzpsVar) throws IOException {
        return zza(zzpsVar);
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zze(zzpu zzpuVar) {
        this.zzo = zzpuVar;
        this.zzp = zzpuVar.zzbi(0, 1);
        zzpuVar.zzbj();
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final int zzf(zzps zzpsVar, zzqj zzqjVar) throws IOException {
        zzafs.zzf(this.zzp);
        int i = zzaht.zza;
        if (zzpsVar.zzn() == 0 && !zza(zzpsVar)) {
            throw new zzkr("Could not find AMR header.");
        }
        if (!this.zzr) {
            this.zzr = true;
            boolean z = this.zzh;
            String str = true != z ? MimeTypes.AUDIO_AMR_NB : MimeTypes.AUDIO_AMR_WB;
            int i2 = true != z ? 8000 : AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND;
            zzqq zzqqVar = this.zzp;
            zzjp zzjpVar = new zzjp();
            zzjpVar.zzj(str);
            zzjpVar.zzk(zzf);
            zzjpVar.zzw(1);
            zzjpVar.zzx(i2);
            zzqqVar.zza(zzjpVar.zzD());
        }
        int iZzc = zzc(zzpsVar);
        if (!this.zzl) {
            zzql zzqlVar = new zzql(C.TIME_UNSET, 0L);
            this.zzq = zzqlVar;
            this.zzo.zzbk(zzqlVar);
            this.zzl = true;
        }
        return iZzc;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zzg(long j, long j2) {
        this.zzi = 0L;
        this.zzj = 0;
        this.zzk = 0;
    }
}
