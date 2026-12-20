package com.google.android.gms.internal.ads;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.upstream.RawResourceDataSource;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

/* JADX INFO: compiled from: com.google.android.gms:play-services-ads@@20.2.0 */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class zzafn extends zzady {
    private final Resources zza;
    private final String zzb;
    private Uri zzc;
    private AssetFileDescriptor zzd;
    private InputStream zze;
    private long zzf;
    private boolean zzg;

    public zzafn(Context context) {
        super(false);
        this.zza = context.getResources();
        this.zzb = context.getPackageName();
    }

    public static Uri buildRawResourceUri(int i) {
        StringBuilder sb = new StringBuilder(26);
        sb.append("rawresource:///");
        sb.append(i);
        return Uri.parse(sb.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzaec
    public final int zza(byte[] bArr, int i, int i2) throws zzafm {
        if (i2 == 0) {
            return 0;
        }
        long j = this.zzf;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new zzafm(e);
            }
        }
        InputStream inputStream = this.zze;
        int i3 = zzaht.zza;
        int i4 = inputStream.read(bArr, i, i2);
        if (i4 == -1) {
            if (this.zzf == -1) {
                return -1;
            }
            throw new zzafm(new EOFException());
        }
        long j2 = this.zzf;
        if (j2 != -1) {
            this.zzf = j2 - ((long) i4);
        }
        zzi(i4);
        return i4;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00a7 A[Catch: NumberFormatException -> 0x017f, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x017f, blocks: (B:37:0x00a1, B:39:0x00a7, B:89:0x017e), top: B:94:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:89:0x017e A[Catch: NumberFormatException -> 0x017f, TRY_ENTER, TRY_LEAVE, TryCatch #1 {NumberFormatException -> 0x017f, blocks: (B:37:0x00a1, B:39:0x00a7, B:89:0x017e), top: B:94:0x00a1 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x00a1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.ads.zzaef
    public final long zzc(zzaej zzaejVar) throws zzafm {
        String lastPathSegment;
        int identifier;
        long size;
        Uri uri = zzaejVar.zza;
        this.zzc = uri;
        if (TextUtils.equals(RawResourceDataSource.RAW_RESOURCE_SCHEME, uri.getScheme())) {
            try {
                lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null) {
                    throw null;
                }
                identifier = Integer.parseInt(lastPathSegment);
            } catch (NumberFormatException unused) {
                throw new zzafm("Resource identifier must be an integer.");
            }
        } else {
            if (TextUtils.equals("android.resource", uri.getScheme()) && uri.getPathSegments().size() == 1) {
                String lastPathSegment2 = uri.getLastPathSegment();
                if (lastPathSegment2 == null) {
                    throw null;
                }
                if (lastPathSegment2.matches("\\d+")) {
                    lastPathSegment = uri.getLastPathSegment();
                    if (lastPathSegment != null) {
                        throw null;
                    }
                    identifier = Integer.parseInt(lastPathSegment);
                }
            }
            if (!TextUtils.equals("android.resource", uri.getScheme())) {
                throw new zzafm("URI must either use scheme rawresource or android.resource");
            }
            String path = uri.getPath();
            if (path == null) {
                throw null;
            }
            if (path.startsWith("/")) {
                path = path.substring(1);
            }
            String host = uri.getHost();
            String strValueOf = String.valueOf(TextUtils.isEmpty(host) ? "" : String.valueOf(host).concat(":"));
            String strValueOf2 = String.valueOf(path);
            identifier = this.zza.getIdentifier(strValueOf2.length() != 0 ? strValueOf.concat(strValueOf2) : new String(strValueOf), "raw", this.zzb);
            if (identifier == 0) {
                throw new zzafm("Resource not found.");
            }
        }
        zzg(zzaejVar);
        try {
            AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.zza.openRawResourceFd(identifier);
            this.zzd = assetFileDescriptorOpenRawResourceFd;
            if (assetFileDescriptorOpenRawResourceFd == null) {
                String strValueOf3 = String.valueOf(uri);
                StringBuilder sb = new StringBuilder(String.valueOf(strValueOf3).length() + 24);
                sb.append("Resource is compressed: ");
                sb.append(strValueOf3);
                throw new zzafm(sb.toString());
            }
            long length = assetFileDescriptorOpenRawResourceFd.getLength();
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
            this.zze = fileInputStream;
            if (length != -1) {
                try {
                    if (zzaejVar.zzf > length) {
                        throw new zzaeg(0);
                    }
                } catch (IOException e) {
                    throw new zzafm(e);
                }
            }
            long startOffset = assetFileDescriptorOpenRawResourceFd.getStartOffset();
            long jSkip = fileInputStream.skip(zzaejVar.zzf + startOffset) - startOffset;
            if (jSkip != zzaejVar.zzf) {
                throw new zzaeg(0);
            }
            if (length == -1) {
                FileChannel channel = fileInputStream.getChannel();
                if (channel.size() == 0) {
                    this.zzf = -1L;
                    size = -1;
                } else {
                    size = channel.size() - channel.position();
                    this.zzf = size;
                    if (size < 0) {
                        throw new zzaeg(0);
                    }
                }
            } else {
                size = length - jSkip;
                this.zzf = size;
                if (size < 0) {
                    throw new zzaeg(0);
                }
            }
            long jMin = zzaejVar.zzg;
            if (jMin != -1) {
                if (size != -1) {
                    jMin = Math.min(size, jMin);
                }
                this.zzf = jMin;
            }
            this.zzg = true;
            zzh(zzaejVar);
            long j = zzaejVar.zzg;
            return j != -1 ? j : this.zzf;
        } catch (Resources.NotFoundException e2) {
            throw new zzafm(e2);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaef
    public final Uri zzd() {
        return this.zzc;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0035 */
    @Override // com.google.android.gms.internal.ads.zzaef
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zzf() throws com.google.android.gms.internal.ads.zzafm {
        /*
            r4 = this;
            r0 = 0
            r4.zzc = r0
            r1 = 0
            java.io.InputStream r2 = r4.zze     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L37
            if (r2 == 0) goto Lb
            r2.close()     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L37
        Lb:
            r4.zze = r0
            android.content.res.AssetFileDescriptor r2 = r4.zzd     // Catch: java.lang.Throwable -> L20 java.io.IOException -> L22
            if (r2 == 0) goto L14
            r2.close()     // Catch: java.lang.Throwable -> L20 java.io.IOException -> L22
        L14:
            r4.zzd = r0
            boolean r0 = r4.zzg
            if (r0 == 0) goto L1f
            r4.zzg = r1
            r4.zzj()
        L1f:
            return
        L20:
            r2 = move-exception
            goto L29
        L22:
            r2 = move-exception
            com.google.android.gms.internal.ads.zzafm r3 = new com.google.android.gms.internal.ads.zzafm     // Catch: java.lang.Throwable -> L20
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L20
            throw r3     // Catch: java.lang.Throwable -> L20
        L29:
            r4.zzd = r0
            boolean r0 = r4.zzg
            if (r0 == 0) goto L34
            r4.zzg = r1
            r4.zzj()
        L34:
            throw r2
        L35:
            r2 = move-exception
            goto L3e
        L37:
            r2 = move-exception
            com.google.android.gms.internal.ads.zzafm r3 = new com.google.android.gms.internal.ads.zzafm     // Catch: java.lang.Throwable -> L35
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L35
            throw r3     // Catch: java.lang.Throwable -> L35
        L3e:
            r4.zze = r0
            android.content.res.AssetFileDescriptor r3 = r4.zzd     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
            if (r3 == 0) goto L47
            r3.close()     // Catch: java.lang.Throwable -> L53 java.io.IOException -> L55
        L47:
            r4.zzd = r0
            boolean r0 = r4.zzg
            if (r0 == 0) goto L52
            r4.zzg = r1
            r4.zzj()
        L52:
            throw r2
        L53:
            r2 = move-exception
            goto L5c
        L55:
            r2 = move-exception
            com.google.android.gms.internal.ads.zzafm r3 = new com.google.android.gms.internal.ads.zzafm     // Catch: java.lang.Throwable -> L53
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L53
            throw r3     // Catch: java.lang.Throwable -> L53
        L5c:
            r4.zzd = r0
            boolean r0 = r4.zzg
            if (r0 != 0) goto L63
            goto L68
        L63:
            r4.zzg = r1
            r4.zzj()
        L68:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzafn.zzf():void");
    }
}
