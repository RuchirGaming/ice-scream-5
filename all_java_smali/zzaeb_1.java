package com.google.android.gms.internal.ads;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzaeb extends zzady {
    private final ContentResolver zza;
    private Uri zzb;
    private AssetFileDescriptor zzc;
    private FileInputStream zzd;
    private long zze;
    private boolean zzf;

    public zzaeb(Context context) {
        super(false);
        this.zza = context.getContentResolver();
    }

    @Override // com.google.android.gms.internal.ads.zzaec
    public final int zza(byte[] bArr, int i, int i2) throws zzaea {
        if (i2 == 0) {
            return 0;
        }
        long j = this.zze;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new zzaea(e);
            }
        }
        FileInputStream fileInputStream = this.zzd;
        int i3 = zzaht.zza;
        int i4 = fileInputStream.read(bArr, i, i2);
        if (i4 == -1) {
            return -1;
        }
        long j2 = this.zze;
        if (j2 != -1) {
            this.zze = j2 - ((long) i4);
        }
        zzi(i4);
        return i4;
    }

    @Override // com.google.android.gms.internal.ads.zzaef
    public final long zzc(zzaej zzaejVar) throws zzaea {
        long jPosition;
        try {
            Uri uri = zzaejVar.zza;
            this.zzb = uri;
            zzg(zzaejVar);
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.zza.openAssetFileDescriptor(uri, "r");
            this.zzc = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                String strValueOf = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 36);
                sb.append("Could not open file descriptor for: ");
                sb.append(strValueOf);
                throw new FileNotFoundException(sb.toString());
            }
            long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.zzd = fileInputStream;
            if (length != -1 && zzaejVar.zzf > length) {
                throw new zzaeg(0);
            }
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(zzaejVar.zzf + startOffset) - startOffset;
            if (jSkip != zzaejVar.zzf) {
                throw new zzaeg(0);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                long size = channel.size();
                if (size == 0) {
                    this.zze = -1L;
                    jPosition = -1;
                } else {
                    jPosition = size - channel.position();
                    this.zze = jPosition;
                    if (jPosition < 0) {
                        throw new zzaeg(0);
                    }
                }
            } else {
                long j = length - jSkip;
                this.zze = j;
                if (j < 0) {
                    throw new zzaeg(0);
                }
                jPosition = j;
            }
            long jMin = zzaejVar.zzg;
            if (jMin != -1) {
                if (jPosition != -1) {
                    jMin = Math.min(jPosition, jMin);
                }
                this.zze = jMin;
            }
            this.zzf = true;
            zzh(zzaejVar);
            long j2 = zzaejVar.zzg;
            return j2 != -1 ? j2 : this.zze;
        } catch (IOException e) {
            throw new zzaea(e);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaef
    public final Uri zzd() {
        return this.zzb;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0035 */
    @Override // com.google.android.gms.internal.ads.zzaef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzf() throws com.google.android.gms.internal.ads.zzaea {
        /*
            r4 = this;
            r0 = 0
            r4.zzb = r0
            r1 = 0
            java.io.FileInputStream r2 = r4.zzd     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L37
            if (r2 == 0) goto Lb
            r2.close()     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L37
        Lb:
            r4.zzd = r0
            android.content.res.AssetFileDescriptor r2 = r4.zzc     // Catch: java.lang.Throwable -> L20 java.io.IOException -> L22
            if (r2 == 0) goto L14
            r2.close()     // Catch: java.lang.Throwable -> L20 java.io.IOException -> L22
        L14:
            r4.zzc = r0
            boolean r0 = r4.zzf
            if (r0 == 0) goto L1f
            r4.zzf = r1
            r4.zzj()
        L1f:
            return
        L20:
            r2 = move-exception
            goto L29
        L22:
            r2 = move-exception
            com.google.android.gms.internal.ads.zzaea r3 = new com.google.android.gms.internal.ads.zzaea     // Catch: java.lang.Throwable -> L20
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L20
            throw r3     // Catch: java.lang.Throwable -> L20
        L29:
            r4.zzc = r0
            boolean r0 = r4.zzf
            if (r0 == 0) goto L34
            r4.zzf = r1
            r4.zzj()
        L34:
            throw r2
        L35:
            r2 = move-exception
            goto L3e
        L37:
            r2 = move-exception
            com.google.android.gms.internal.ads.zzaea r3 = new com.google.android.gms.internal.ads.zzaea     // Catch: java.lang.Throwable -> L35
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L35
            throw r3     // Catch: java.lang.Throwable -> L35
        L3e:
            r4.zzd = r0
            android.content.res.AssetFileDescriptor r3 = r4.zzc     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            if (r3 == 0) goto L47
            r3.close()     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
        L47:
            r4.zzc = r0
            boolean r0 = r4.zzf
            if (r0 == 0) goto L52
            r4.zzf = r1
            r4.zzj()
        L52:
            throw r2
        L53:
            r2 = move-exception
            goto L5c
        L55:
            r2 = move-exception
            com.google.android.gms.internal.ads.zzaea r3 = new com.google.android.gms.internal.ads.zzaea     // Catch: java.lang.Throwable -> L53
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L53
            throw r3     // Catch: java.lang.Throwable -> L53
        L5c:
            r4.zzc = r0
            boolean r0 = r4.zzf
            if (r0 != 0) goto L63
            goto L68
        L63:
            r4.zzf = r1
            r4.zzj()
        L68:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzaeb.zzf():void");
    }
}
