package com.bytedance.sdk.openadsdk.video.a.a;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import com.bytedance.sdk.a.b.aa;
import com.bytedance.sdk.a.b.ab;
import com.bytedance.sdk.a.b.v;
import com.bytedance.sdk.a.b.y;
import com.bytedance.sdk.openadsdk.l.e;
import com.bytedance.sdk.openadsdk.l.g;
import com.bytedance.sdk.openadsdk.video.d.c;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;

/* JADX INFO: compiled from: VideoCacheImpl.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class b implements a {
    public File a;
    private volatile long b = -2147483648L;
    private final Object c = new Object();
    private long d = 0;
    private volatile boolean e = false;
    private volatile boolean f = false;
    private RandomAccessFile g;
    private final com.bytedance.sdk.openadsdk.video.b.a h;

    public b(Context context, com.bytedance.sdk.openadsdk.video.b.a aVar) {
        this.g = null;
        this.h = aVar;
        try {
            File fileA = c.a(context, aVar.b());
            this.a = fileA;
            boolean zA = c.a(fileA);
            this.g = new RandomAccessFile(this.a, zA ? "r" : "rw");
            if (zA) {
                return;
            }
            c();
        } catch (Throwable unused) {
            com.bytedance.sdk.openadsdk.video.d.a.b("VideoCacheImpl", "Error using file ", aVar.a(), " as disc cache");
        }
    }

    public void c() {
        e.a(new g("executeNetRequest") { // from class: com.bytedance.sdk.openadsdk.video.a.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                aa aaVarA;
                ab abVarH;
                InputStream inputStreamC = null;
                try {
                    try {
                        b.this.d = b.this.a.length();
                        v vVar = new v();
                        com.bytedance.sdk.openadsdk.video.d.a.b("VideoCacheImpl", "RANGE, bytes=", Long.valueOf(b.this.d), " file hash=", b.this.h.b());
                        aaVarA = vVar.a(new y.a().a("RANGE", "bytes=" + b.this.d + "-").a(b.this.h.a()).a().d()).a();
                        try {
                            b.this.f = aaVarA.d();
                            abVarH = aaVarA.h();
                            try {
                                if (b.this.f && abVarH != null) {
                                    b.this.b = abVarH.b() + b.this.d;
                                    inputStreamC = abVarH.c();
                                }
                                if (inputStreamC == null) {
                                    if (inputStreamC != null) {
                                        try {
                                            inputStreamC.close();
                                        } catch (IOException e) {
                                            e.printStackTrace();
                                            return;
                                        }
                                    }
                                    if (abVarH != null) {
                                        abVarH.close();
                                    }
                                    if (aaVarA != null) {
                                        aaVarA.close();
                                    }
                                    if (b.this.f && b.this.a.length() == b.this.b) {
                                        b.this.d();
                                        return;
                                    }
                                    return;
                                }
                                byte[] bArr = new byte[16384];
                                long j = b.this.d;
                                long j2 = 0;
                                int i = 0;
                                while (true) {
                                    int i2 = inputStreamC.read(bArr, i, 16384 - i);
                                    if (i2 == -1) {
                                        break;
                                    }
                                    i += i2;
                                    long j3 = j;
                                    j2 += (long) i2;
                                    boolean z = j2 % PlaybackStateCompat.ACTION_PREPARE == 0 || j2 == b.this.b - b.this.d;
                                    com.bytedance.sdk.openadsdk.video.d.a.b("VideoCacheImpl", "Write segment,execAppend =", Boolean.valueOf(z), " offset=", Integer.valueOf(i), " totalLength = ", Long.valueOf(b.this.b), " saveSize =", Long.valueOf(j2), " startSaved=", Long.valueOf(b.this.d), " fileHash=", b.this.h.b(), " url=", b.this.h.a());
                                    if (z) {
                                        synchronized (b.this.c) {
                                            c.a(b.this.g, bArr, Long.valueOf(j3).intValue(), i, b.this.h.b());
                                        }
                                        j = j3 + ((long) i);
                                        i = 0;
                                    } else {
                                        j = j3;
                                    }
                                }
                                Object[] objArr = new Object[10];
                                objArr[0] = "Write segment,Write over, startIndex =";
                                objArr[1] = Long.valueOf(b.this.d);
                                objArr[2] = " totalLength = ";
                                objArr[3] = Long.valueOf(b.this.b);
                                objArr[4] = " saveSize = ";
                                objArr[5] = Long.valueOf(j2);
                                objArr[6] = " writeEndSegment =";
                                objArr[7] = Boolean.valueOf(j2 == b.this.b - b.this.d);
                                objArr[8] = " url=";
                                objArr[9] = b.this.h.a();
                                com.bytedance.sdk.openadsdk.video.d.a.b("VideoCacheImpl", objArr);
                                if (inputStreamC != null) {
                                    inputStreamC.close();
                                }
                                if (abVarH != null) {
                                    abVarH.close();
                                }
                                if (aaVarA != null) {
                                    aaVarA.close();
                                }
                                if (b.this.f && b.this.a.length() == b.this.b) {
                                    b.this.d();
                                }
                            } catch (Throwable th) {
                                th = th;
                                try {
                                    th.printStackTrace();
                                    if (inputStreamC != null) {
                                        inputStreamC.close();
                                    }
                                    if (abVarH != null) {
                                        abVarH.close();
                                    }
                                    if (aaVarA != null) {
                                        aaVarA.close();
                                    }
                                    if (b.this.f && b.this.a.length() == b.this.b) {
                                        b.this.d();
                                    }
                                } catch (Throwable th2) {
                                    if (inputStreamC != null) {
                                        try {
                                            inputStreamC.close();
                                        } catch (IOException e2) {
                                            e2.printStackTrace();
                                            throw th2;
                                        }
                                    }
                                    if (abVarH != null) {
                                        abVarH.close();
                                    }
                                    if (aaVarA != null) {
                                        aaVarA.close();
                                    }
                                    if (!b.this.f || b.this.a.length() != b.this.b) {
                                        throw th2;
                                    }
                                    b.this.d();
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            abVarH = null;
                        }
                    } catch (IOException e3) {
                        e3.printStackTrace();
                    }
                } catch (Throwable th4) {
                    th = th4;
                    aaVarA = null;
                    abVarH = null;
                }
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0084, code lost:
    
        if (r11 <= 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0086, code lost:
    
        return r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0089, code lost:
    
        if (r0 <= 20000) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008b, code lost:
    
        return -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008d, code lost:
    
        r6 = 2;
        r8 = 1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:53:? -> B:31:0x009a). Please report as a decompilation issue!!! */
    @Override // com.bytedance.sdk.openadsdk.video.a.a.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int a(long r20, byte[] r22, int r23, int r24) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.video.a.a.b.a(long, byte[], int, int):int");
    }

    @Override // com.bytedance.sdk.openadsdk.video.a.a.a
    public void a() {
        try {
            if (!this.e) {
                this.g.close();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        this.e = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() throws IOException {
        synchronized (this.c) {
            if (c.a(this.a)) {
                com.bytedance.sdk.openadsdk.video.d.a.b("VideoCacheImpl", "complete: isCompleted ", this.h.a(), this.h.b());
                return;
            }
            try {
                File file = new File(this.a.getParentFile(), this.a.getName().substring(0, this.a.getName().length() - 9));
                if (!this.a.renameTo(file)) {
                    throw new IOException("Error renaming file " + this.a + " to " + file + " for completion!");
                }
                this.a = file;
                if (this.g != null) {
                    this.g.close();
                }
                this.g = new RandomAccessFile(this.a, "rw");
                com.bytedance.sdk.openadsdk.video.d.a.b("VideoCacheImpl", "complete: rename ", this.h.b(), this.h.a());
            } catch (Throwable th) {
                th.printStackTrace();
                com.bytedance.sdk.openadsdk.video.d.a.b("VideoCacheImpl", th.getMessage());
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.video.a.a.a
    public long b() throws IOException {
        if (c.a(this.a)) {
            this.b = this.a.length();
        } else {
            synchronized (this.c) {
                int i = 0;
                while (this.b == -2147483648L) {
                    try {
                        com.bytedance.sdk.openadsdk.video.d.a.b("VideoCacheImpl", "totalLength: wait");
                        i += 15;
                        this.c.wait(5L);
                        if (i > 20000) {
                            return -1L;
                        }
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                        throw new IOException("total length InterruptException");
                    }
                }
            }
        }
        com.bytedance.sdk.openadsdk.video.d.a.b("VideoCacheImpl", "totalLength= ", Long.valueOf(this.b));
        return this.b;
    }
}
