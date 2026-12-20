package com.bytedance.sdk.openadsdk.video.a;

import android.content.Context;
import android.media.MediaDataSource;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.utils.q;
import com.bytedance.sdk.openadsdk.video.a.a.b;
import java.io.IOException;

/* JADX INFO: compiled from: SdkMediaDataSource.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a extends MediaDataSource {
    private com.bytedance.sdk.openadsdk.video.a.a.a a = null;
    private long b = -2147483648L;
    private Context c;
    private final com.bytedance.sdk.openadsdk.video.b.a d;

    public a(Context context, com.bytedance.sdk.openadsdk.video.b.a aVar) {
        this.c = context;
        this.d = aVar;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
        a();
        int iA = this.a.a(j, bArr, i, i2);
        q.c("SdkMediaDataSource", "readAt: position = " + j + "  buffer.length =" + bArr.length + "  offset = " + i + " size =" + iA + "  current = " + Thread.currentThread());
        return iA;
    }

    private void a() {
        if (this.a == null) {
            this.a = new b(this.c, this.d);
        }
    }

    @Override // android.media.MediaDataSource
    public long getSize() throws IOException {
        a();
        if (this.b == -2147483648L) {
            if (this.c == null || TextUtils.isEmpty(this.d.a())) {
                return -1L;
            }
            this.b = this.a.b();
            q.c("SdkMediaDataSource", "getSize: " + this.b);
        }
        return this.b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        q.a("SdkMediaDataSource", "close: ", this.d.a());
        com.bytedance.sdk.openadsdk.video.a.a.a aVar = this.a;
        if (aVar != null) {
            aVar.a();
        }
        com.bytedance.sdk.openadsdk.video.a.b.a.a.remove(this.d.b());
    }
}
