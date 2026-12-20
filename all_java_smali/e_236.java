package com.fyber.inneractive.sdk.player.c.j;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class e implements g {
    private final ContentResolver a;
    private final u<? super e> b;
    private Uri c;
    private AssetFileDescriptor d;
    private InputStream e;
    private long f;
    private boolean g;

    public static class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public e(Context context, u<? super e> uVar) {
        this.a = context.getContentResolver();
        this.b = uVar;
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final long a(i iVar) throws a {
        try {
            Uri uri = iVar.a;
            this.c = uri;
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.a.openAssetFileDescriptor(uri, "r");
            this.d = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new FileNotFoundException("Could not open file descriptor for: " + this.c);
            }
            this.e = new FileInputStream(this.d.getFileDescriptor());
            long startOffset = this.d.getStartOffset();
            if (this.e.skip(iVar.d + startOffset) - startOffset != iVar.d) {
                throw new EOFException();
            }
            if (iVar.e != -1) {
                this.f = iVar.e;
            } else {
                long length = this.d.getLength();
                this.f = length;
                if (length == -1) {
                    long jAvailable = this.e.available();
                    this.f = jAvailable;
                    if (jAvailable == 0) {
                        this.f = -1L;
                    }
                }
            }
            this.g = true;
            u<? super e> uVar = this.b;
            if (uVar != null) {
                uVar.a();
            }
            return this.f;
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final int a(byte[] bArr, int i, int i2) throws a {
        if (i2 == 0) {
            return 0;
        }
        long j = this.f;
        if (j == 0) {
            return -1;
        }
        if (j != -1) {
            try {
                i2 = (int) Math.min(j, i2);
            } catch (IOException e) {
                throw new a(e);
            }
        }
        int i3 = this.e.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.f == -1) {
                return -1;
            }
            throw new a(new EOFException());
        }
        long j2 = this.f;
        if (j2 != -1) {
            this.f = j2 - ((long) i3);
        }
        u<? super e> uVar = this.b;
        if (uVar != null) {
            uVar.a(i3);
        }
        return i3;
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final Uri a() {
        return this.c;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0028 */
    /* JADX WARN: Bottom block not found for handler: all -> 0x0065 */
    @Override // com.fyber.inneractive.sdk.player.c.j.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() throws com.fyber.inneractive.sdk.player.c.j.e.a {
        /*
            r4 = this;
            r0 = 0
            r4.c = r0
            r1 = 0
            java.io.InputStream r2 = r4.e     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            if (r2 == 0) goto Ld
            java.io.InputStream r2 = r4.e     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
            r2.close()     // Catch: java.lang.Throwable -> L41 java.io.IOException -> L43
        Ld:
            r4.e = r0
            android.content.res.AssetFileDescriptor r2 = r4.d     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            if (r2 == 0) goto L18
            android.content.res.AssetFileDescriptor r2 = r4.d     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
            r2.close()     // Catch: java.lang.Throwable -> L28 java.io.IOException -> L2a
        L18:
            r4.d = r0
            boolean r0 = r4.g
            if (r0 == 0) goto L27
            r4.g = r1
            com.fyber.inneractive.sdk.player.c.j.u<? super com.fyber.inneractive.sdk.player.c.j.e> r0 = r4.b
            if (r0 == 0) goto L27
            r0.b()
        L27:
            return
        L28:
            r2 = move-exception
            goto L31
        L2a:
            r2 = move-exception
            com.fyber.inneractive.sdk.player.c.j.e$a r3 = new com.fyber.inneractive.sdk.player.c.j.e$a     // Catch: java.lang.Throwable -> L28
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L28
            throw r3     // Catch: java.lang.Throwable -> L28
        L31:
            r4.d = r0
            boolean r0 = r4.g
            if (r0 == 0) goto L40
            r4.g = r1
            com.fyber.inneractive.sdk.player.c.j.u<? super com.fyber.inneractive.sdk.player.c.j.e> r0 = r4.b
            if (r0 == 0) goto L40
            r0.b()
        L40:
            throw r2
        L41:
            r2 = move-exception
            goto L4a
        L43:
            r2 = move-exception
            com.fyber.inneractive.sdk.player.c.j.e$a r3 = new com.fyber.inneractive.sdk.player.c.j.e$a     // Catch: java.lang.Throwable -> L41
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L41
            throw r3     // Catch: java.lang.Throwable -> L41
        L4a:
            r4.e = r0
            android.content.res.AssetFileDescriptor r3 = r4.d     // Catch: java.lang.Throwable -> L65 java.io.IOException -> L67
            if (r3 == 0) goto L55
            android.content.res.AssetFileDescriptor r3 = r4.d     // Catch: java.lang.Throwable -> L65 java.io.IOException -> L67
            r3.close()     // Catch: java.lang.Throwable -> L65 java.io.IOException -> L67
        L55:
            r4.d = r0
            boolean r0 = r4.g
            if (r0 == 0) goto L64
            r4.g = r1
            com.fyber.inneractive.sdk.player.c.j.u<? super com.fyber.inneractive.sdk.player.c.j.e> r0 = r4.b
            if (r0 == 0) goto L64
            r0.b()
        L64:
            throw r2
        L65:
            r2 = move-exception
            goto L6e
        L67:
            r2 = move-exception
            com.fyber.inneractive.sdk.player.c.j.e$a r3 = new com.fyber.inneractive.sdk.player.c.j.e$a     // Catch: java.lang.Throwable -> L65
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L65
            throw r3     // Catch: java.lang.Throwable -> L65
        L6e:
            r4.d = r0
            boolean r0 = r4.g
            if (r0 == 0) goto L7d
            r4.g = r1
            com.fyber.inneractive.sdk.player.c.j.u<? super com.fyber.inneractive.sdk.player.c.j.e> r0 = r4.b
            if (r0 == 0) goto L7d
            r0.b()
        L7d:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.c.j.e.b():void");
    }
}
