package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzcge {
    private long zza;

    public final long zza(ByteBuffer byteBuffer) {
        zzbs zzbsVar;
        zzbr zzbrVar;
        long j = this.zza;
        if (j > 0) {
            return j;
        }
        try {
            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
            byteBufferDuplicate.flip();
            Iterator<zzbp> it = new zzbn(new zzcgd(byteBufferDuplicate), zzcgg.zzb).zzd().iterator();
            while (true) {
                zzbsVar = null;
                if (!it.hasNext()) {
                    zzbrVar = null;
                    break;
                }
                zzbp next = it.next();
                if (next instanceof zzbr) {
                    zzbrVar = (zzbr) next;
                    break;
                }
            }
            for (zzbp zzbpVar : zzbrVar.zzd()) {
                if (zzbpVar instanceof zzbs) {
                    zzbsVar = (zzbs) zzbpVar;
                    break;
                }
            }
            long jZze = (zzbsVar.zze() * 1000) / zzbsVar.zzd();
            this.zza = jZze;
            return jZze;
        } catch (IOException | RuntimeException unused) {
            return 0L;
        }
    }
}
