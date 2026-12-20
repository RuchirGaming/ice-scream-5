package com.yandex.mobile.ads.impl;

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

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class ww extends we {
    private final Resources a;
    private Uri b;
    private AssetFileDescriptor c;
    private InputStream d;
    private long e;
    private boolean f;

    public static class a extends IOException {
        public a(String str) {
            super(str);
        }

        public a(IOException iOException) {
            super(iOException);
        }
    }

    public ww(Context context) {
        super(false);
        this.a = context.getResources();
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final long a(wk wkVar) throws a {
        try {
            Uri uri = wkVar.a;
            this.b = uri;
            if (!TextUtils.equals(RawResourceDataSource.RAW_RESOURCE_SCHEME, uri.getScheme())) {
                throw new a("URI must use scheme rawresource");
            }
            try {
                int i = Integer.parseInt((String) xu.b(uri.getLastPathSegment()));
                d();
                AssetFileDescriptor assetFileDescriptorOpenRawResourceFd = this.a.openRawResourceFd(i);
                this.c = assetFileDescriptorOpenRawResourceFd;
                if (assetFileDescriptorOpenRawResourceFd == null) {
                    throw new a("Resource is compressed: ".concat(String.valueOf(uri)));
                }
                FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenRawResourceFd.getFileDescriptor());
                this.d = fileInputStream;
                fileInputStream.skip(assetFileDescriptorOpenRawResourceFd.getStartOffset());
                if (fileInputStream.skip(wkVar.f) < wkVar.f) {
                    throw new EOFException();
                }
                long j = -1;
                if (wkVar.g != -1) {
                    this.e = wkVar.g;
                } else {
                    long length = assetFileDescriptorOpenRawResourceFd.getLength();
                    if (length != -1) {
                        j = length - wkVar.f;
                    }
                    this.e = j;
                }
                this.f = true;
                b(wkVar);
                return this.e;
            } catch (NumberFormatException unused) {
                throw new a("Resource identifier must be an integer.");
            }
        } catch (IOException e) {
            throw new a(e);
        }
    }

    @Override // com.yandex.mobile.ads.impl.wi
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
        int i3 = ((InputStream) yw.a(this.d)).read(bArr, i, i2);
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
                if (this.d != null) {
                    this.d.close();
                }
                this.d = null;
                try {
                    try {
                        if (this.c != null) {
                            this.c.close();
                        }
                        this.c = null;
                        if (this.f) {
                            this.f = false;
                            e();
                        }
                    } catch (IOException e) {
                        throw new a(e);
                    }
                } catch (Throwable th) {
                    this.c = null;
                    if (this.f) {
                        this.f = false;
                        e();
                    }
                    throw th;
                }
            } catch (IOException e2) {
                throw new a(e2);
            }
        } catch (Throwable th2) {
            this.d = null;
            try {
                try {
                    if (this.c != null) {
                        this.c.close();
                    }
                    this.c = null;
                    if (this.f) {
                        this.f = false;
                        e();
                    }
                    throw th2;
                } catch (IOException e3) {
                    throw new a(e3);
                }
            } catch (Throwable th3) {
                this.c = null;
                if (this.f) {
                    this.f = false;
                    e();
                }
                throw th3;
            }
        }
    }
}
