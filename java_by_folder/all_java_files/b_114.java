package com.bytedance.sdk.openadsdk.j.a;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import com.bytedance.sdk.adnet.core.l;
import com.bytedance.sdk.adnet.core.m;
import com.bytedance.sdk.adnet.err.VAdError;
import com.bytedance.sdk.openadsdk.l.e;
import com.bytedance.sdk.openadsdk.l.g;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GifLoader.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class b {
    private final l a;
    private final Handler b = new Handler(Looper.getMainLooper());
    private final Map<String, d> c = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.j.a.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: GifLoader.java */
    public interface InterfaceC0070b {
        void a();

        void a(c cVar);

        void a(String str, byte[] bArr);

        void b(c cVar);
    }

    public b(l lVar) {
        this.a = lVar;
    }

    public void a(String str, InterfaceC0070b interfaceC0070b, int i, int i2) {
        a(str, interfaceC0070b, i, i2, ImageView.ScaleType.CENTER_INSIDE);
    }

    public void a(final String str, final InterfaceC0070b interfaceC0070b, final int i, final int i2, final ImageView.ScaleType scaleType) {
        if (interfaceC0070b != null) {
            this.b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.j.a.b.1
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC0070b interfaceC0070b2 = interfaceC0070b;
                    if (interfaceC0070b2 != null) {
                        interfaceC0070b2.a();
                    }
                }
            });
        }
        e.a(new g("GifLoader_get") { // from class: com.bytedance.sdk.openadsdk.j.a.b.2
            @Override // java.lang.Runnable
            public void run() {
                b.this.b(str, interfaceC0070b, i, i2, scaleType);
            }
        }, 5);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(final String str, final InterfaceC0070b interfaceC0070b, int i, int i2, ImageView.ScaleType scaleType) {
        String strA = com.bytedance.sdk.openadsdk.j.a.a.a().a(str, i, i2, scaleType);
        final com.bytedance.sdk.openadsdk.j.a.a.C0069a c0069aB = com.bytedance.sdk.openadsdk.j.a.a.a().b(strA);
        if (c0069aB != null && c0069aB.a != null) {
            final c cVar = new c(c0069aB.a, interfaceC0070b, strA, str);
            this.b.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.j.a.b.3
                @Override // java.lang.Runnable
                public void run() {
                    InterfaceC0070b interfaceC0070b2 = interfaceC0070b;
                    if (interfaceC0070b2 != null) {
                        interfaceC0070b2.a(str, c0069aB.a);
                    }
                    InterfaceC0070b interfaceC0070b3 = interfaceC0070b;
                    if (interfaceC0070b3 != null) {
                        interfaceC0070b3.a(cVar);
                    }
                }
            });
            return;
        }
        d dVar = this.c.get(strA);
        if (dVar != null) {
            dVar.a(interfaceC0070b);
            return;
        }
        com.bytedance.sdk.openadsdk.j.a.c cVarA = a(str, i, i2, scaleType, strA);
        d dVar2 = new d(cVarA, interfaceC0070b);
        this.a.a(cVarA);
        this.c.put(strA, dVar2);
    }

    private com.bytedance.sdk.openadsdk.j.a.c a(final String str, int i, int i2, ImageView.ScaleType scaleType, final String str2) {
        return new com.bytedance.sdk.openadsdk.j.a.c(str, new com.bytedance.sdk.openadsdk.j.a.c.a() { // from class: com.bytedance.sdk.openadsdk.j.a.b.4
            @Override // com.bytedance.sdk.openadsdk.j.a.c.a
            public void a(String str3, byte[] bArr) {
                d dVar = (d) b.this.c.get(str2);
                if (dVar != null) {
                    for (InterfaceC0070b interfaceC0070b : dVar.c) {
                        if (interfaceC0070b != null) {
                            interfaceC0070b.a(str3, bArr);
                        }
                    }
                }
            }

            @Override // com.bytedance.sdk.adnet.core.m.a
            public void a(m<byte[]> mVar) {
                d dVar = (d) b.this.c.remove(str2);
                if (dVar != null) {
                    dVar.b = mVar;
                    dVar.e = mVar.a;
                    b.this.a(str2, str, dVar);
                }
            }

            @Override // com.bytedance.sdk.adnet.core.m.a
            public void b(m<byte[]> mVar) {
                d dVar = (d) b.this.c.remove(str2);
                if (dVar != null) {
                    dVar.b = mVar;
                    dVar.d = mVar.c;
                    b.this.a(str2, str, dVar);
                }
            }
        }, i, i2, scaleType, Bitmap.Config.RGB_565);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str, String str2, d dVar) {
        if (dVar == null) {
            return;
        }
        boolean zA = dVar.a();
        if (dVar.c != null) {
            for (InterfaceC0070b interfaceC0070b : dVar.c) {
                if (interfaceC0070b != null) {
                    if (zA) {
                        interfaceC0070b.a(new c(dVar.e, interfaceC0070b, str, str2));
                    } else {
                        interfaceC0070b.b(new c(dVar.d, interfaceC0070b, str, str2));
                    }
                }
            }
            dVar.c.clear();
        }
    }

    /* JADX INFO: compiled from: GifLoader.java */
    static class d {
        com.bytedance.sdk.openadsdk.j.a.c a;
        m b;
        List<InterfaceC0070b> c = Collections.synchronizedList(new ArrayList());
        VAdError d;
        byte[] e;

        public d(com.bytedance.sdk.openadsdk.j.a.c cVar, InterfaceC0070b interfaceC0070b) {
            this.a = cVar;
            a(interfaceC0070b);
        }

        void a(InterfaceC0070b interfaceC0070b) {
            if (interfaceC0070b != null) {
                this.c.add(interfaceC0070b);
            }
        }

        boolean a() {
            return this.d == null && this.e != null;
        }
    }

    /* JADX INFO: compiled from: GifLoader.java */
    public static class c {
        private final byte[] a;
        private final InterfaceC0070b b;
        private final String c;
        private final String d;
        private final VAdError e;

        public c(byte[] bArr, InterfaceC0070b interfaceC0070b, String str, String str2) {
            this.a = bArr;
            this.b = interfaceC0070b;
            this.c = str;
            this.d = str2;
            this.e = null;
        }

        public c(VAdError vAdError, InterfaceC0070b interfaceC0070b, String str, String str2) {
            this.e = vAdError;
            this.b = interfaceC0070b;
            this.c = str;
            this.d = str2;
            this.a = null;
        }
    }

    public static a a() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: compiled from: GifLoader.java */
    public static class a implements InterfaceC0070b {
        @Override // com.bytedance.sdk.openadsdk.j.a.b.InterfaceC0070b
        public void a() {
        }

        @Override // com.bytedance.sdk.openadsdk.j.a.b.InterfaceC0070b
        public void a(c cVar) {
        }

        @Override // com.bytedance.sdk.openadsdk.j.a.b.InterfaceC0070b
        public void a(String str, byte[] bArr) {
        }

        @Override // com.bytedance.sdk.openadsdk.j.a.b.InterfaceC0070b
        public void b(c cVar) {
        }

        a() {
        }
    }
}
