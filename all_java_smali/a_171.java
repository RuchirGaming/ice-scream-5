package com.bytedance.sdk.openadsdk.video.a.c;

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

/* JADX INFO: compiled from: VideoPreload.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class a {
    private Context a;
    private int b;
    private com.bytedance.sdk.openadsdk.video.b.a c;
    private File e;
    private volatile boolean d = false;
    private InterfaceC0083a f = null;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.video.a.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: VideoPreload.java */
    public interface InterfaceC0083a {
        void a(int i, com.bytedance.sdk.openadsdk.video.b.a aVar);

        void a(int i, String str);
    }

    public a(Context context, com.bytedance.sdk.openadsdk.video.b.a aVar, int i) {
        this.e = null;
        this.a = context;
        this.b = i;
        this.c = aVar;
        this.e = c.a(context, aVar.b());
    }

    public boolean a() {
        return this.e.exists() && this.e.length() != 0;
    }

    public void b() {
        if (a()) {
            com.bytedance.sdk.openadsdk.video.d.a.b("VideoPreload", "Cache file is exist");
            InterfaceC0083a interfaceC0083a = this.f;
            if (interfaceC0083a != null) {
                interfaceC0083a.a(200, this.c);
                return;
            }
            return;
        }
        e.a(new g("executePreLoadIfNotExist") { // from class: com.bytedance.sdk.openadsdk.video.a.c.a.1
            @Override // java.lang.Runnable
            public void run() {
                InputStream inputStream;
                ab abVarH;
                long jB;
                aa aaVar = null;
                InputStream inputStreamC = null;
                int i = 0;
                try {
                    try {
                        aa aaVarA = new v().a(new y.a().a("RANGE", "bytes=0-" + a.this.b).a(a.this.c.a()).a().d()).a();
                        try {
                            if (!aaVarA.d()) {
                                if (a.this.f != null) {
                                    a.this.f.a(aaVarA.c(), aaVarA.e());
                                }
                                if (aaVarA != null) {
                                    try {
                                        aaVarA.close();
                                    } catch (IOException e) {
                                        e.printStackTrace();
                                        return;
                                    }
                                }
                                com.bytedance.sdk.openadsdk.video.d.a.b("VideoPreload", "Pre finally ", a.this.c.a(), " Preload size=", Integer.valueOf(a.this.b));
                                return;
                            }
                            abVarH = aaVarA.h();
                            try {
                                boolean zD = aaVarA.d();
                                ab abVarH2 = aaVarA.h();
                                if (!zD || abVarH2 == null) {
                                    jB = 0;
                                } else {
                                    jB = abVarH2.b();
                                    inputStreamC = abVarH2.c();
                                }
                                if (inputStreamC == null) {
                                    if (a.this.f != null) {
                                        a.this.f.a(aaVarA.c(), aaVarA.e());
                                    }
                                    if (inputStreamC != null) {
                                        try {
                                            inputStreamC.close();
                                        } catch (IOException e2) {
                                            e2.printStackTrace();
                                            return;
                                        }
                                    }
                                    if (abVarH2 != null) {
                                        abVarH2.close();
                                    }
                                    if (aaVarA != null) {
                                        aaVarA.close();
                                    }
                                    com.bytedance.sdk.openadsdk.video.d.a.b("VideoPreload", "Pre finally ", a.this.c.a(), " Preload size=", Integer.valueOf(a.this.b));
                                    return;
                                }
                                RandomAccessFile randomAccessFile = new RandomAccessFile(a.this.e, "rw");
                                byte[] bArr = new byte[16384];
                                int i2 = 0;
                                long j = 0;
                                while (true) {
                                    int i3 = inputStreamC.read(bArr, i2, 16384 - i2);
                                    if (i3 == -1) {
                                        break;
                                    }
                                    if (a.this.d) {
                                        if (a.this.f == null) {
                                            break;
                                        }
                                        a.this.f.a(aaVarA.c(), a.this.c);
                                        break;
                                    } else {
                                        i2 += i3;
                                        j += (long) i3;
                                        if (j % PlaybackStateCompat.ACTION_PREPARE == 0 || j == jB) {
                                            c.a(randomAccessFile, bArr, Long.valueOf(i).intValue(), i2, a.this.c.b());
                                            i += i2;
                                            i2 = 0;
                                        }
                                    }
                                }
                                if (a.this.f != null) {
                                    a.this.f.a(aaVarA.c(), a.this.c);
                                }
                                if (inputStreamC != null) {
                                    inputStreamC.close();
                                }
                                if (abVarH2 != null) {
                                    abVarH2.close();
                                }
                                if (aaVarA != null) {
                                    aaVarA.close();
                                }
                                com.bytedance.sdk.openadsdk.video.d.a.b("VideoPreload", "Pre finally ", a.this.c.a(), " Preload size=", Integer.valueOf(a.this.b));
                            } catch (Throwable th) {
                                th = th;
                                aaVar = aaVarA;
                                inputStream = null;
                                try {
                                    th.printStackTrace();
                                    if (a.this.f != null) {
                                        a.this.f.a(aaVar.c(), th.getMessage());
                                    }
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    if (abVarH != null) {
                                        abVarH.close();
                                    }
                                    if (aaVar != null) {
                                        aaVar.close();
                                    }
                                    com.bytedance.sdk.openadsdk.video.d.a.b("VideoPreload", "Pre finally ", a.this.c.a(), " Preload size=", Integer.valueOf(a.this.b));
                                } catch (Throwable th2) {
                                    if (inputStream != null) {
                                        try {
                                            inputStream.close();
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                            throw th2;
                                        }
                                    }
                                    if (abVarH != null) {
                                        abVarH.close();
                                    }
                                    if (aaVar != null) {
                                        aaVar.close();
                                    }
                                    com.bytedance.sdk.openadsdk.video.d.a.b("VideoPreload", "Pre finally ", a.this.c.a(), " Preload size=", Integer.valueOf(a.this.b));
                                    throw th2;
                                }
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            abVarH = null;
                            aaVar = aaVarA;
                            inputStream = null;
                        }
                    } catch (IOException e4) {
                        e4.printStackTrace();
                    }
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = null;
                    abVarH = null;
                }
            }
        });
    }
}
