package com.google.android.gms.internal.ads;

import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzwn implements zzpr {
    public static final zzpx zza = zzwj.zza;
    private zzpu zzb;
    private zzqq zzc;
    private zzwl zzd;
    private int zze = -1;
    private long zzf = -1;

    @Override // com.google.android.gms.internal.ads.zzpr
    public final boolean zzd(zzps zzpsVar) throws IOException {
        return zzwq.zza(zzpsVar) != null;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zze(zzpu zzpuVar) {
        this.zzb = zzpuVar;
        this.zzc = zzpuVar.zzbi(0, 1);
        zzpuVar.zzbj();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0061  */
    @Override // com.google.android.gms.internal.ads.zzpr
    public final int zzf(zzps zzpsVar, zzqj zzqjVar) throws IOException {
        int iZzN;
        zzafs.zzf(this.zzc);
        int i = zzaht.zza;
        if (this.zzd == null) {
            zzwo zzwoVarZza = zzwq.zza(zzpsVar);
            if (zzwoVarZza == null) {
                throw new zzkr("Unsupported or unrecognized wav header.");
            }
            int i2 = zzwoVarZza.zza;
            if (i2 == 17) {
                this.zzd = new zzwk(this.zzb, this.zzc, zzwoVarZza);
            } else if (i2 == 6) {
                this.zzd = new zzwm(this.zzb, this.zzc, zzwoVarZza, MimeTypes.AUDIO_ALAW, -1);
            } else if (i2 == 7) {
                this.zzd = new zzwm(this.zzb, this.zzc, zzwoVarZza, MimeTypes.AUDIO_MLAW, -1);
            } else {
                int i3 = zzwoVarZza.zze;
                if (i2 == 1) {
                    iZzN = zzaht.zzN(i3);
                } else {
                    if (i2 != 3) {
                        if (i2 == 65534) {
                            iZzN = zzaht.zzN(i3);
                        }
                    } else if (i3 == 32) {
                        iZzN = 4;
                    }
                    iZzN = 0;
                }
                if (iZzN == 0) {
                    int i4 = zzwoVarZza.zza;
                    StringBuilder sb = new StringBuilder(40);
                    sb.append("Unsupported WAV format type: ");
                    sb.append(i4);
                    throw new zzkr(sb.toString());
                }
                this.zzd = new zzwm(this.zzb, this.zzc, zzwoVarZza, MimeTypes.AUDIO_RAW, iZzN);
            }
        }
        if (this.zze == -1) {
            zzpsVar.zzl();
            zzahd zzahdVar = new zzahd(8);
            zzwp zzwpVarZza = zzwp.zza(zzpsVar, zzahdVar);
            while (true) {
                int i5 = zzwpVarZza.zza;
                if (i5 == 1684108385) {
                    ((zzpo) zzpsVar).zze(8, false);
                    long jZzn = zzpsVar.zzn();
                    long j = zzwpVarZza.zzb + jZzn;
                    long jZzo = zzpsVar.zzo();
                    if (jZzo != -1 && j > jZzo) {
                        StringBuilder sb2 = new StringBuilder(69);
                        sb2.append("Data exceeds input length: ");
                        sb2.append(j);
                        sb2.append(", ");
                        sb2.append(jZzo);
                        Log.w("WavHeaderReader", sb2.toString());
                        j = jZzo;
                    }
                    Pair pairCreate = Pair.create(Long.valueOf(jZzn), Long.valueOf(j));
                    this.zze = ((Long) pairCreate.first).intValue();
                    long jLongValue = ((Long) pairCreate.second).longValue();
                    this.zzf = jLongValue;
                    this.zzd.zzb(this.zze, jLongValue);
                    break;
                }
                if (i5 != 1380533830 && i5 != 1718449184) {
                    StringBuilder sb3 = new StringBuilder(39);
                    sb3.append("Ignoring unknown WAV chunk: ");
                    sb3.append(i5);
                    Log.w("WavHeaderReader", sb3.toString());
                }
                long j2 = zzwpVarZza.zzb + 8;
                int i6 = zzwpVarZza.zza;
                if (i6 == 1380533830) {
                    j2 = 12;
                }
                if (j2 > 2147483647L) {
                    StringBuilder sb4 = new StringBuilder(51);
                    sb4.append("Chunk is too large (~2GB+) to skip; id: ");
                    sb4.append(i6);
                    throw new zzkr(sb4.toString());
                }
                ((zzpo) zzpsVar).zze((int) j2, false);
                zzwpVarZza = zzwp.zza(zzpsVar, zzahdVar);
            }
        } else if (zzpsVar.zzn() == 0) {
            ((zzpo) zzpsVar).zze(this.zze, false);
        }
        zzafs.zzd(this.zzf != -1);
        return this.zzd.zzc(zzpsVar, this.zzf - zzpsVar.zzn()) ? -1 : 0;
    }

    @Override // com.google.android.gms.internal.ads.zzpr
    public final void zzg(long j, long j2) {
        zzwl zzwlVar = this.zzd;
        if (zzwlVar != null) {
            zzwlVar.zza(j2);
        }
    }
}
