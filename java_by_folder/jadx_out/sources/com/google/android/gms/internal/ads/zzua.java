package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes.dex */
final class zzua extends zzue {
    private static final byte[] zza = {79, 112, 117, 115, 72, 101, 97, 100};
    private boolean zzb;

    zzua() {
    }

    public static boolean zzd(zzahd zzahdVar) {
        if (zzahdVar.zzd() < 8) {
            return false;
        }
        byte[] bArr = new byte[8];
        zzahdVar.zzm(bArr, 0, 8);
        return Arrays.equals(bArr, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzue
    protected final void zza(boolean z) {
        super.zza(z);
        if (z) {
            this.zzb = false;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzue
    protected final long zzb(zzahd zzahdVar) {
        int i;
        byte[] bArrZzi = zzahdVar.zzi();
        int i2 = bArrZzi[0] & 255;
        int i3 = i2 & 3;
        int i4 = 2;
        if (i3 == 0) {
            i4 = 1;
        } else if (i3 != 1 && i3 != 2) {
            i4 = bArrZzi[1] & 63;
        }
        int i5 = i2 >> 3;
        int i6 = i5 & 3;
        if (i5 >= 16) {
            i = 2500 << i6;
        } else if (i5 >= 12) {
            i = 10000 << (i6 & 1);
        } else {
            i = i6 == 3 ? 60000 : 10000 << i6;
        }
        return zzi(((long) i4) * ((long) i));
    }

    @Override // com.google.android.gms.internal.ads.zzue
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    protected final boolean zzc(zzahd zzahdVar, long j, zzuc zzucVar) {
        if (this.zzb) {
            if (zzucVar.zza == null) {
                throw null;
            }
            boolean z = zzahdVar.zzv() == 1332770163;
            zzahdVar.zzh(0);
            return z;
        }
        byte[] bArrCopyOf = Arrays.copyOf(zzahdVar.zzi(), zzahdVar.zze());
        byte b = bArrCopyOf[9];
        List<byte[]> listZza = zzny.zza(bArrCopyOf);
        zzjp zzjpVar = new zzjp();
        zzjpVar.zzj(MimeTypes.AUDIO_OPUS);
        zzjpVar.zzw(b & 255);
        zzjpVar.zzx(OpusUtil.SAMPLE_RATE);
        zzjpVar.zzl(listZza);
        zzucVar.zza = zzjpVar.zzD();
        this.zzb = true;
        return true;
    }
}
