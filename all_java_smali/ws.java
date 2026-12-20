package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.text.TextUtils;
import java.io.EOFException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ws extends we {
    private RandomAccessFile a;
    private Uri b;
    private long c;
    private boolean d;

    public static class b extends IOException {
        public b(IOException iOException) {
            super(iOException);
        }

        public b(String str, IOException iOException) {
            super(str, iOException);
        }
    }

    public ws() {
        super(false);
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final long a(wk wkVar) throws b {
        try {
            Uri uri = wkVar.a;
            this.b = uri;
            d();
            RandomAccessFile randomAccessFileA = a(uri);
            this.a = randomAccessFileA;
            randomAccessFileA.seek(wkVar.f);
            long length = wkVar.g == -1 ? this.a.length() - wkVar.f : wkVar.g;
            this.c = length;
            if (length < 0) {
                throw new EOFException();
            }
            this.d = true;
            b(wkVar);
            return this.c;
        } catch (IOException e) {
            throw new b(e);
        }
    }

    private static RandomAccessFile a(Uri uri) throws b {
        try {
            return new RandomAccessFile((String) xu.b(uri.getPath()), "r");
        } catch (FileNotFoundException e) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new b(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e);
            }
            throw new b(e);
        }
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final int a(byte[] bArr, int i, int i2) throws b {
        if (i2 == 0) {
            return 0;
        }
        if (this.c == 0) {
            return -1;
        }
        try {
            int i3 = ((RandomAccessFile) yw.a(this.a)).read(bArr, i, (int) Math.min(this.c, i2));
            if (i3 > 0) {
                this.c -= (long) i3;
                a(i3);
            }
            return i3;
        } catch (IOException e) {
            throw new b(e);
        }
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final Uri a() {
        return this.b;
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final void c() throws b {
        this.b = null;
        try {
            try {
                if (this.a != null) {
                    this.a.close();
                }
                this.a = null;
                if (this.d) {
                    this.d = false;
                    e();
                }
            } catch (IOException e) {
                throw new b(e);
            }
        } catch (Throwable th) {
            this.a = null;
            if (this.d) {
                this.d = false;
                e();
            }
            throw th;
        }
    }

    public static final class a implements wi.a {
        private wz a;

        @Override // com.yandex.mobile.ads.impl.wi.a
        public final /* synthetic */ wi a() {
            ws wsVar = new ws();
            wz wzVar = this.a;
            if (wzVar != null) {
                wsVar.a(wzVar);
            }
            return wsVar;
        }
    }
}
