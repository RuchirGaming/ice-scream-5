package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.audio.OpusUtil;
import com.google.android.exoplayer2.extractor.ts.PsExtractor;
import com.google.android.exoplayer2.util.MimeTypes;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzakf {
    public static final /* synthetic */ int zza = 0;
    private static final int[] zzb = {1, 2, 3, 6};
    private static final int[] zzc = {OpusUtil.SAMPLE_RATE, 44100, 32000};
    private static final int[] zzd = {2, 1, 2, 3, 3, 4, 4, 5};

    public static zzajt zza(zzarc zzarcVar, String str, String str2, zzalq zzalqVar) {
        int i = zzc[(zzarcVar.zzl() & PsExtractor.AUDIO_STREAM) >> 6];
        int iZzl = zzarcVar.zzl();
        int i2 = zzd[(iZzl & 56) >> 3];
        if ((iZzl & 4) != 0) {
            i2++;
        }
        return zzajt.zzb(str, MimeTypes.AUDIO_AC3, null, -1, -1, i2, i, null, zzalqVar, 0, str2);
    }

    public static zzajt zzb(zzarc zzarcVar, String str, String str2, zzalq zzalqVar) {
        zzarcVar.zzj(2);
        int i = zzc[(zzarcVar.zzl() & PsExtractor.AUDIO_STREAM) >> 6];
        int iZzl = zzarcVar.zzl();
        int i2 = zzd[(iZzl & 14) >> 1];
        if ((iZzl & 1) != 0) {
            i2++;
        }
        return zzajt.zzb(str, MimeTypes.AUDIO_E_AC3, null, -1, -1, i2, i, null, zzalqVar, 0, str2);
    }

    public static int zzc(ByteBuffer byteBuffer) {
        return (((byteBuffer.get(byteBuffer.position() + 4) & 192) >> 6) != 3 ? zzb[(byteBuffer.get(byteBuffer.position() + 4) & 48) >> 4] : 6) * 256;
    }
}
