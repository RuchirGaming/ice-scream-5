package com.yandex.mobile.ads.impl;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.channels.FileChannel;

/* JADX INFO: loaded from: /content/extracted_dex/classes3.dex */
public final class wf extends we {
    private final ContentResolver a;
    private Uri b;
    private AssetFileDescriptor c;
    private FileInputStream d;
    private long e;
    private boolean f;

    public static class a extends IOException {
        public a(IOException iOException) {
            super(iOException);
        }
    }

    public wf(Context context) {
        super(false);
        this.a = context.getContentResolver();
    }

    @Override // com.yandex.mobile.ads.impl.wi
    public final long a(wk wkVar) throws a {
        try {
            Uri uri = wkVar.a;
            this.b = uri;
            d();
            AssetFileDescriptor assetFileDescriptorOpenAssetFileDescriptor = this.a.openAssetFileDescriptor(uri, "r");
            this.c = assetFileDescriptorOpenAssetFileDescriptor;
            if (assetFileDescriptorOpenAssetFileDescriptor == null) {
                throw new FileNotFoundException("Could not open file descriptor for: ".concat(String.valueOf(uri)));
            }
            FileInputStream fileInputStream = new FileInputStream(assetFileDescriptorOpenAssetFileDescriptor.getFileDescriptor());
            this.d = fileInputStream;
            long startOffset = assetFileDescriptorOpenAssetFileDescriptor.getStartOffset();
            long jSkip = fileInputStream.skip(wkVar.f + startOffset) - startOffset;
            if (jSkip != wkVar.f) {
                throw new EOFException();
            }
            long jPosition = -1;
            if (wkVar.g != -1) {
                this.e = wkVar.g;
            } else {
                long length = assetFileDescriptorOpenAssetFileDescriptor.getLength();
                if (length == -1) {
                    FileChannel channel = fileInputStream.getChannel();
                    long size = channel.size();
                    if (size != 0) {
                        jPosition = size - channel.position();
                    }
                    this.e = jPosition;
                } else {
                    this.e = length - jSkip;
                }
            }
            this.f = true;
            b(wkVar);
            return this.e;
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
        int i3 = ((FileInputStream) yw.a(this.d)).read(bArr, i, i2);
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
