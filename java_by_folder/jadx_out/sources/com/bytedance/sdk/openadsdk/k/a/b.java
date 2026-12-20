package com.bytedance.sdk.openadsdk.k.a;

import android.content.Context;
import com.bytedance.sdk.openadsdk.k.e;
import com.bytedance.sdk.openadsdk.k.g.d;
import java.io.File;

/* JADX INFO: compiled from: DiskCache.java */
/* JADX INFO: loaded from: /content/extracted_dex/classes2.dex */
public class b extends a {
    public final File a;

    public void a() {
        d.a(new Runnable() { // from class: com.bytedance.sdk.openadsdk.k.a.b.1
            @Override // java.lang.Runnable
            public void run() {
                b.this.b();
            }
        });
    }

    public void b() {
        com.bytedance.sdk.openadsdk.k.d.c().d();
        Context contextA = e.a();
        if (contextA != null) {
            com.bytedance.sdk.openadsdk.k.b.c.a(contextA).a(1);
        }
        for (File file : this.a.listFiles()) {
            try {
                file.delete();
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.k.a.a
    public File c(String str) {
        return e(str);
    }

    @Override // com.bytedance.sdk.openadsdk.k.a.a
    public File d(String str) {
        return e(str);
    }

    File e(String str) {
        return new File(this.a, str);
    }
}
