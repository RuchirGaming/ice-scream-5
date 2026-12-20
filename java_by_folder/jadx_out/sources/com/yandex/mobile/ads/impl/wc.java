package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class wc extends we {
    private final AssetManager a;
    private Uri b;
    private InputStream c;
    private long d;
    private boolean e;

    public static final class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public wc(Context context) {
        super(false);
        this.a = context.getAssets();
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final long a(wk wkVar) throws a {
        try {
            Uri uri = wkVar.a;
            this.b = uri;
            String strSubstring = (String) xu.b(uri.getPath());
            if (strSubstring.startsWith("/android_asset/")) {
                strSubstring = strSubstring.substring(15);
            } else if (strSubstring.startsWith("/")) {
                strSubstring = strSubstring.substring(1);
            }
            d();
            InputStream inputStreamOpen = this.a.open(strSubstring, 1);
            this.c = inputStreamOpen;
            if (inputStreamOpen.skip(wkVar.f) < wkVar.f) {
                throw new EOFException();
            }
            if (wkVar.g != -1) {
                this.d = wkVar.g;
            } else {
                long jAvailable = this.c.available();
                this.d = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.d = -1L;
                }
            }
            this.e = true;
            b(wkVar);
            return this.d;
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final int a(byte[] bArr, int i, int i2) throws a {
        if (i2 == 0) {
            return 0;
        }
        long j = this.d;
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
        int i3 = ((InputStream) yw.a(this.c)).read(bArr, i, i2);
        if (i3 == -1) {
            if (this.d == -1) {
                return -1;
            }
            throw new a(new EOFException());
        }
        long j2 = this.d;
        if (j2 != -1) {
            this.d = j2 - ((long) i3);
        }
        a(i3);
        return i3;
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final Uri a() {
        return this.b;
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final void c() throws a {
        this.b = null;
        try {
            try {
                if (this.c != null) {
                    this.c.close();
                }
                this.c = null;
                if (this.e) {
                    this.e = false;
                    e();
                }
            } catch (IOException e) {
                throw new a(e);
            }
        } catch (Throwable th) {
            this.c = null;
            if (this.e) {
                this.e = false;
                e();
            }
            throw th;
        }
    }
}
