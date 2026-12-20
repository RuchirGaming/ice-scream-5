package com.google.android.gms.internal.ads;

import com.google.android.exoplayer2.C;
import java.io.EOFException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public abstract class zzbl implements zzbm {
    private static final Logger zzb = Logger.getLogger(zzbl.class.getName());
    final ThreadLocal<ByteBuffer> zza = new zzbk(this);

    public abstract zzbp zza(String str, byte[] bArr, String str2);

    @Override // com.google.android.gms.internal.ads.zzbm
    public final zzbp zzb(zzgdc zzgdcVar, zzbq zzbqVar) throws IOException {
        int iZza;
        long jZzb;
        long jZzc = zzgdcVar.zzc();
        this.zza.get().rewind().limit(8);
        do {
            iZza = zzgdcVar.zza(this.zza.get());
            if (iZza == 8) {
                this.zza.get().rewind();
                long jZza = zzbo.zza(this.zza.get());
                byte[] bArr = null;
                if (jZza < 8 && jZza > 1) {
                    Logger logger = zzb;
                    Level level = Level.SEVERE;
                    StringBuilder sb = new StringBuilder(80);
                    sb.append("Plausibility check failed: size < 8 (size = ");
                    sb.append(jZza);
                    sb.append("). Stop parsing!");
                    logger.logp(level, "com.coremedia.iso.AbstractBoxParser", "parseBox", sb.toString());
                    return null;
                }
                byte[] bArr2 = new byte[4];
                this.zza.get().get(bArr2);
                try {
                    String str = new String(bArr2, C.ISO88591_NAME);
                    if (jZza == 1) {
                        this.zza.get().limit(16);
                        zzgdcVar.zza(this.zza.get());
                        this.zza.get().position(8);
                        jZzb = zzbo.zzd(this.zza.get()) - 16;
                    } else {
                        jZzb = jZza == 0 ? zzgdcVar.zzb() - zzgdcVar.zzc() : jZza - 8;
                    }
                    if ("uuid".equals(str)) {
                        this.zza.get().limit(this.zza.get().limit() + 16);
                        zzgdcVar.zza(this.zza.get());
                        bArr = new byte[16];
                        for (int iPosition = this.zza.get().position() - 16; iPosition < this.zza.get().position(); iPosition++) {
                            bArr[iPosition - (this.zza.get().position() - 16)] = this.zza.get().get(iPosition);
                        }
                        jZzb -= 16;
                    }
                    long j = jZzb;
                    zzbp zzbpVarZza = zza(str, bArr, zzbqVar instanceof zzbp ? ((zzbp) zzbqVar).zzb() : "");
                    zzbpVarZza.zza(zzbqVar);
                    this.zza.get().rewind();
                    zzbpVarZza.zzc(zzgdcVar, this.zza.get(), j, this);
                    return zzbpVarZza;
                } catch (UnsupportedEncodingException e) {
                    throw new RuntimeException(e);
                }
            }
        } while (iZza >= 0);
        zzgdcVar.zzd(jZzc);
        throw new EOFException();
    }
}
