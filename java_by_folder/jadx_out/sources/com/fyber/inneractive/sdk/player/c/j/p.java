package com.fyber.inneractive.sdk.player.c.j;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class p implements g {
    private final u<? super p> a;
    private RandomAccessFile b;
    private Uri c;
    private long d;
    private boolean e;

    public static class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public p() {
        this(null);
    }

    public p(u<? super p> uVar) {
        this.a = uVar;
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final long a(i iVar) throws a {
        try {
            this.c = iVar.a;
            RandomAccessFile randomAccessFile = new RandomAccessFile(iVar.a.getPath(), "r");
            this.b = randomAccessFile;
            randomAccessFile.seek(iVar.d);
            long length = iVar.e == -1 ? this.b.length() - iVar.d : iVar.e;
            this.d = length;
            if (length < 0) {
                throw new EOFException();
            }
            this.e = true;
            u<? super p> uVar = this.a;
            if (uVar != null) {
                uVar.a();
            }
            return this.d;
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final int a(byte[] bArr, int i, int i2) throws a {
        if (i2 == 0) {
            return 0;
        }
        long j = this.d;
        if (j == 0) {
            return -1;
        }
        try {
            int i3 = this.b.read(bArr, i, (int) Math.min(j, i2));
            if (i3 > 0) {
                this.d -= (long) i3;
                u<? super p> uVar = this.a;
                if (uVar != null) {
                    uVar.a(i3);
                }
            }
            return i3;
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final Uri a() {
        return this.c;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x001d */
    @Override // com.fyber.inneractive.sdk.player.c.j.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b() throws com.fyber.inneractive.sdk.player.c.j.p.a {
        /*
            r4 = this;
            r0 = 0
            r4.c = r0
            r1 = 0
            java.io.RandomAccessFile r2 = r4.b     // Catch: java.lang.Throwable -> L1d java.io.IOException -> L1f
            if (r2 == 0) goto Ld
            java.io.RandomAccessFile r2 = r4.b     // Catch: java.lang.Throwable -> L1d java.io.IOException -> L1f
            r2.close()     // Catch: java.lang.Throwable -> L1d java.io.IOException -> L1f
        Ld:
            r4.b = r0
            boolean r0 = r4.e
            if (r0 == 0) goto L1c
            r4.e = r1
            com.fyber.inneractive.sdk.player.c.j.u<? super com.fyber.inneractive.sdk.player.c.j.p> r0 = r4.a
            if (r0 == 0) goto L1c
            r0.b()
        L1c:
            return
        L1d:
            r2 = move-exception
            goto L26
        L1f:
            r2 = move-exception
            com.fyber.inneractive.sdk.player.c.j.p$a r3 = new com.fyber.inneractive.sdk.player.c.j.p$a     // Catch: java.lang.Throwable -> L1d
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L1d
            throw r3     // Catch: java.lang.Throwable -> L1d
        L26:
            r4.b = r0
            boolean r0 = r4.e
            if (r0 == 0) goto L35
            r4.e = r1
            com.fyber.inneractive.sdk.player.c.j.u<? super com.fyber.inneractive.sdk.player.c.j.p> r0 = r4.a
            if (r0 == 0) goto L35
            r0.b()
        L35:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.c.j.p.b():void");
    }
}
