package com.fyber.inneractive.sdk.player.c.j;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public final class c implements g {
    private final AssetManager a;
    private final u<? super c> b;
    private Uri c;
    private InputStream d;
    private long e;
    private boolean f;

    public static final class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public c(Context context, u<? super c> uVar) {
        this.a = context.getAssets();
        this.b = uVar;
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final long a(i iVar) throws a {
        try {
            Uri uri = iVar.a;
            this.c = uri;
            String path = uri.getPath();
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            InputStream inputStreamOpen = this.a.open(path, 1);
            this.d = inputStreamOpen;
            if (inputStreamOpen.skip(iVar.d) < iVar.d) {
                throw new EOFException();
            }
            if (iVar.e != -1) {
                this.e = iVar.e;
            } else {
                long jAvailable = this.d.available();
                this.e = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.e = -1L;
                }
            }
            this.f = true;
            u<? super c> uVar = this.b;
            if (uVar != null) {
                uVar.a();
            }
            return this.e;
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.c.j.g
    public final int a(byte[] bArr, int i, int i2) throws a {
        if (i2 == 0) {
            return 0;
        }
        long j = this.e;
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
        int i3 = this.d.read(bArr, i, i2);
        if (i3 == -1) {
            if (this.e == -1) {
                return -1;
            }
            throw new a(new EOFException());
        }
        long j2 = this.e;
        if (j2 != -1) {
            this.e = j2 - ((long) i3);
        }
        u<? super c> uVar = this.b;
        if (uVar != null) {
            uVar.a(i3);
        }
        return i3;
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
    public final void b() throws com.fyber.inneractive.sdk.player.c.j.c.a {
        /*
            r4 = this;
            r0 = 0
            r4.c = r0
            r1 = 0
            java.io.InputStream r2 = r4.d     // Catch: java.lang.Throwable -> L1d java.io.IOException -> L1f
            if (r2 == 0) goto Ld
            java.io.InputStream r2 = r4.d     // Catch: java.lang.Throwable -> L1d java.io.IOException -> L1f
            r2.close()     // Catch: java.lang.Throwable -> L1d java.io.IOException -> L1f
        Ld:
            r4.d = r0
            boolean r0 = r4.f
            if (r0 == 0) goto L1c
            r4.f = r1
            com.fyber.inneractive.sdk.player.c.j.u<? super com.fyber.inneractive.sdk.player.c.j.c> r0 = r4.b
            if (r0 == 0) goto L1c
            r0.b()
        L1c:
            return
        L1d:
            r2 = move-exception
            goto L26
        L1f:
            r2 = move-exception
            com.fyber.inneractive.sdk.player.c.j.c$a r3 = new com.fyber.inneractive.sdk.player.c.j.c$a     // Catch: java.lang.Throwable -> L1d
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L1d
            throw r3     // Catch: java.lang.Throwable -> L1d
        L26:
            r4.d = r0
            boolean r0 = r4.f
            if (r0 == 0) goto L35
            r4.f = r1
            com.fyber.inneractive.sdk.player.c.j.u<? super com.fyber.inneractive.sdk.player.c.j.c> r0 = r4.b
            if (r0 == 0) goto L35
            r0.b()
        L35:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fyber.inneractive.sdk.player.c.j.c.b():void");
    }
}
